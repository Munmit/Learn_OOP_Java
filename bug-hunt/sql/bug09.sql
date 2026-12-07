-- BUG HUNT 09.
-- Expected: EVERY client with the number of their ACTIVE accounts (0 if none).
SELECT c.id, c.name, COUNT(a.id) AS active_accounts
FROM clients c
LEFT JOIN accounts a ON a.client_id = c.id
WHERE a.status = 'ACTIVE'
GROUP BY c.id, c.name;
