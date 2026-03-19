INSERT INTO instructors (instructor_name, email) VALUES
                                                     ('Dr. John Smith', 'john.smith@school.com'),
                                                     ('Prof. Alice Brown', 'alice.brown@school.com'),
                                                     ('Mr. David Lee', 'david.lee@school.com');

INSERT INTO courses (course_name, description, instructor_id) VALUES
                                                                  ('Database Systems', 'Learn SQL, normalization, and transactions', 1),
                                                                  ('Web Development', 'HTML, CSS, JavaScript, and backend basics', 2),
                                                                  ('Data Structures', 'Algorithms, trees, and graphs', 1),
                                                                  ('Operating Systems', 'Processes, memory management, and scheduling', 3);

INSERT INTO students (student_name, email, phone_number) VALUES
                                                             ('Kevin Tran', 'kevin.tran@student.com', '012345678'),
                                                             ('Sok Dara', 'sok.dara@student.com', '087654321'),
                                                             ('Lina Chan', 'lina.chan@student.com', '01223344'),
                                                             ('Vannak Kim', 'vannak.kim@student.com', '055667788');
INSERT INTO student_course (student_id, course_id) VALUES
                                                       (1, 1), -- Kevin -> Database Systems
                                                       (1, 2), -- Kevin -> Web Development
                                                       (2, 1), -- Sok Dara -> Database Systems
                                                       (2, 3), -- Sok Dara -> Data Structures
                                                       (3, 2), -- Lina -> Web Development
                                                       (3, 4), -- Lina -> Operating Systems
                                                       (4, 3), -- Vannak -> Data Structures
                                                       (4, 4); -- Vannak -> Operating Systems





