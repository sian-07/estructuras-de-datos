import java.util.*;

public class set {
    public static void main(String[] args) {

        Set<String> hashSet = new HashSet<>();
        hashSet.add("Manzana");
        hashSet.add("Banana");
        hashSet.add("Naranja");
        hashSet.add("Manzana"); 
        System.out.println("HashSet (sin orden garantizado): " + hashSet);

        Set<String> treeSet = new TreeSet<>();
        treeSet.add("Manzana");
        treeSet.add("Banana");
        treeSet.add("Naranja");

        System.out.println("TreeSet (ordenado): " + treeSet);

        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Manzana");
        linkedHashSet.add("Banana");
        linkedHashSet.add("Naranja");

        System.out.println("LinkedHashSet (orden de inserción): " + linkedHashSet);

        System.out.println("\nRecorriendo el HashSet:");
        for (String fruta : hashSet) {
            System.out.println(fruta);
        }

        if (hashSet.contains("Banana")) {
            System.out.println("\nSí contiene Banana ✅");
        }
    }
}
