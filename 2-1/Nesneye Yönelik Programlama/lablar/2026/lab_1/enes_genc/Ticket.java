public class Ticket {
    final static double PRICE_PLAIN = 100.0;
    final static double PRICE_POPCORN = 150.0;
    final static double PRICE_POPCORN_DRINK = 190.0;
    final static double SENIOR_DISCOUNT = 0.5;

    private User user;
    private int seatNo;
    private int option;
    private double price;

    public Ticket(User user, int seatNo, int option) {
        this.user = user;
        this.seatNo = seatNo;
        this.option = option;
        this.price = this.calculatePrice();
    }

    public User getUser() {
        return this.user;
    }

    public int getSeatNo() {
        return this.seatNo;
    }

    public int getOption() {
        return this.option;
    }

    public double getPrice() {
        return this.price;
    }

    private double calculatePrice() {
        if (this.option == 2) {
            return PRICE_POPCORN;
        } else if (this.option == 3) {
            return PRICE_POPCORN_DRINK;
        } else if (this.option == 4 && this.user.getAge() >= 65) {
            return PRICE_PLAIN * SENIOR_DISCOUNT;
        }

        // option is 1 or invalid (out of scope of this class, checked elsewhere)
        return PRICE_PLAIN;
    }

    public String getOptionName() {
        if (option == 1) {
            return "Without Popcorn";
        } else if (option == 2) {
            return "With Popcorn";
        } else if (option == 3) {
            return "With Popcorn + Drink";
        } else if (option == 4) {
            return "65 and Over (50% off)";
        }

        return "Invalid option";
    }

    // Ali Yilmaz (age 30) | With Popcorn | 150.0 TL
    public String getInfo() {
       return this.user.getName() + " " + this.user.getSurname() + " (age " + this.user.getAge() + ") | " + this.getOptionName() + " | " + this.getPrice() + " TL";
    }
}
