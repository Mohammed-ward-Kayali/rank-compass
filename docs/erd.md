# RankCompass — Database Schema (ERD)

**Service:** `tracker-service` (PostgreSQL 16)  
**Scope:** User-owned state not provided by the Codeforces API (upsolve queue, mistake repository, post-contest retrospectives, and offline practice telemetry).

## Entity-Relationship Diagram

```mermaid
erDiagram
    USERS ||--o{ UPSOLVE_ITEMS : "queues"
    USERS ||--o{ MISTAKE_LOGS : "records"
    USERS ||--o{ CONTEST_CHECKINS : "submits"
    USERS ||--o{ PRACTICE_SESSIONS : "completes"
    UPSOLVE_ITEMS ||--o{ MISTAKE_LOGS : "linked to (optional)"

    USERS {
        bigint id PK
        varchar username UK "NOT NULL"
        varchar email UK "NOT NULL"
        varchar cf_handle UK "NOT NULL"
        int current_rating "DEFAULT 0"
        int target_rating "DEFAULT 1200"
        varchar target_tier "DEFAULT 'PUPIL'"
        timestamptz created_at "NOT NULL"
    }

    UPSOLVE_ITEMS {
        bigint id PK
        bigint user_id FK "NOT NULL"
        int contest_id "NOT NULL"
        varchar problem_index "NOT NULL (e.g. C)"
        int raw_rating "NULLABLE"
        varchar status "QUEUED | IN_PROGRESS | SOLVED | REVIEW_LATER"
        varchar felt_difficulty "EASIER | FAIR | HARDER (NULLABLE)"
        timestamptz added_at "NOT NULL"
        timestamptz solved_at "NULLABLE"
    }

    MISTAKE_LOGS {
        bigint id PK
        bigint user_id FK "NOT NULL"
        bigint upsolve_item_id FK "NULLABLE (ON DELETE SET NULL)"
        varchar category "OVERFLOW | EDGE_CASE | WRONG_IDEA | TLE | RTE | IMPLEMENTATION"
        text note "NOT NULL"
        date next_review_date "NULLABLE"
        timestamptz created_at "NOT NULL"
    }

    CONTEST_CHECKINS {
        bigint id PK
        bigint user_id FK "NOT NULL"
        int contest_id "NOT NULL"
        varchar first_unsolved_index "NULLABLE (e.g. C)"
        varchar failure_reason "ALGO_GAP | CODING_BLOCK | TIME_PRESSURE | SILLY_BUG"
        boolean felt_pressured "NOT NULL DEFAULT false"
        timestamptz created_at "NOT NULL"
    }

    PRACTICE_SESSIONS {
        bigint id PK
        bigint user_id FK "NOT NULL"
        int contest_id "NOT NULL"
        varchar problem_index "NOT NULL"
        varchar playbook_mode "PAPER_FIRST | BLIND_SLOT | THREE_STRIKE | STRUGGLE_LADDER | FLOOR_LOCK"
        int struggle_minutes "NOT NULL DEFAULT 0"
        varchar independence_level "SOLVED_ALONE | NEEDED_VERIFY | NEEDED_HINT | READ_EDITORIAL"
        jsonb session_metadata "Playbook-specific fields (e.g. pre_code_outline)"
        timestamptz created_at "NOT NULL"
    }
```