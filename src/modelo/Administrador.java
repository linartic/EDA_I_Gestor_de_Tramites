/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author aUreLi0
 */
public class Administrador {

    public ListaDobleExpediente listaExpedientes;
    public ArbolExpedientes arbolExpedientes;
    public ListaCircularExpediente listaAlertas;
    public PilaExpedientes pilaHistorial;
    public PilaExpFinalizados pilaFinalizados;

    //COLAS DEL SISTEMA
    public Dependencia mesaPartes; //1
    public Dependencia secretaria; //2
    public Dependencia direccion; //3
    public Dependencia facultad; //4
    public Dependencia atencion; //5

    public Administrador() {
        this.listaExpedientes = new ListaDobleExpediente();
        
        //creacion de las dependencia con codigo y nombre
        this.mesaPartes = new Dependencia("D001", "Mesa de partes");
        this.secretaria = new Dependencia("D002", "Secretaria Academica");
        this.direccion = new Dependencia("D003", "Direccion Academica");
        this.facultad = new Dependencia("D004", "Facultad");
        this.atencion = new Dependencia("D005", "Atencion al Cliente");

        this.arbolExpedientes = new ArbolExpedientes();
        this.listaAlertas = new ListaCircularExpediente();
        this.pilaHistorial = new PilaExpedientes();
        this.pilaFinalizados = new PilaExpFinalizados();
    }
    
    //ingreso de expedientes al historial
    public void registrarHistorial(Expediente exp) {
        pilaHistorial.apilar(exp);
    }
    
    public void ordenarAlertas() {
        listaAlertas.OrdenarPrioridad();
    }
    
    //utilizado en la pantalla de registro de movimiento
    public void IngresarAMesaPartes() {
        this.ordenarAlertas();
        this.listaAlertas.PasarACola(this.mesaPartes);

    }
    
    public void RegistarPredeterminado(){
        //implementado desde el apartado de LOGIN para tener expedientes registrados desde el inicio del programa
        
        //String dni, String nombre, String telefono, String email, String tipo
        Interesado i1 = new Interesado("50000000","Jose","999888777","J@gmail.com","Externo");
        Interesado i2 = new Interesado("60000000","Diego","945671234","D@gmail.com","Trabajador Ulima");
        Interesado i3 = new Interesado("70000000","Flavia","938536600","F@gmail.com","Externo");
        Interesado i4 = new Interesado("80000000","Lucia","915678002","L@gmail.com","Externo");
        Interesado i5 = new Interesado("90000000","Julio","957778033","Ju@gmail.com","Trabajador Ulima");
        
        //Interesado interesado, String asunto, int prioridad
        Expediente e1 = new Expediente(i1,"Solicitud de Constancia",3);
        Expediente e2 = new Expediente(i2,"Informe tecnico",1);
        Expediente e3 = new Expediente(i3,"Revision de documento",2);
        Expediente e4 = new Expediente(i4,"Seguimiento de solicitud",1);
        Expediente e5 = new Expediente(i5,"Informe de Actividades",2);
        
        
        Expediente[] nuevos = {e1,e2,e3,e4,e5};
        
        for (int i = 0; i < nuevos.length; i++) {
            nuevos[i].setDondeEsta(mesaPartes);
            nuevos[i].agregarSeguimiento(mesaPartes);
        
            //agregando documento
            nuevos[i].agregarDocumeto(mesaPartes);
        
            registrarHistorial(nuevos[i]);
            listaExpedientes.agregarFinal(nuevos[i]);
            arbolExpedientes.insertar(nuevos[i]);
            listaAlertas.agregar(nuevos[i]);
            
        }
        
    }
    
    public static int LevenshteinDistance (String cad1, String cad2){
        int[][] distancia = new int [cad1.length()+1][cad2.length()+1]; //+1 paraobtener los datos iniciales
        
        //  columna - i eliminaciones
        for (int i = 0; i <= cad1.length(); i++) { //recorrer todo cad1
            distancia[i][0] = i; 
        }
        // fila - j inserciones
        for (int j = 0; j <= cad2.length(); j++) { 
            distancia[0][j] = j; 
        }
        //rellenar distancia[][]
        for (int i = 1; i <= cad1.length(); i++) {
            for (int j = 1; j <= cad2.length(); j++) {
                if(cad1.charAt(i-1) == cad2.charAt(j-1)){
                    distancia[i][j] = distancia[i-1][j-1]; //Coinciden ... toma el valor de la diagonal superior izquierda
                    
                }else{
                    //Se asigna un valor según el dato que sea menor
                    int eliminar = distancia[i-1][j]; // dato superior
                    int insertar = distancia[i][j-1]; // dato de la izquierda
                    int sustituir = distancia[i-1][j-1]; // dato diagonal superior izquierda
                    
                    distancia[i][j] = 1 + Math.min(eliminar, Math.min(insertar, sustituir)); //elige el de menor valor
                }   
            }
        }
        return distancia[cad1.length()][cad2.length()]; //numero de cambios = ultima celda de la metriz
    }
    
    
    
        
    public static void main(String[] args) {
        System.out.println(LevenshteinDistance("gato","cato"));
    }

    
      

}
