# Write your MySQL query statement below
Select v.Customer_id,
Count(v.visit_id) AS Count_no_trans
From Visits v
Left Join Transactions t
On v.visit_id = t.visit_id
Where t.amount is null
Group by v.Customer_id