/*
 Nombre: Alexandra Natasha Castillo Mackliff
 NRC: 37712
 Fecha: 17/12/2026
 Ejercicio E1: Registro de notas. 
 */

import java.util.Scanner;

public class E1_LAB2 {

    static void cargar(Scanner sc, double[] v) {
        for (int i = 0; i < v.length; i++) {
            double nota;
            do {
                System.out.print("Nota del estudiante " + (i + 1) + ": ");
                nota = sc.nextDouble();
                if (nota < 0 || nota > 20) {
                    System.out.println("  Nota inválida, debe estar entre 0 y 20.");
                }
            } while (nota < 0 || nota > 20);
            v[i] = nota;
        }
    }

    static double promedio(double[] v) {
        double suma = 0;
        for (int i = 0; i < v.length; i++) {
            suma += v[i];
        }
        return suma / v.length;
    }

    static int posMayor(double[] v) {
        int pos = 0;
        for (int i = 1; i < v.length; i++) {
            if (v[i] > v[pos]) {
                pos = i;
            }
        }
        return pos;
    }

    static int contarAprobados(double[] v) {
        int cont = 0;
        for (int i = 0; i < v.length; i++) {
            if (v[i] >= 14) {
                cont++;
            }
        }
        return cont;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de estudiantes: ");
        int n = sc.nextInt();
        double[] notas = new double[n];
        cargar(sc, notas);

        int p = posMayor(notas);
        System.out.printf("Promedio: %.2f%n", promedio(notas));
        System.out.printf("Mejor nota: %.2f (estudiante %d)%n", notas[p], p + 1);
        System.out.println("Aprobados: " + contarAprobados(notas));
    }
}