/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Nodos.NodoExpediente;

/**
 *
 * @author aUreLi0
 */
//Realizado por: Melissa Ruiz
public class Dependencia {
    public NodoExpediente ultimo;
    public NodoExpediente frente;
    public int conta;
    public String codigo;
    public String nombre;

    public Dependencia(String codigo, String nombre) {
        this.ultimo =  null;
        this.frente = null;
        this.codigo = codigo;
        this.nombre = nombre;
        this.conta = 0;
    }
    
    public void encolar(Expediente n) {
        NodoExpediente nuevo = new NodoExpediente(n);
        if (frente == null) {
            frente = ultimo = nuevo;
        } else {
            nuevo.siguiente = ultimo;
            ultimo.anterior = nuevo;
            ultimo = nuevo;
        }
        conta++;
    }
    
    public Expediente decolar() {
        if (estaVacia()) {
            return null;
        }
        Expediente n = frente.elemento;
        frente = frente.anterior;
        conta--;
        return n;
    }
    
    //utilizado en la pantalla de registrar movimiento
    public void destinoExpediente(Dependencia nuevaDep) {
        if (!estaVacia()) {
            Expediente temp = this.decolar(); //descola el primer valor
            if (temp != null) {
                //añade seguimiento y nuevo documento al expediente
                temp.agregarSeguimiento(nuevaDep);
                temp.agregarDocumeto(nuevaDep);
                //ingresa a la nueva cola
                nuevaDep.encolar(temp);
            }
        }
    }
    

    public boolean estaVacia() {
        return frente == null;
    }
    
}
