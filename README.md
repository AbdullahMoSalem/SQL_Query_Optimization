# SQL Query Optimization & Indexing (PostgreSQL)

A study of how query structure and index type affect PostgreSQL execution plans, on a university database filled with generated data.

> Course project for CSEN B504 Databases II, German University in Cairo (GIU Berlin), Spring 2025.

## The question

**Query 1-A:** list all students in the MET department and the course sections they took in Semester 5 of 2025. Sections that no MET student took must still appear.

The project rewrites this query, runs both versions under five index setups, and compares the execution plans with `EXPLAIN ANALYZE`.

## The database

A university schema with 10 tables ([`schema/schema1.sql`](schema/schema1.sql)):

`department` · `instructor` · `student` · `course` · `pre_requiste` · `section` · `takes` · `classroom` · `time_slot` · `section_time`

[`data-population/Schema1.java`](data-population/Schema1.java) fills it through JDBC. The data is generated to be realistic rather than random: 60 departments spread across buildings (MET, IET, CIVIL, …), and instructors, courses and students assigned to real departments, so the joins and filters behave as they would on real data.

## Original vs optimized query

| Original ([`query1a_original.sql`](queries/query1a_original.sql)) | Optimized ([`query1a_optimized.sql`](queries/query1a_optimized.sql)) |
|---|---|
| `FULL OUTER JOIN` of two subqueries | `LEFT JOIN`s starting from `section` |
| Filters applied inside subqueries | Filters applied early, in the join and `WHERE` |
| `SELECT *` | Only the needed columns |

## Results

Execution time from `EXPLAIN ANALYZE` (raw plans in [`execution-plans/`](execution-plans/)):

| Index setup | Original query | Optimized query |
|---|---|---|
| No index | 29.7 ms | 173.7 ms* |
| B+ tree | 25.3 ms | **22.2 ms** |
| Hash | 23.8 ms | 25.2 ms |
| BRIN | 27.1 ms | 27.7 ms |
| Mixed | 24.5 ms | 26.1 ms |

\* *Likely a cold-cache run: the planner's estimated cost is identical to the original query's no-index plan.*

**Findings**
- **B+ tree indexes** gave the lowest planner cost (741 vs 1,646 with no index) and the fastest run overall, together with the optimized query.
- **BRIN indexes didn't help.** Its plan cost was the same as having no index, because BRIN relies on data being physically sorted on disk, and the generated data isn't.
- **Hash indexes** helped equality lookups but came out slightly behind B+ tree.
- With indexes in place, the query rewrite made only a small difference in time, because PostgreSQL's planner already chose similar join strategies for both.

**Recommended indexes** ([`recommended_indexes.sql`](queries/recommended_indexes.sql)):

```sql
CREATE INDEX idx_student_department ON student(department);
CREATE INDEX idx_takes_section_id   ON takes(section_id);
CREATE INDEX idx_section_sem_year   ON section(semester, year);
```

**Note on correctness:** the two queries don't return exactly the same rows (11,009 vs 8,996). The original's full outer join also keeps MET students who took no Semester 5 section, while the optimized version starts from sections and leaves those students out. So the timing comparison is between two queries with slightly different results.

The full analysis is in [`report/schema1_report.pdf`](report/schema1_report.pdf).

## Running it

1. Install [PostgreSQL](https://www.postgresql.org/download/) and the [PostgreSQL JDBC driver](https://jdbc.postgresql.org/download/).
2. Create the database and tables:
   ```sql
   CREATE DATABASE schema1;
   \c schema1
   \i schema/schema1.sql
   ```
3. Fill it with data: set your database password, then run the Java class with the JDBC driver on the classpath.
   ```bash
   export PGPASSWORD=your-password
   ```
4. Run `ANALYZE;`, then compare the plans:
   ```sql
   EXPLAIN (ANALYZE, BUFFERS) <query from queries/>;
   ```

## Tech

PostgreSQL · SQL · query optimization · B+ tree / hash / BRIN indexes · Java · JDBC
