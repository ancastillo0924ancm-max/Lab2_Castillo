/*
 Nombre: Alexandra Natasha Castillo Mackliff
 NRC: 37712
 Fecha: 17/12/2026
Ejercicio E2: Matriz de consumo eléctrico
 */
public class E2_LAB2 {

    static int totalFila(int[][] m, int f) {
        int suma = 0;
        for (int c = 0; c < m[f].length; c++) {
            suma += m[f][c];
        }
        return suma;
    }

    static int totalColumna(int[][] m, int c) {
        int suma = 0;
        for (int f = 0; f < m.length; f++) {
            suma += m[f][c];
        }
        return suma;
    }

    public static void main(String[] args) {
        int[][] consumo = {
            {120, 135, 128, 140, 150, 145},
            { 95, 100,  98, 110, 105, 102},
            {210, 220, 205, 230, 240, 235},
            { 80,  85,  90,  88,  92,  95}
        };
        String[] meses = {"Ene", "Feb", "Mar", "Abr", "May", "Jun"};

        System.out.println("Consumo total por casa:");
        int casaMax = 0;
        int totalMax = totalFila(consumo, 0);
        for (int f = 0; f < consumo.length; f++) {
            int t = totalFila(consumo, f);
            System.out.println("  Casa " + (f + 1) + ": " + t + " kWh");
            if (t > totalMax) {
                totalMax = t;
                casaMax = f;
            }
        }

        System.out.println("Consumo total por mes:");
        int mesMax = 0;
        int totalMes = totalColumna(consumo, 0);
        for (int c = 0; c < meses.length; c++) {
            int t = totalColumna(consumo, c);
            System.out.println("  Mes " + (c + 1) + " (" + meses[c] + "): " + t + " kWh");
            if (t > totalMes) {
                totalMes = t;
                mesMax = c;
            }
        }

        System.out.println("Casa de mayor consumo: casa " + (casaMax + 1) + " con " + totalMax + " kWh");
        System.out.println("Mes de mayor consumo: mes " + (mesMax + 1) + " con " + totalMes + " kWh");
    }
}