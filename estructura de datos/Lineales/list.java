import java.util.LinkedList;

public class list {
    public static void main(String[] args) {
        LinkedList<String> nombres = new LinkedList<>();

        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("María");
        nombres.add("Pedro");

        System.out.println("Lista de nombres: " + nombres);

        System.out.println("Primer nombre: " + nombres.getFirst());
        System.out.println("Último nombre: " + nombres.getLast());

        nombres.remove("Luis");
        System.out.println("Después de eliminar a Luis: " + nombres);

        System.out.println("Recorriendo con for:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println("Posición " + i + ": " + nombres.get(i));
        }
    }
}
