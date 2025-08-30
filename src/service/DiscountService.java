package service;

public class DiscountService {
    public float applyDiscount(float total) {
        if (total > 50) {
            System.out.println("Discount applied: 20% off!");
            return total * 0.8f;
        } else if (total> 20){
            System.out.println("Discount applied: 10% off!");
            return total * 0.9f;
        }
        return total;
    }
}
