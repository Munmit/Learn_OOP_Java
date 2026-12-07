// BUG HUNT 02.
// Expected: two clients are "the same" when their numeric ids are equal.
public class Bug02 {
    static boolean sameClient(Integer idA, Integer idB) {
        return idA == idB;
    }

    public static void main(String[] args) {
        System.out.println(sameClient(100, 100));
        System.out.println(sameClient(1000, 1000));
    }
}
