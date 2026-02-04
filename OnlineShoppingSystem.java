import java.util.ArrayList;
import java.util.List;

// Product class: Encapsulates product details
class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters and setters for encapsulation
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=" + price + "}";
    }
}

// Cart class: HAS-A relationship with Product (Cart has a list of Products)
// Encapsulates cart operations
class Cart {
    private List<Product> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    // Add product to cart
    public void addProduct(Product product) {
        items.add(product);
    }

    // Remove product from cart (removes first occurrence)
    public void removeProduct(Product product) {
        items.remove(product);
    }

    // Calculate total price of items in cart
    public double getTotal() {
        double total = 0.0;
        for (Product product : items) {
            total += product.getPrice();
        }
        return total;
    }

    // Get list of items (for display or other purposes)
    public List<Product> getItems() {
        return new ArrayList<>(items); // Return a copy to maintain encapsulation
    }
}

// Customer class: HAS-A relationship with Cart (Customer has a Cart)
// Encapsulates customer details
class Customer {
    private String name;
    private String address;
    private Cart cart;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.cart = new Cart(); // Initialize cart
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Cart getCart() {
        return cart;
    }

    @Override
    public String toString() {
        return "Customer{name='" + name + "', address='" + address + "'}";
    }
}

// Order class: Handles order placement with business logic for delivery charge
class Order {
    private Customer customer;
    private double total;
    private double deliveryCharge;

    public Order(Customer customer) {
        this.customer = customer;
        this.total = customer.getCart().getTotal();
        this.deliveryCharge = (total < 500) ? 50.0 : 0.0; // Business logic: Delivery charge if total < 500
    }

    // Get final total including delivery charge
    public double getFinalTotal() {
        return total + deliveryCharge;
    }

    // Place order (business logic: could include more steps like payment, but simplified)
    public void placeOrder() {
        System.out.println("Order placed for " + customer.getName());
        System.out.println("Items: " + customer.getCart().getItems());
        System.out.println("Subtotal: " + total);
        System.out.println("Delivery Charge: " + deliveryCharge);
        System.out.println("Final Total: " + getFinalTotal());
    }
}

// Main class for demonstration
public class OnlineShoppingSystem {
    public static void main(String[] args) {
        // Create products
        Product p1 = new Product(1, "Laptop", 1000.0);
        Product p2 = new Product(2, "Mouse", 20.0);
        Product p3 = new Product(3, "Keyboard", 50.0);

        // Create customer
        Customer customer = new Customer("John Doe", "123 Main St");

        // Add products to cart
        customer.getCart().addProduct(p1);
        customer.getCart().addProduct(p2);
        customer.getCart().addProduct(p3);

        // Calculate and display cart total
        System.out.println("Cart Total: " + customer.getCart().getTotal());

        // Create and place order
        Order order = new Order(customer);
        order.placeOrder();

        // Example with total < 500
        Customer customer2 = new Customer("Jane Smith", "456 Elm St");
        customer2.getCart().addProduct(p2); // Only mouse, total 20 < 500
        Order order2 = new Order(customer2);
        order2.placeOrder();
    }
}