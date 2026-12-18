/*
 Nombre: Alexandra Natasha Castillo Mackliff
 NRC: 37712
 Fecha: 17/12/2026
 Ejercicio E4: Búsqueda secuencial y binaria en 1000 códigos ordenados
 */
public class E4_LAB2 {

    static int pasos; 
    static int secuencial(int[] v, int buscado) {
        pasos = 0;
        for (int i = 0; i < v.length; i++) {
            pasos++;
            if (v[i] == buscado) {
                return i;
            }
        }
        return -1;
    }

    static int binaria(int[] v, int buscado) {
        pasos = 0;
        int inicio = 0;
        int fin = v.length - 1;
        while (inicio <= fin) {
            pasos++;
            int medio = (inicio + fin) / 2;
            if (v[medio] == buscado) {
                return medio;
            } else if (v[medio] < buscado) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] codigos = new int[1000];
        for (int i = 0; i < codigos.length; i++) {
            codigos[i] = 1000 + 3 * i; // 1000, 1003, 1006, ...
        }

        int[] buscar = {1000, 2500, 3997, 1001};
        System.out.printf("%-8s %-10s %-16s %-14s%n", "Código", "Posición", "Pasos secuencial", "Pasos binaria");
        for (int k = 0; k < buscar.length; k++) {
            int pos = secuencial(codigos, buscar[k]);
            int ps = pasos;
            binaria(codigos, buscar[k]);
            int pb = pasos;
            System.out.printf("%-8d %-10d %-16d %-14d%n", buscar[k], pos, ps, pb);
        }
    }
}