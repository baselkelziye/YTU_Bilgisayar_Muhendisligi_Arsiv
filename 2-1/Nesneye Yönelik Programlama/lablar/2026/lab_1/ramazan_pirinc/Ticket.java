package LAB_1_;

public class Ticket {
    public static final double PRICE_PLAIN = 100.0;
    public static final double PRICE_POPCORN = 150.0;
    public static final double PRICE_POPCORN_DRINK = 190.0;
    public static final double SENIOR_DISCOUNT = 0.5;

    private User user;
    private int seatNo;
    private int option;
    private double price;

    public Ticket(User user, int seatNo, int option) {
        this.user = user;
        this.seatNo = seatNo;
        this.option = option;
        this.price = calculatePrice();
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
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

    public String getOptionName() {
        switch (this.option) {
            case 1:
                return "No Popcorn";
            case 2:
                return "With Popcorn";
            case 3:
                return "With Popcorn + Drink";
            case 4:
                return "Senior Discount (%50 off)";
            default:
                return "";
        }
    }

    public double calculatePrice() {
        switch (this.option) {
            case 1:
                return PRICE_PLAIN;
            case 2:
                return PRICE_POPCORN;
            case 3:
                return PRICE_POPCORN_DRINK;
            case 4:
                return PRICE_POPCORN * SENIOR_DISCOUNT;
            default:
                return 0.0;
        }
    }

    public String getInfo() {
        return this.getUser().getName() + " " + this.getUser().getSurname() + " (age " + this.getUser().getAge()
                + ") | " + this.getOptionName() + " | " + this.price + " TL";
    }

}
