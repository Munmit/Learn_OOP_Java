// BUG HUNT 01. Task: find every bug, explain why it happens, write a failing test, then fix it.
// Expected: isAdmin returns true for any role string that reads "ADMIN", however it was produced.
public class Bug01 {
    static boolean isAdmin(String role) {
        return role == "ADMIN";
    }

    public static void main(String[] args) {
        String literal = "ADMIN";
        String fromInput = new String("ADMIN");
        String built = "AD" + new StringBuilder("MIN");
        System.out.println(isAdmin(literal));
        System.out.println(isAdmin(fromInput));
        System.out.println(isAdmin(built));
    }
}
