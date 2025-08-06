import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

class Product {
    private String productId;
    private String name;
    private double price;
    private int stockQuantity;

    // Constructor
    public Product(String productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    
    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    // Display 
    public String toString() {
        return "Product ID: " + productId + ", Name: " + name + ", Price: $" + String.format("%.2f", price) + ", Stock: " + stockQuantity;
    }
}

// ShoppingCart class 
class ShoppingCart {
    private List<Product> items;

    // Constructor
    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    // Getter for items
    public List<Product> getItems() {
        return items; // Or return new ArrayList<>(items) for a defensive copy
    }

    // Add product to cart
    public void addItem(Product product, int quantity) {
        if (product.getStockQuantity() >= quantity) {
            product.setStockQuantity(product.getStockQuantity() - quantity);
            for (int i = 0; i < quantity; i++) {
                items.add(product);
            }
            System.out.println(quantity + " x " + product.getName() + " added to cart.");
        } else {
            System.out.println("Insufficient stock for " + product.getName() + ". Available: " + product.getStockQuantity());
        }
    }

    // Remove product from cart
    public void removeItem(Product product, int quantity) {
        int count = 0;
        for (Product item : items) {
            if (item.getProductId().equals(product.getProductId())) {
                count++;
            }
        }
        if (count >= quantity) {
            for (int i = 0; i < quantity; i++) {
                items.remove(product);
            }
            product.setStockQuantity(product.getStockQuantity() + quantity);
            System.out.println(quantity + " x " + product.getName() + " removed from cart.");
        } else {
            System.out.println("Not enough " + product.getName() + " in cart to remove.");
        }
    }

    // Calculate total price
    public double calculateTotal() {
        double total = 0;
        for (Product item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // Display cart contents
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            System.out.println("Shopping Cart Contents:");
            for (Product item : items) {
                System.out.println("* " + item);
            }
            System.out.println("Total: $" + String.format("%.2f", calculateTotal()));
        }
    }
}

// Order class extending ShoppingCart
class Order extends ShoppingCart {
    private String orderId;
    private LocalDateTime orderDate;

    // Constructor
    public Order(String orderId, ShoppingCart cart) {
        super();
        this.orderId = orderId;
        this.orderDate = LocalDateTime.now();
        // Copy items from cart to order
        for (Product item : cart.getItems()) {
            addItem(item, 1);
        }
      
    }

    // Getter for items (to access ShoppingCart's items)
    public List<Product> getItems() {
        return super.getItems();
    }

    // Override displayCart to show order details
    @Override
    public void displayCart() {
        System.out.println("Order ID: " + orderId + ", Date: " + orderDate);
        super.displayCart();
    }
}


class ECommerceSystem {
    public static void main(String[] args) {
       
        Product p1 = new Product("P001", "Wireless Headphones", 59.99, 100);
        Product p2 = new Product("P002", "Graphic T-Shirt", 19.99, 200);
        Product p3 = new Product("P003", "Smartwatch", 129.99, 50);

        // shopping cart
        ShoppingCart cart = new ShoppingCart();

        // Add items to cart
        cart.addItem(p1, 2);
        cart.addItem(p2, 3);
        cart.addItem(p3, 1);
        System.out.println("------------------------------------------------------------------");

        // Display cart
        cart.displayCart();
        System.out.println("-------------------------------------------------------------------");

        // Remove an item
        cart.removeItem(p2, 1);
         System.out.println("------------------------------------------------------------------");

        // Display updated cart
        cart.displayCart();
         System.out.println("------------------------------------------------------------------");

        // Create an order
        Order order = new Order("ORD001", cart);
         System.out.println("------------------------------------------------------------------");

        // Display order details
        order.displayCart();
        System.out.println("------------------------------------------------------------------");
    }
}
