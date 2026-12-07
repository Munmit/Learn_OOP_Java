# Answer key (no peeking until you've tried)

**01** `==` compares references, not contents. Only the literal works (string pool); `new String` and runtime concatenation don't. Fix: `"ADMIN".equals(role)` (also null-safe). Consider `equalsIgnoreCase` only if the requirement says so.

**02** `Integer` boxed values are compared by reference. The cache covers -128..127, so 100 works and 1000 doesn't. Fix: `idA.equals(idB)` or `Objects.equals` (and think about null).

**03** `int` overflow. `50_000 * 100_000` = 5 billion, which wraps to a wrong value, silently. Midpoint overflows the same way. Fix: `long` (or `Math.multiplyExact` to fail loudly); midpoint as `low + (high - low) / 2`. Money should really be `long` cents or `BigDecimal`.

**04** The constructor stores the caller's list, and the getter hands out the internal list. Both the caller and any consumer can mutate it. Fix: `List.copyOf(items)` in the constructor; return the immutable copy (or an unmodifiable view).

**05** The empty `catch` swallows the error and returns 0, which is also a plausible age, so bad rows look valid. `null` is swallowed too. Fix: catch `NumberFormatException` only, report/propagate it (or return `OptionalInt`/a result type), and handle null explicitly.

**06** Two bugs. Pages start at 1, so `from` must be `(page - 1) * size`. And when `from > all.size()`, `subList` throws (`IllegalArgumentException` on an immutable `List.of`, `IndexOutOfBoundsException` on an `ArrayList`); the spec says empty list. Also validate `page >= 1` and `size > 0`.

**07** `balances.get(...)` returns `null` for an unknown key; auto-unboxing to `int` throws `NullPointerException`. Fix: `getOrDefault(clientId, 0)`. Also note the shared mutable static map (not thread-safe).

**08** Autocommit is on by default, so each insert commits independently and a failure halfway leaves a partial load. No rollback. `PreparedStatement` is never closed (leak); create it once outside the loop with try-with-resources. Fix: `conn.setAutoCommit(false)`, batch or loop, `commit()`, `rollback()` in a catch, restore autocommit.

**09** The `WHERE a.status = 'ACTIVE'` filters on the right-hand table after the LEFT JOIN, which discards the NULL rows and turns it into an inner join, so clients with no active accounts vanish. Fix: move the condition into the join: `LEFT JOIN accounts a ON a.client_id = c.id AND a.status = 'ACTIVE'`.

**10** Fan-out. Joining transactions multiplies each account row by its number of transactions, so `SUM(a.balance)` is inflated. Also `GROUP BY c.name` merges different clients with the same name; group by `c.id`. Fix: aggregate in separate subqueries (or `SUM(DISTINCT ...)` is NOT a safe fix), then join; use `LEFT JOIN` if clients with no transactions must appear.
