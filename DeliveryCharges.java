// File: DeliveryCharges.java
class DeliveryCharges {

    // Basic delivery
    public void calculate(int distance) {
        double cost = distance * 5; // 5 per km
        System.out.println("Basic delivery: " + distance + " km → ₹" + cost);
    }

    // Premium delivery (distance + priority fee)
    public void calculate(int distance, int priorityFee) {
        double cost = distance * 5 + priorityFee;
        System.out.println("Premium delivery: " + distance + " km + priority fee ₹" + priorityFee + " → ₹" + cost);
    }

    // Group delivery (distance + discount per order)
    public void calculate(int distance, int orders, double discountPerOrder) {
        double cost = distance * 5 - orders * discountPerOrder;
        System.out.println("Group delivery: " + orders + " orders → ₹" + cost);
    }

    // Festival special
    public void calculate(int distance, double discountPercent, double freeLimit) {
        double base = distance * 5;
        double discounted = base - (base * discountPercent / 100);
        if (discounted >= freeLimit) {
            System.out.println("Festival Special: Free Delivery! (Base ₹" + base + ")");
        } else {
            System.out.println("Festival Special: ₹" + discounted + " after " + discountPercent + "% discount");
        }
    }

    public static void main(String[] args) {
        DeliveryCharges d = new DeliveryCharges();
        d.calculate(10);
        d.calculate(10, 50);
        d.calculate(10, 3, 10);
        d.calculate(20, 20, 200); // distance=20, discount=20%, free over 200
    }
}
