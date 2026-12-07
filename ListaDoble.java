/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.nodosdobles;

/**
 * Lista doblemente ligada, cada nodo sabe quien esta adelante y quien esta atras
 * cabeza es el primero y cola es el ultimo
 * las posiciones las cuento desde 1 como en la lista simple
 * @author Kevyn Raul Hernandez Gallegos
 */
public class ListaDoble {
   private int tamanio;
    private nodoDoble cabeza;
    private nodoDoble cola;

    public ListaDoble(){
        tamanio = 0;
        cabeza=null;
        cola=null;
    }

    public boolean estaVacia()
    {
        if(cabeza==null && cola==null)
        {
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * @return the tamanio
     */
    public int getTamanio() {
        return tamanio;
    }

    public boolean buscar (int dato){
        nodoDoble aux = cabeza;
        //lo cambie a aux != null porque con getSiguiente se saltaba el ultimo
        while(aux != null)
        {
            if(aux.getDato()==dato)
            {
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    //imprime normal, de la cabeza a la cola
    @Override
    public String toString(){
        String res = "";
        nodoDoble aux = cabeza;
        while (aux != null) // recorre hasta el ultimo nodo (y no truena si la lista esta vacia)
        {
            res = res + "<-- [" + aux.getDato() + "] -> ";
            aux = aux.getSiguiente();
        }
        res = res + "NULL";
        return res;
    }

    //imprime al reves, empieza en la cola y se va con getAnterior
    //si sale igual pero volteada quiere decir que los anterior estan bien
    public String toStringAlReves(){
        String res = "";
        nodoDoble aux = cola;
        while (aux != null)
        {
            res = res + "<-- [" + aux.getDato() + "] -> ";
            aux = aux.getAnterior();
        }
        res = res + "NULL";
        return res;
    }

    public nodoDoble obtenerNodo(int pos){
        if(pos <= 0 || pos > tamanio){
            return null;
        }

        nodoDoble aux = cabeza;

        for(int i = 1; i < pos; i++)
        {
            aux = aux.getSiguiente();
        }

        return aux;
    }

    public void actualizar(int pos, int dato)
    {
        nodoDoble referencia = obtenerNodo(pos);
        //si la posicion no existe obtenerNodo regresa null y se trababa
        if(referencia == null){
            System.out.println("Posicion no valida: " + pos);
            return;
        }
        referencia.setDato(dato);
    }

    public void insertarAlinicio(int dato){
        nodoDoble nuevo = new nodoDoble(dato);
        //caso uno en casso de que la lista este vacia
        if(estaVacia())
        {
            cola = nuevo;
        }
        else{
            //caso 2 la lista no esta vacia
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
        }
        tamanio++;
        cabeza = nuevo;
    }

    public void insertarAlFinal(int dato){
        // Creamos nuestro nodo
        nodoDoble nuevo = new nodoDoble(dato);
        // Caso 1: La lista está vacía
        if(estaVacia())
        {
            cabeza = nuevo;
        }
        // Caso 2: La lista tiene elementos
        else
        {
            nuevo.setAnterior(cola);
            cola.setSiguiente(nuevo);
        }
        tamanio++;
        cola = nuevo;
    }

    public int eliminarAlinicio(){
        if(estaVacia())
        {
            System.out.println("La lista esta vacia");
            return -1;
        }
        int dato = cabeza.getDato();
        //si nada mas hay uno, la lista se queda vacia y hay que quitar las dos
        if(tamanio == 1)
        {
            cabeza = null;
            cola = null;
        }
        else
        {
            cabeza = cabeza.getSiguiente();
            //el nuevo primero todavia apuntaba al que borre, por eso va null
            cabeza.setAnterior(null);
        }
        tamanio--; //se me habia olvidado restarle
        return dato;
    }

    //------------------ lo que se pidio en la tarea ------------------

    //aqui no hay que recorrer nada porque ya tenemos la cola
    public boolean eliminarUltimo(){
        if(estaVacia())
        {
            return false;
        }
        //si solo hay uno pasa lo mismo que en eliminarAlinicio
        if(tamanio == 1)
        {
            cabeza = null;
            cola = null;
        }
        else
        {
            cola = cola.getAnterior(); //el penultimo ahora es el ultimo
            cola.setSiguiente(null);   //y le quito el que tenia adelante
        }
        tamanio--;
        return true;
    }

    public void insertarEnPosicion(int pos, int dato){
        //Caso 1: que no se pueda
        if(pos <= 0 || pos > tamanio)
        {
            System.out.println("Posicion no valida: " + pos + ", rango del 1 al " + tamanio);
            return;
        }
        //Caso 2: si es la 1 pues es lo mismo que insertar al inicio
        if(pos == 1)
        {
            insertarAlinicio(dato);
            return;
        }
        //Caso 3: en medio. Agarro el nodo que esta en esa posicion
        //y el nuevo lo meto entre ese y el de atras
        nodoDoble actual = obtenerNodo(pos);
        nodoDoble ant = actual.getAnterior();
        nodoDoble nuevo = new nodoDoble(dato);

        //primero conecto el nuevo con sus dos vecinos
        nuevo.setAnterior(ant);
        nuevo.setSiguiente(actual);
        //luego los vecinos apuntan al nuevo
        ant.setSiguiente(nuevo);
        actual.setAnterior(nuevo);
        tamanio++;
    }

    public int eliminarEnPosicion(int pos){
        //Caso 1: posicion fuera del rango
        if(pos <= 0 || pos > tamanio)
        {
            System.out.println("Posicion no valida: " + pos + ", rango del 1 al " + tamanio);
            return -1;
        }
        //Caso 2: es el primero, uso el que ya tenia
        if(pos == 1)
        {
            return eliminarAlinicio();
        }
        //Caso 3: es el ultimo, guardo el dato antes de borrarlo
        if(pos == tamanio)
        {
            int dato = cola.getDato();
            eliminarUltimo();
            return dato;
        }
        //Caso 4: esta en medio
        nodoDoble objetivo = obtenerNodo(pos);
        int dato = objetivo.getDato();

        //el de atras ahora apunta al de adelante y al reves,
        //asi el objetivo ya queda fuera de la lista
        objetivo.getAnterior().setSiguiente(objetivo.getSiguiente());
        objetivo.getSiguiente().setAnterior(objetivo.getAnterior());
        tamanio--;
        return dato;
    }

    //borra el primero que encuentre con ese valor
    //voy contando la posicion y cuando lo encuentro uso eliminarEnPosicion
    //que ya revisa si es el primero, el ultimo o uno de en medio
    public boolean eliminarPorValor(int x){
        nodoDoble aux = cabeza;
        int pos = 1;
        while(aux != null)
        {
            if(aux.getDato() == x)
            {
                eliminarEnPosicion(pos);
                return true;
            }
            aux = aux.getSiguiente();
            pos++;
        }
        return false; //no estaba
    }
    
    //el que hicimos en la practica de las calificaciones pero ahora con anterior
    public void insertarOrdenado(int dato){
        //si esta vacia o es el mas chico se va al principio
        if(estaVacia() || dato < cabeza.getDato())
        {
            insertarAlinicio(dato);
            return;
        }
        //si es el mas grande se va al final, asi no recorro de gratis
        if(dato >= cola.getDato())
        {
            insertarAlFinal(dato);
            return;
        }
        //si no, avanzo hasta encontrar uno mas grande que el dato
        nodoDoble actual = cabeza;
        while(actual.getDato() <= dato)
        {
            actual = actual.getSiguiente();
        }
        //y lo meto antes de ese, igual que en insertarEnPosicion
        nodoDoble ant = actual.getAnterior();
        nodoDoble nuevo = new nodoDoble(dato);

        nuevo.setAnterior(ant);
        nuevo.setSiguiente(actual);
        ant.setSiguiente(nuevo);
        actual.setAnterior(nuevo);
        tamanio++;
    }
}
