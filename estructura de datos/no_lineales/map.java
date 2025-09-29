import java.util.*;

public class map {
    public static void main(String[] args) {

        Map<Integer, String> hashMap = new HashMap<>();
        hashMap.put(1, "Manzana");
        hashMap.put(2, "Banana");
        hashMap.put(3, "Naranja");
        hashMap.put(2, "Sandía"); 

        System.out.println("HashMap (sin orden garantizado): " + hashMap);

        Map<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "Naranja");
        treeMap.put(1, "Manzana");
        treeMap.put(2, "Banana");

        System.out.println("TreeMap (ordenado por clave): " + treeMap);

        Map<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(1, "Manzana");
        linkedHashMap.put(2, "Banana");
        linkedHashMap.put(3, "Naranja");

        System.out.println("LinkedHashMap (orden de inserción): " + linkedHashMap);

        System.out.println("\nFruta con clave 2 en hashMap: " + hashMap.get(2));

        System.out.println("\nRecorriendo hashMap:");
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            System.out.println("Clave: " + entry.getKey() + ", Valor: " + entry.getValue());
        }

        if (hashMap.containsKey(3)) {
            System.out.println("\nSí contiene la clave 3 ✅");
        }
        if (hashMap.containsValue("Sandía")) {
            System.out.println("Sí contiene el valor Sandía ✅");
        }
    }
}
