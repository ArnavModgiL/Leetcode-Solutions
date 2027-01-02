# Write your MySQL query statement below
SELECT p.project_id,
ROUND(AVG(experience_years),2) as average_years
FROM Project p
JOIN Employee e
ON p.employee_id = e.employee_id
GROUP BY p.project_id; -- Same project ke employees ko ek group mein rakhkar unka separate average experience calculate karna hai.