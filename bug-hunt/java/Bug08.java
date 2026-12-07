import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

// BUG HUNT 08 (compile-only, no database needed).
// Expected: the migration is all-or-nothing. If any insert fails, nothing is loaded and no resources leak.
public class Bug08 {
    static void migrate(Connection conn, List<String[]> rows) throws SQLException {
        for (String[] row : rows) {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO clients (legacy_id, name) VALUES (?, ?)");
            ps.setString(1, row[0]);
            ps.setString(2, row[1]);
            ps.executeUpdate();
        }
        System.out.println("Migrated " + rows.size() + " rows");
    }
}
