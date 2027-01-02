# Write your MySQL query statement below
SELECT e.name as Employee -- Employee table se employee ka name display karna aur output column ka naam Employee rakhna.
FROM Employee e
JOIN Employee m
ON e.managerId = m.id -- Employee ke managerId ko manager ki id se match karna...taaki uska correct manager mil sake.
WHERE e.salary > m.salary;