/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.nodosdobles;

/**
 * pruebas de las listas dobles
 * @author Kevyn Raul Hernandez Gallegos
 */
public class Nodosdobles {
    
    public static void main(String[] args) {
        ListaDoble lista = new ListaDoble();

        System.out.println("========== PRUEBA insertarOrdenado ==========");
        lista.insertarOrdenado(50);   // estaba vacia
        lista.insertarOrdenado(20);   // mas chico, al inicio
        lista.insertarOrdenado(80);   // mas grande, al final
        lista.insertarOrdenado(35);   // en medio
        lista.insertarOrdenado(65);   // en medio
        lista.insertarOrdenado(50);   // repetido a proposito
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println("Cabeza: " + lista.obtenerNodo(1).getDato() + "   Cola: " + lista.obtenerNodo(lista.getTamanio()).getDato());
        System.out.println();

        System.out.println("========== PRUEBA insertarEnPosicion ==========");
        System.out.println("Insertar 10 en la posicion 1 (al inicio):");
        lista.insertarEnPosicion(1, 10);
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println("Cabeza: " + lista.obtenerNodo(1).getDato() + "   Cola: " + lista.obtenerNodo(lista.getTamanio()).getDato());
        System.out.println();

        System.out.println("Insertar 99 en la posicion 4 (en medio):");
        lista.insertarEnPosicion(4, 99);
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("Insertar en posiciones que no existen (0 y 50):");
        lista.insertarEnPosicion(0, 5);
        lista.insertarEnPosicion(50, 5);
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("========== PRUEBA eliminarEnPosicion ==========");
        System.out.println("Eliminar posicion 1: se elimino " + lista.eliminarEnPosicion(1));
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println("Cabeza: " + lista.obtenerNodo(1).getDato() + "   Cola: " + lista.obtenerNodo(lista.getTamanio()).getDato());
        System.out.println();

        System.out.println("Eliminar posicion 3 (en medio): se elimino " + lista.eliminarEnPosicion(3));
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("Eliminar la ultima posicion: se elimino " + lista.eliminarEnPosicion(lista.getTamanio()));
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println("Cabeza: " + lista.obtenerNodo(1).getDato() + "   Cola: " + lista.obtenerNodo(lista.getTamanio()).getDato());
        System.out.println();

        System.out.println("Eliminar posicion 30 (no existe):");
        System.out.println("Resultado: " + lista.eliminarEnPosicion(30));
        System.out.println();

        System.out.println("========== PRUEBA eliminarPorValor ==========");
        System.out.println("Eliminar 20 (es la cabeza): " + lista.eliminarPorValor(20));
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("Eliminar 50 (en medio): " + lista.eliminarPorValor(50));
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("Eliminar 65 (es la cola): " + lista.eliminarPorValor(65));
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println("Cabeza: " + lista.obtenerNodo(1).getDato() + "   Cola: " + lista.obtenerNodo(lista.getTamanio()).getDato());
        System.out.println();

        System.out.println("Eliminar 1000 (no existe): " + lista.eliminarPorValor(1000));
        System.out.println();

        System.out.println("========== PRUEBA eliminarUltimo ==========");
        System.out.println("eliminarUltimo(): " + lista.eliminarUltimo());
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("eliminarUltimo(): " + lista.eliminarUltimo());
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("Con la lista vacia, eliminarUltimo(): " + lista.eliminarUltimo());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("========== PRUEBA con un solo elemento ==========");
        lista.insertarOrdenado(42);
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("eliminarPorValor(42): " + lista.eliminarPorValor(42));
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Tamanio: " + lista.getTamanio());
        System.out.println();

        System.out.println("Se puede volver a usar despues de vaciarla?");
        lista.insertarOrdenado(7);
        lista.insertarOrdenado(3);
        System.out.println("Ida:     " + lista.toString());
        System.out.println("Regreso: " + lista.toStringAlReves());
        System.out.println("Tamanio: " + lista.getTamanio());
    }
    
}
