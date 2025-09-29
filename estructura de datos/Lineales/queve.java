import java.util.LinkedList;
import java.util.Queue;

public class queve {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();

        cola.add(10);
        cola.add(20);
        cola.add(30);

        System.out.println("Cola inicial: " + cola);

        System.out.println("Primer elemento (peek): " + cola.peek());

        int eliminado = cola.remove();
        System.out.println("Elemento eliminado: " + eliminado);
        System.out.println("Cola después de eliminar: " + cola);

        cola.add(40);
        System.out.println("Cola final: " + cola);

        System.out.println("\nRecorriendo la cola:");
        for (int num : cola) {
            System.out.println(num);
        }
    }
}
