
class FoodOrder {

    private String restaurantName;
    private String foodName;
    private double foodPrice;
    private double deliveryCharge;

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setFoodPrice(double foodPrice) {
        this.foodPrice = foodPrice;
    }

    public void setDeliveryCharge(double deliveryCharge) {
        this.deliveryCharge = deliveryCharge;
    }
    public String getRestaurantName() {
        return restaurantName;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getFoodPrice() {
        return foodPrice;
    }

    public double getDeliveryCharge() {
        return deliveryCharge;
    }
}

class CustomerOrder extends FoodOrder {

    private String customerName;
    private String address;

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAddress() {
        return address;
    }

    void displayBill() {

        double total = getFoodPrice() + getDeliveryCharge();

        System.out.println("Customer Name: " + getCustomerName());
        System.out.println("Address: " + getAddress());
        System.out.println("Restaurant: " + getRestaurantName());
        System.out.println("Food Name: " + getFoodName());
        System.out.println("Food Price: Rs." + getFoodPrice());
        System.out.println("Delivery Charge: Rs." + getDeliveryCharge());
        System.out.println("Total Amount: Rs." + total);
    }
}

public class FoodDelivery{

    public static void main(String[] args) {

        CustomerOrder c1 = new CustomerOrder();

        c1.setCustomerName("Rasitha ");
        c1.setAddress("sivakasi");
        c1.setRestaurantName("ABC Restaurant");
        c1.setFoodName("Chicken Biriyani");
        c1.setFoodPrice(200);
        c1.setDeliveryCharge(30);
        c1.displayBill();
    }
}
