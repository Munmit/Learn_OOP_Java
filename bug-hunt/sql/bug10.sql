-- BUG HUNT 10.
-- Expected: total account balance per client, and number of transactions per client.
SELECT c.name,
       SUM(a.balance)   AS total_balance,
       COUNT(t.id)      AS txn_count
FROM clients c
JOIN accounts a     ON a.client_id = c.id
JOIN transactions t ON t.account_id = a.id
GROUP BY c.name;
