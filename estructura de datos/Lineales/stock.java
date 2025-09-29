public class stock {
    public static void main(String[] args) {
        String[] productos = {"Laptop", "Mouse", "Teclado", "Monitor"};
        int[] stock = {5, 20, 10, 7};

        System.out.println("Stock inicial:");
        for (int i = 0; i < productos.length; i++) {
            System.out.println(productos[i] + " -> " + stock[i] + " unidades");
        }

        stock[0] -= 2;

        stock[2] += 5;

        System.out.println("\nStock actualizado:");
        for (int i = 0; i < productos.length; i++) {
            System.out.println(productos[i] + " -> " + stock[i] + " unidades");
        }
    }
}
