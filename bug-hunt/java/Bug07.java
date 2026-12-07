import java.util.HashMap;
import java.util.Map;

// BUG HUNT 07.
// Expected: an unknown client has a balance of 0; the report never crashes.
public class Bug07 {
    static final Map<String, Integer> balances = new HashMap<>();

    static int balanceOf(String clientId) {
        return balances.get(clientId);
    }

    public static void main(String[] args) {
        balances.put("C1", 500);
        System.out.println(balanceOf("C1"));
        System.out.println(balanceOf("C2"));
    }
}
