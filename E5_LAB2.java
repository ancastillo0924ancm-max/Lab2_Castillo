/*
 Nombre: Alexandra Natasha Castillo Mackliff
 NRC: 37712
 Fecha: 17/12/2026
 Ejercicio E5: Inventario con vectores paralelos y menú.
 */
import java.util.Scanner;

public class E5_LAB2 {

    static int buscar(int[] codigo, int n, int x) {
        int pos = -1;
        for (int i = 0; i < n; i++) {
            if (codigo[i] == x) {
                pos = i;
            }
        }
        return pos;
    }

    static void ordenar(int[] codigo, int[] stock, int n) {
        for (int i = 0; i < n - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < n; j++) {
                if (codigo[j] < codigo[menor]) {
                    menor = j;
                }
            }
  
            int temp = codigo[i];
            codigo[i] = codigo[menor];
            codigo[menor] = temp;
            temp = stock[i];
            stock[i] = stock[menor];
            stock[menor] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] codigo = new int[50];
        int[] stock = new int[50];
        int n = 0; 
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- INVENTARIO ---");
            System.out.println("1. Agregar");
            System.out.println("2. Eliminar");
            System.out.println("3. Buscar");
            System.out.println("4. Ordenar y listar");
            System.out.println("0. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                if (n == 50) {
                    System.out.println("El inventario esta lleno");
                } else {
                    System.out.print("Codigo: ");
                    int c = sc.nextInt();
                    if (buscar(codigo, n, c) != -1) {
                        System.out.println("Ese codigo ya existe");
                    } else {
                        System.out.print("Stock: ");
                        codigo[n] = c;
                        stock[n] = sc.nextInt();
                        n++;
                        System.out.println("Producto agregado");
                    }
                }
            } else if (opcion == 2) {
                System.out.print("Codigo a eliminar: ");
                int pos = buscar(codigo, n, sc.nextInt());
                if (pos == -1) {
                    System.out.println("No se encontro el codigo");
                } else {
                    // muevo todo una posicion a la izquierda
                    for (int i = pos; i < n - 1; i++) {
                        codigo[i] = codigo[i + 1];
                        stock[i] = stock[i + 1];
                    }
                    n--;
                    System.out.println("Producto eliminado");
                }
            } else if (opcion == 3) {
                System.out.print("Codigo a buscar: ");
                int pos = buscar(codigo, n, sc.nextInt());
                if (pos == -1) {
                    System.out.println("No se encontro el codigo");
                } else {
                    System.out.println("Stock: " + stock[pos]);
                }
            } else if (opcion == 4) {
                ordenar(codigo, stock, n);
                System.out.println("Codigo\tStock");
                for (int i = 0; i < n; i++) {
                    System.out.println(codigo[i] + "\t" + stock[i]);
                }
            } else if (opcion != 0) {
                System.out.println("Opcion no valida");
            }
        }
        System.out.println("Programa terminado");
    }
}