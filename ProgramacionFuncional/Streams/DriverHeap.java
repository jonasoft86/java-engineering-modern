package ProgramacionFuncional.Streams;

import java.util.PriorityQueue;

public class DriverHeap {

    PriorityQueue<DriverNode> heap = new PriorityQueue<>(
        (a, b) -> Double.compare(a.distance, b.distance)
    );

    void add(DriverNode node) {
        heap.add(node);
    }

    DriverNode pollBest() {
        return heap.poll();
    }
}

