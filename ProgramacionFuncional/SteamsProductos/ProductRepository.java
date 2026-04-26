package ProgramacionFuncional.SteamsProductos;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ProductRepository {

    private final Map<String, Product> products = new ConcurrentHashMap<>();

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    public void save(Product product) {
        products.put(product.id(), product);
    }

    public void delete(String id) {
        products.remove(id);
    }
}
