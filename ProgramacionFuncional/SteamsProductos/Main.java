package ProgramacionFuncional.SteamsProductos;

import java.util.UUID;

public class Main {
     public static void main(String[] args) { 
        ProductRepository repo = new ProductRepository();
        ProductService service = new ProductService(repo);

        // ➕ agregar productos
        service.add(new Product(UUID.randomUUID().toString(), "Laptop", 800000, 10));
        service.add(new Product(UUID.randomUUID().toString(), "Mouse", 15000, 50));
        service.add(new Product(UUID.randomUUID().toString(), "Teclado", 30000, 20));

        // 📋 listar
        service.listAll().forEach(System.out::println);

        // 🔍 buscar
        service.searchByName("lap").forEach(System.out::println);

        // 💰 rango de precios
        service.filterByPrice(10000, 50000).forEach(System.out::println);

        // 🧠 producto más caro
        service.getMostExpensive()
                .ifPresent(p -> System.out.println("Más caro: " + p));

        // 🔄 actualizar stock
        String id = repo.findAll().get(0).id();
        service.updateStock(id, 99);

        // ❌ eliminar
        service.delete(id);
     }
}
