package ProgramacionFuncional.SteamsProductos;

import java.util.*;

public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // 📋 Listar todos
    public List<Product> listAll() {
        return repo.findAll().stream()
                .sorted(Comparator.comparing(Product::price))
                .toList();
    }

    // 🔍 Buscar por ID
    public Optional<Product> getById(String id) {
        return repo.findById(id);
    }

    // ➕ Agregar producto
    public Product add(Product product) {
        repo.save(product);
        return product;
    }

    // ❌ Eliminar producto
    public boolean delete(String id) {
        Optional<Product> product = repo.findById(id);

        product.ifPresent(p -> repo.delete(p.id()));

        return product.isPresent();
    }

    // 🔎 Buscar por nombre (Streams)
    public List<Product> searchByName(String keyword) {
        return repo.findAll().stream()
                .filter(p -> p.name().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    // 💰 Filtrar por precio
    public List<Product> filterByPrice(double min, double max) {
        return repo.findAll().stream()
                .filter(p -> p.price() >= min && p.price() <= max)
                .toList();
    }

    // 🧠 Ejemplo PRO: obtener producto más caro
    public Optional<Product> getMostExpensive() {
        return repo.findAll().stream()
                .max(Comparator.comparing(Product::price));
    }

    // 🧠 Ejemplo PRO: actualizar stock (inmutable)
    public Optional<Product> updateStock(String id, int newStock) {
        return repo.findById(id)
                .map(p -> new Product(p.id(), p.name(), p.price(), newStock))
                .map(updated -> {
                    repo.save(updated);
                    return updated;
                });
    }
}
