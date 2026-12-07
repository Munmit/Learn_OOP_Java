import java.util.List;

// BUG HUNT 06.
// Expected: pages are numbered from 1; page(all, 2, 10) returns items 11-20; an out-of-range page returns an empty list.
public class Bug06 {
    static <T> List<T> page(List<T> all, int page, int size) {
        int from = page * size;
        int to = Math.min(from + size, all.size());
        return all.subList(from, to);
    }

    public static void main(String[] args) {
        List<Integer> data = List.of(1, 2, 3, 4, 5, 6, 7);
        System.out.println(page(data, 1, 3));
        System.out.println(page(data, 3, 3));
        System.out.println(page(data, 9, 3));
    }
}
