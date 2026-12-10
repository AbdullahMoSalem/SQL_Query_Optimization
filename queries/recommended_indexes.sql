-- Recommended indexes (B+ tree, PostgreSQL's default index type)
CREATE INDEX idx_student_department ON student(department);
CREATE INDEX idx_takes_section_id   ON takes(section_id);
CREATE INDEX idx_section_sem_year   ON section(semester, year);
