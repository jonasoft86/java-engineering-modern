package VirtualThreads.LastMile;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class OrderOrchestrator {

    private final InventoryService inventoryService = new InventoryService();
    private final PaymentService paymentService = new PaymentService();
    private final DispatchService dispatchService = new DispatchService();

    private final ExecutorService executor = VirtualThreadExecutorProvider.executor();

    public void processOrder(Order order) {

        try {
            // 1. Validaciones en paralelo
            Future<Boolean> inventoryFuture = executor.submit(() -> inventoryService.reserve(order));
            Future<Boolean> paymentFuture = executor.submit(() -> paymentService.processPayment(order));

            boolean inventoryOk = inventoryFuture.get();
            boolean paymentOk = paymentFuture.get();

            if (!inventoryOk || !paymentOk) {
                order.updateStatus(OrderStatus.FAILED);
                return;
            }

            order.updateStatus(OrderStatus.PAID);

            // 2. Dispatch (también en VT)
            Future<DispatchResult> dispatchFuture =
                executor.submit(() -> dispatchService.dispatch(order));

            DispatchResult result = dispatchFuture.get();

            order.updateStatus(OrderStatus.DISPATCHED);

            System.out.println("Orden " + order.getId() + " asignada a " + result.driverId());

            // 3. Tracking async
            executor.submit(() -> track(order));

        } catch (Exception e) {
            order.updateStatus(OrderStatus.FAILED);
        }
    }

    private void track(Order order) {
        try {
            order.updateStatus(OrderStatus.IN_TRANSIT);
            Thread.sleep(1000);

            order.updateStatus(OrderStatus.DELIVERED);
            System.out.println("Orden entregada: " + order.getId());

        } catch (InterruptedException ignored) {}
    }
}