public class RestaurantDemo {

    public static void main(String[] args) {

        McDonalds m1 =
                new McDonalds("McDonalds", "Islamabad", true);

        m1.printRestaurantName();
        m1.location();
        m1.menuItems();

        double bill = m1.totalPrice(1000);
        System.out.println("Total Price with 6% gst: " + bill);

        System.out.println("Has Play Place: " + m1.hasPlayPlace());
    }
}
