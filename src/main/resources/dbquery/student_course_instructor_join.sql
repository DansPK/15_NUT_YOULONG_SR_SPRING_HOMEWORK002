SELECT
*
FROM student_course sc
         JOIN students s ON sc.student_id = s.student_id
         JOIN courses c ON sc.course_id = c.course_id
         JOIN instructors i ON c.instructor_id = i.instructor_id;


