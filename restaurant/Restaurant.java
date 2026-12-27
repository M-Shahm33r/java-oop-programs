public abstract class Restaurant {

    protected String name;

    public Restaurant(String name) {
        this.name = name;
    }

   
    public void printRestaurantName() {
        System.out.println("Restaurant Name: " + name);
    }

    
    public abstract double totalPrice(double mealPrice);

    public abstract void menuItems();

    public abstract void location();
}
