public class Menu extends MainMenu {

    public static void showWelcome() {
        System.out.println("=== SMART ACADEMIC RISK & ATTENDANCE ANALYZER ===");
    }
}

class MainMenu {
    public static void showMenu() {
        System.out.println("\n1. Add Course Record");
        System.out.println("2. View Academic Status");
        System.out.println("0. Exit");
    }
}
