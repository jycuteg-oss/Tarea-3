/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbol_jorgeycute;

public class ArbolB {
    Nodo raiz;   // nodo raíz del árbol
    int t;       // grado mínimo del árbol

    // Constructor: recibe el grado y crea la raíz como hoja
    public ArbolB(int t) {
        this.t = t;
        this.raiz = new Nodo(t, true);
    }

    // Método buscar: delega en la raíz
    public Nodo buscar(int k) {
        if (raiz == null) {
            return null;
        } else {
            return raiz.buscar(k);
        }
    }

    // Método insertar: inserta una clave en el árbol
    public void insertar(int k) {
        Nodo r = raiz;
        if (r.n == 2 * t - 1) { // si la raíz está llena
            Nodo s = new Nodo(t, false);
            s.hijos[0] = r;
            dividirHijo(s, 0, r);
            int i = 0;
            if (s.claves[0] < k) {
                i++;
            }
            insertarNoLleno(s.hijos[i], k);
            raiz = s;
        } else {
            insertarNoLleno(r, k);
        }
    }

    // Método auxiliar: insertar en un nodo que no está lleno
    private void insertarNoLleno(Nodo x, int k) {
        int i = x.n - 1;
        if (x.esHoja) {
            while (i >= 0 && k < x.claves[i]) {
                x.claves[i + 1] = x.claves[i];
                i--;
            }
            x.claves[i + 1] = k;
            x.n = x.n + 1;
        } else {
            while (i >= 0 && k < x.claves[i]) {
                i--;
            }
            i++;
            if (x.hijos[i].n == 2 * t - 1) {
                dividirHijo(x, i, x.hijos[i]);
                if (k > x.claves[i]) {
                    i++;
                }
            }
            insertarNoLleno(x.hijos[i], k);
        }
    }

    // Método auxiliar: dividir un hijo lleno en dos nodos
    private void dividirHijo(Nodo x, int i, Nodo y) {
        Nodo z = new Nodo(t, y.esHoja);
        z.n = t - 1;
        for (int j = 0; j < t - 1; j++) {
            z.claves[j] = y.claves[j + t];
        }
        if (!y.esHoja) {
            for (int j = 0; j < t; j++) {
                z.hijos[j] = y.hijos[j + t];
            }
        }
        y.n = t - 1;
        for (int j = x.n; j >= i + 1; j--) {
            x.hijos[j + 1] = x.hijos[j];
        }
        x.hijos[i + 1] = z;
        for (int j = x.n - 1; j >= i; j--) {
            x.claves[j + 1] = x.claves[j];
        }
        x.claves[i] = y.claves[t - 1];
        x.n = x.n + 1;
    }

    // Método eliminar: implementación básica para nodos hoja
    public void eliminar(int k) {
        if (raiz == null) {
            System.out.println("El árbol está vacío.");
            return;
        }

        eliminarClave(raiz, k);

        // Si la raíz quedó sin claves y no es hoja, ajustamos
        if (raiz.n == 0 && !raiz.esHoja) {
            raiz = raiz.hijos[0];
        }
    }

    // Método auxiliar para eliminar en un nodo
    private void eliminarClave(Nodo nodo, int k) {
        int i = 0;
        while (i < nodo.n && k > nodo.claves[i]) {
            i++;
        }

        // Caso 1: la clave está en este nodo
        if (i < nodo.n && nodo.claves[i] == k) {
            if (nodo.esHoja) {
                // Eliminar directamente de la hoja
                for (int j = i; j < nodo.n - 1; j++) {
                    nodo.claves[j] = nodo.claves[j + 1];
                }
                nodo.n--;
                System.out.println("Clave " + k + " eliminada de hoja.");
            } else {
                // Para simplificar, aún no implementamos eliminación en nodos internos
                System.out.println("Eliminación en nodos internos aún no implementada.");
            }
        } else {
            // Caso 2: la clave no está en este nodo
            if (nodo.esHoja) {
                System.out.println("La clave " + k + " no existe en el árbol.");
            } else {
                eliminarClave(nodo.hijos[i], k);
            }
        }
    }
}



