/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arbol_jorgeycute;

import java.util.Scanner;

/*
Clase principal:
Este archivo es el que interactúa con el usuario.
Aquí se pide el grado del árbol y se muestra un menú con las opciones.
*/
public class Arbol_JorgeYcute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el grado del árbol B: ");
        int grado = sc.nextInt();
        ArbolB arbol = new ArbolB(grado);

        int opcion;
        do {
            System.out.println("\n--- Menú Árbol B ---");
            System.out.println("1. Insertar clave");
            System.out.println("2. Eliminar clave");
            System.out.println("3. Buscar clave");
            System.out.println("4. Salir");
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese clave a insertar: ");
                    int ins = sc.nextInt();
                    arbol.insertar(ins);
                    System.out.println("Clave insertada correctamente.");
                    break;
                case 2:
                    System.out.print("Ingrese clave a eliminar: ");
                    int del = sc.nextInt();
                    arbol.eliminar(del);
                    break;
                case 3:
                    System.out.print("Ingrese clave a buscar: ");
                    int key = sc.nextInt();
                    Nodo res = arbol.buscar(key);
                    System.out.println(res != null ? "Clave encontrada" : "Clave no encontrada");
                    break;
            }
        } while (opcion != 4);

        sc.close();
    }
}


