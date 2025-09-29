import java.util.PriorityQueue;

public class priority_queve {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();


        pq.add(10);
        pq.add(5);
        pq.add(20);
        pq.add(1);

        System.out.println("Cola de prioridad: " + pq);

        System.out.println("Elemento con mayor prioridad: " + pq.peek());

        System.out.println("Elementos en orden de prioridad:");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
    }
}
