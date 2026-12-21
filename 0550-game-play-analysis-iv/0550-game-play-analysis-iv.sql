# Write your MySQL query statement below
Select
   Round(count(Distinct player_id) / (Select count(distinct player_id) from Activity),2) AS Fraction
from Activity
where 
    (player_id, Date_Sub(event_date, Interval 1 day))
    In(
        Select player_id, min(event_date) AS first_login
        From activity Group by player_id
    )