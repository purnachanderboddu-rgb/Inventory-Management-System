import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class InventoryManager {
    // HashMap stores each product using its ID as the key.
    private HashMap<Integer, Product> products = new HashMap<>();

    public boolean addProduct(Product product) {
        if (products.containsKey(product.getId())) {
            return false;
        }
        products.put(product.getId(), product);
        return true;
    }

    public ArrayList<Product> getAllProducts() {
        // ArrayList is used to return a list of products for displaying.
        return new ArrayList<>(products.values());
    }

    public Product searchProduct(int id) {
        return products.get(id);
    }

    public boolean updateProduct(int id, String name, int quantity, double price) {
        Product product = products.get(id);
        if (product == null) {
            return false;
        }
        product.setName(name);
        product.setQuantity(quantity);
        product.setPrice(price);
        return true;
    }

    public boolean deleteProduct(int id) {
        return products.remove(id) != null;
    }

    public void displayProducts() {
        ArrayList<Product> list = getAllProducts();
        if (list.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Product product : list) {
            System.out.println(product);
        }
    }
}
