// BUG HUNT 05.
// Expected: the migration reports every row whose age is not a valid number, with a reason.
public class Bug05 {
    static int parseAge(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (Exception e) {
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(parseAge("42"));
        System.out.println(parseAge("forty-two"));
        System.out.println(parseAge(null));
    }
}
