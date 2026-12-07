// BUG HUNT 03.
// Expected: totals in cents are correct for any realistic order; the midpoint of two values is correct.
public class Bug03 {
    static int totalCents(int items, int priceCents) {
        return items * priceCents;
    }

    static int midpoint(int low, int high) {
        return (low + high) / 2;
    }

    public static void main(String[] args) {
        System.out.println(totalCents(50_000, 100_000));
        System.out.println(midpoint(2_000_000_000, 2_100_000_000));
    }
}
