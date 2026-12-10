-- Query 1-A (original): MET students and the course sections they took in Semester 5 of 2025.
-- Sections no MET student took must still appear.
SELECT *
FROM (
    SELECT *
    FROM student
    WHERE department = 'MET'
) AS MET_student
FULL OUTER JOIN (
    SELECT *
    FROM takes t
    INNER JOIN section s ON t.section_id = s.section_id
    WHERE semester = 5 AND year = 2025
) AS sem5_student
ON MET_student.id = sem5_student.student_id;
