public class Terminal {
    public static void clear() {
        System.out.println("clear Terinal");
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}