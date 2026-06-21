-- Default admin account  ->  username: admin  |  password: admin123
INSERT IGNORE INTO admin_login (id, username, password) VALUES (1, 'admin', 'admin123');

-- Sample student records (safe to re-run; INSERT IGNORE skips existing roll numbers)
INSERT IGNORE INTO students (roll_no, name, marks, cgpa) VALUES (101, 'Aarav Sharma', 480, 9.2);
INSERT IGNORE INTO students (roll_no, name, marks, cgpa) VALUES (102, 'Diya Patel',   455, 8.7);
INSERT IGNORE INTO students (roll_no, name, marks, cgpa) VALUES (103, 'Rohan Verma',  390, 7.5);
