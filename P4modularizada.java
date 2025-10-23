package tema2_debug;

import java.util.Scanner;

public class MediaNotas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numAlumnos = Alumnos(sc);
        double media = calcularMedia(sc, numAlumnos);

        System.out.println("La media del grupo es: " + media);

        sc.close();
    }

    //Introducir numero alumnos
    public static int Alumnos(Scanner sc) {
        System.out.print("Introduce el número de alumnos: ");
        return sc.nextInt();
    }

    //Calcular media
    public static double calcularMedia(Scanner sc, int numAlumnos) {
        double suma = 0;

        for (int i = 1; i <= numAlumnos; i++) {
            double nota = leerNota(sc, i);
            suma += nota;
        }
        //devuelve la suma
        return suma / numAlumnos;
    }

    //Introducir nota
    public static double leerNota(Scanner sc, int alumnonota) {
        double nota = -1;

        while (nota < 0 || nota > 10) {
            System.out.print("Introduce la nota del alumno " + alumnonota + " (0 a 10): ");
            if (sc.hasNextDouble()) {
                nota = sc.nextDouble();
                if (nota < 0 || nota > 10) {
                    System.out.println("La nota debe estar entre 0 y 10.");
                }
            } else {
                sc.next(); 
            }
        }
        //devuelve nota
        return nota;
    }
}
