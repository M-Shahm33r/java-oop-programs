public class McDonalds extends Restaurant {

    private String location;
    private boolean hasPlayPlace;

  
    public McDonalds(String name, String location, boolean hasPlayPlace) {
        super(name);
        this.location = location;
        this.hasPlayPlace = hasPlayPlace;
    }

    @Override
    public double totalPrice(double mealPrice) {
        double tax = mealPrice * 0.06;
        return mealPrice + tax;
    }

    @Override
    public void menuItems() {
        System.out.println("Menu Items:");
        System.out.println("Burger");
        System.out.println("Fries");
        System.out.println("McFlurry");
        System.out.println("Chicken Nuggets");
    }

    @Override
    public void location() {
        System.out.println("Location: " + location);
    }

    
    public boolean hasPlayPlace() {
        return hasPlayPlace;
    }
}
