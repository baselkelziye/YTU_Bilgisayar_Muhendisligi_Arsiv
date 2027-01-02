public class Main {
    public static void main(String[] args) {

        Hall hall = new Hall(1, "Interstellar");

        User ali = new User("Ali", "Yilmaz", 30);
        User ayse = new User("Ayse", "Demir", 70);
        User mehmet = new User("Mehmet", "Kaya", 25);
        User zeynep = new User("Zeynep", "Celik", 68);
        User can = new User("Can", "Aksoy", 65);

        hall.buyTicket(ali, 1, 2);
        hall.buyTicket(ayse, 2, 4);
        hall.buyTicket(mehmet, 3, 3);
        hall.buyTicket(zeynep, 4, 4);
        hall.buyTicket(can, 5, 4);

        System.out.println();
        hall.buyTicket(mehmet, 6, 4);
        hall.buyTicket(zeynep, 1, 1);
        hall.buyTicket(ali, 11, 1);
        hall.buyTicket(ali, 6, 5);

        System.out.println();
        hall.printSeats();

        System.out.println();
        Ticket found = hall.findByUserName("Ayse");
        if (found != null) {
            System.out.println("Ticket found: Seat " + found.getSeatNo() + ": " + found.getInfo());
        } else {
            System.out.println("Ticket not found");
        }

        System.out.println("\nEmpty seats: " + hall.getEmptySeatCount());
        System.out.println("Total income: " + hall.getTotalIncome() + " TL");
        System.out.println("Average ticket price: " + hall.getAveragePrice() + " TL");
        System.out.println("Option 4 ticket count: " + hall.getSeniorTicketCount());

        System.out.println("\nCancel seat 1: " + hall.cancelTicket(1));
        System.out.println("Cancel seat 1 again: " + hall.cancelTicket(1));
        System.out.println("Empty seats after cancellation: " + hall.getEmptySeatCount());
    }
}
