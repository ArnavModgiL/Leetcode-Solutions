# Write your MySQL query statement below
SELECT m.name -- matlab manager ka name select karna.
FROM Employee e
JOIN Employee m
ON e.managerId = m.id -- employee ka managerId manager ki id ke equal hona chahiye.
GROUP BY m.id , m.name -- Ab humein har manager ke employees ko ek group mein rakhna hai.
HAVING COUNT(e.id) >= 5; -- Sirf un managers ko select karo jinke under 5 ya usse zyada employees work karte hain.