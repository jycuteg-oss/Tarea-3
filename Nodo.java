/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbol_jorgeycute;

/*
Clase Nodo:
Este archivo define cómo luce un nodo dentro del árbol B.
Cada nodo puede guardar varias claves y también referencias a sus hijos.
La idea es que el árbol se mantenga balanceado gracias a esta estructura.
*/
public class Nodo {
    int[] claves;      // aquí guardo las claves que van dentro del nodo
    int t;             // grado mínimo del árbol (lo define el usuario al inicio)
    Nodo[] hijos;      // referencias a los hijos del nodo
    int n;             // número actual de claves en este nodo
    boolean esHoja;    // me dice si el nodo es hoja (no tiene hijos)

    // Constructor: cuando creo un nodo, le digo su grado y si es hoja
    public Nodo(int t, boolean esHoja) {
        this.t = t;
        this.esHoja = esHoja;
        this.claves = new int[2 * t - 1];   // máximo de claves que puede tener
        this.hijos = new Nodo[2 * t];       // máximo de hijos que puede tener
        this.n = 0;                         // al inicio está vacío
    }

    // Método buscar: recorre las claves y baja al hijo si no encuentra
    public Nodo buscar(int k) {
        int i = 0;
        while (i < n && k > claves[i]) {
            i++;
        }
        if (i < n && claves[i] == k) {
            return this; // encontré la clave en este nodo
        }
        if (esHoja) {
            return null; // si es hoja y no está, ya no hay dónde buscar
        }
        return hijos[i].buscar(k); // sigo buscando en el hijo correspondiente
    }
}


