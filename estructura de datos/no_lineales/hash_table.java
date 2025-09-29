import java.util.Hashtable;

public class hash_table{
    public static void main(String[] args) {

        Hashtable<Integer, String> tabla = new Hashtable<>();

        tabla.put(1, "Manzana");
        tabla.put(2, "Banana");
        tabla.put(3, "Naranja");

        System.out.println("Contenido del Hashtable: " + tabla);

        System.out.println("Elemento con clave 2: " + tabla.get(2));

        tabla.put(2, "Sandía");
        System.out.println("Después de reemplazar clave 2: " + tabla);

        tabla.remove(3);
        System.out.println("Después de eliminar clave 3: " + tabla);

        System.out.println("\nRecorriendo con entrySet:");
        for (var entry : tabla.entrySet()) {
            System.out.println("Clave: " + entry.getKey() + ", Valor: " + entry.getValue());
        }

        if (tabla.containsKey(1)) {
            System.out.println("\nSí contiene la clave 1 ✅");
        }
        if (tabla.containsValue("Sandía")) {
            System.out.println("Sí contiene el valor Sandía ✅");
        }
    }
}
