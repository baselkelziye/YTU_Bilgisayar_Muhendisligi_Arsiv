package LAB_1_;

public class Main {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    private static boolean eq(double a, double b) {
        return Math.abs(a - b) < 1e-9;
    }

    public static void main(String[] args) {
        testUser();
        testTicket();
        testHall();

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }

    // ---------- User ----------
    private static void testUser() {
        System.out.println("\n--- User tests ---");
        User u = new User("Ali", "Veli", 30);
        check("User getName", u.getName().equals("Ali"));
        check("User getSurname", u.getSurname().equals("Veli"));
        check("User getAge", u.getAge() == 30);

        u.setName("Ayse");
        u.setSurname("Yilmaz");
        u.setAge(70);
        check("User setName", u.getName().equals("Ayse"));
        check("User setSurname", u.getSurname().equals("Yilmaz"));
        check("User setAge", u.getAge() == 70);
    }

    // ---------- Ticket ----------
    private static void testTicket() {
        System.out.println("\n--- Ticket tests ---");
        User u = new User("Ali", "Veli", 30);

        Ticket t1 = new Ticket(u, 1, 1);
        Ticket t2 = new Ticket(u, 2, 2);
        Ticket t3 = new Ticket(u, 3, 3);
        Ticket t4 = new Ticket(u, 4, 4);
        Ticket t5 = new Ticket(u, 5, 99);

        check("Ticket price option 1", eq(t1.getPrice(), Ticket.PRICE_PLAIN));
        check("Ticket price option 2", eq(t2.getPrice(), Ticket.PRICE_POPCORN));
        check("Ticket price option 3", eq(t3.getPrice(), Ticket.PRICE_POPCORN_DRINK));
        check("Ticket price option 4 (senior)", eq(t4.getPrice(), Ticket.PRICE_POPCORN * Ticket.SENIOR_DISCOUNT));
        check("Ticket price invalid option", eq(t5.getPrice(), 0.0));
        check("Ticket calculatePrice matches getPrice", eq(t2.calculatePrice(), t2.getPrice()));

        check("Ticket getSeatNo", t3.getSeatNo() == 3);
        check("Ticket getOption", t3.getOption() == 3);
        check("Ticket getUser", t1.getUser() == u);

        User other = new User("Can", "Kaya", 20);
        t1.setUser(other);
        check("Ticket setUser", t1.getUser() == other);

        check("Ticket optionName 1", t1.getOptionName().equals("No Popcorn"));
        check("Ticket optionName 2", t2.getOptionName().equals("With Popcorn"));
        check("Ticket optionName 3", t3.getOptionName().equals("With Popcorn + Drink"));
        check("Ticket optionName 4", t4.getOptionName().equals("Senior Discount (%50 off)"));
        check("Ticket optionName invalid", t5.getOptionName().equals(""));

        check("Ticket getInfo", t2.getInfo().equals("Ali Veli (age 30) | With Popcorn | 150.0 TL"));
    }

    // ---------- Hall ----------
    private static void testHall() {
        System.out.println("\n--- Hall tests ---");
        Hall h = new Hall(1, "Inception");
        check("Hall getHallNo", h.getHallNo() == 1);
        check("Hall getMovieName", h.getMovieName().equals("Inception"));
        h.setHallNo(2);
        h.setMovieName("Matrix");
        check("Hall setHallNo", h.getHallNo() == 2);
        check("Hall setMovieName", h.getMovieName().equals("Matrix"));

        User young = new User("Ali", "Veli", 30);
        User senior = new User("Mehmet", "Usta", 70);

        // initial state
        check("Hall initial empty seats", h.getEmptySeatCount() == Hall.SEAT_COUNT);
        check("Hall initial income", eq(h.getTotalIncome(), 0.0));
        check("Hall initial average", eq(h.getAveragePrice(), 0.0));
        check("Hall initial senior count", h.getSeniorCount() == 0);
        check("Hall seat 1 is empty initially", h.isSeatEmpty(1));
        check("Hall isSeatEmpty out of range (0)", !h.isSeatEmpty(0));
        check("Hall isSeatEmpty out of range (11)", !h.isSeatEmpty(Hall.SEAT_COUNT + 1));

        // invalid purchases
        check("Hall buy invalid seat 0", !h.buyTicket(young, 0, 1));
        check("Hall buy invalid seat 11", !h.buyTicket(young, Hall.SEAT_COUNT + 1, 1));
        check("Hall buy invalid option 0", !h.buyTicket(young, 1, 0));
        check("Hall buy invalid option 5", !h.buyTicket(young, 1, 5));
        check("Hall senior discount denied for young", !h.buyTicket(young, 1, 4));
        check("Hall no seats sold after invalid buys", h.getEmptySeatCount() == Hall.SEAT_COUNT);

        // valid purchases
        check("Hall buy seat 1 plain", h.buyTicket(young, 1, 1));
        check("Hall buy seat 2 popcorn", h.buyTicket(young, 2, 2));
        check("Hall buy seat 3 senior discount", h.buyTicket(senior, 3, 4));
        check("Hall seat 1 now taken", !h.isSeatEmpty(1));
        check("Hall double booking rejected", !h.buyTicket(senior, 1, 1));

        check("Hall empty seat count after buys", h.getEmptySeatCount() == Hall.SEAT_COUNT - 3);
        double expectedIncome = 100.0 + 150.0 + 75.0;
        check("Hall total income", eq(h.getTotalIncome(), expectedIncome));
        check("Hall average price", eq(h.getAveragePrice(), expectedIncome / 3));
        check("Hall senior count", h.getSeniorCount() == 1);

        h.printSeats();

        // cancel
        check("Hall cancel empty seat fails", !h.cancelTicket(5));
        check("Hall cancel invalid seat fails", !h.cancelTicket(0));
        check("Hall cancel taken seat succeeds", h.cancelTicket(1));
        check("Hall seat 1 empty after cancel", h.isSeatEmpty(1));
        check("Hall empty count after cancel", h.getEmptySeatCount() == Hall.SEAT_COUNT - 2);
        check("Hall income after cancel", eq(h.getTotalIncome(), 225.0));

        // fill the hall
        Hall full = new Hall(3, "Full");
        for (int i = 1; i <= Hall.SEAT_COUNT; i++) {
            full.buyTicket(young, i, 1);
        }
        check("Hall full: no empty seats", full.getEmptySeatCount() == 0);
        check("Hall full: income", eq(full.getTotalIncome(), 100.0 * Hall.SEAT_COUNT));
        check("Hall full: average", eq(full.getAveragePrice(), 100.0));
    }
}
