import java.util.ArrayDeque;
import java.util.Deque;

public class deque {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();

        deque.addLast("A");
        deque.addLast("B");
        deque.addLast("C");
        System.out.println("Deque después de addLast: " + deque);

        deque.addFirst("X");
        deque.addFirst("Y");
        System.out.println("Deque después de addFirst: " + deque);

        System.out.println("Primero: " + deque.peekFirst());
        System.out.println("Último: " + deque.peekLast());

        String eliminadoInicio = deque.removeFirst();
        String eliminadoFinal = deque.removeLast();
        System.out.println("Eliminado del inicio: " + eliminadoInicio);
        System.out.println("Eliminado del final: " + eliminadoFinal);

        System.out.println("Deque final: " + deque);
    }
}
