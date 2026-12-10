-- Query 1-A (optimized): left joins instead of a full outer join, filters applied earlier,
-- and only the needed columns selected.
SELECT s.id, s.name, s.department, sec.section_id, sec.course_id, sec.semester, sec.year
FROM section sec
LEFT JOIN takes t   ON sec.section_id = t.section_id
LEFT JOIN student s ON t.student_id = s.id AND s.department = 'MET'
WHERE sec.semester = 5 AND sec.year = 2025;
