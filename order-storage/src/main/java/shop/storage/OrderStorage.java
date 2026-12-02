package shop.storage;
import shop.processing.Product;import java.util.*;
public class OrderStorage {
 private final List<Product> orders=new ArrayList<>();
 public synchronized void save(Product product){orders.add(Objects.requireNonNull(product));}
 public synchronized List<Product> getOrders(){return List.copyOf(orders);}
}
