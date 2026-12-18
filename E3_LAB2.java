/*
 Nombre: Alexandra Natasha Castillo Mackliff
 NRC: 37712
 Fecha: 17/12/2026
 Ejercicio E3: Ordenación por selección y burbuja con bandera.
 */
public class E3_LAB2 {


    static int seleccion(int[] v) {
        int comparaciones = 0;
        for (int i = 0; i < v.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < v.length; j++) {
                comparaciones++;
                if (v[j] < v[min]) {
                    min = j;
                }
            }
            int aux = v[i];
            v[i] = v[min];
            v[min] = aux;
        }
        return comparaciones;
    }


    static int burbuja(int[] v) {
        int comparaciones = 0;
        boolean huboCambio = true;
        for (int i = 0; i < v.length - 1 && huboCambio; i++) {
            huboCambio = false;
            for (int j = 0; j < v.length - 1 - i; j++) {
                comparaciones++;
                if (v[j] > v[j + 1]) {
                    int aux = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = aux;
                    huboCambio = true;
                }
            }
        }
        return comparaciones;
    }

    static void mostrar(String texto, int[] v) {
        System.out.print(texto);
        for (int i = 0; i < v.length; i++) {
            System.out.print(v[i] + (i < v.length - 1 ? ", " : "\n"));
        }
    }

    public static void main(String[] args) {
        int[] original = {45, 12, 78, 3, 56, 23, 89, 34};

        int[] a = original.clone();
        int[] b = original.clone();
        int selDes = seleccion(a);
        int burDes = burbuja(b);
        mostrar("Selección ordenó: ", a);
        mostrar("Burbuja ordenó:   ", b);


        int[] c = a.clone();
        int[] d = a.clone();
        int selOrd = seleccion(c);
        int burOrd = burbuja(d);

        System.out.println();
        System.out.printf("%-18s %-10s %-10s%n", "Caso", "Selección", "Burbuja");
        System.out.printf("%-18s %-10d %-10d%n", "Desordenado (8)", selDes, burDes);
        System.out.printf("%-18s %-10d %-10d%n", "Ya ordenado (8)", selOrd, burOrd);
    }
}