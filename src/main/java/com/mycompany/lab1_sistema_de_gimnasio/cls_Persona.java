/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1_sistema_de_gimnasio;
import java.util.Scanner;

public class cls_Persona {
    private int idPersona;
    private String nombre;
    private String apellido;
    private String dNI;
    private String telefono;
    
    public cls_Persona(int idPersona,String nombre,String apellido,String dNI,String telefono){
        this.idPersona=idPersona;
        this.nombre=nombre;
        this.apellido=apellido;
        this.dNI=dNI;
        this.telefono=telefono;
    }
    public static void main(String args[]){
        cls_Persona persona1 =new cls_Persona(1,"Danilo","De la torre","75543378","909090873");
        cls_Persona persona2 =new cls_Persona(2,"Darwin","Llatas Rufasto ","75542378","905090873");
        cls_Persona persona3 =new cls_Persona(3,"Jonas","Pierre Lozano","75543478","929090873");
        cls_Persona persona4 =new cls_Persona(4,"Joel","Merdio Decimoquinto","65643378","976090873");
        
        
        System.out.println("Los Datos de las personas reguistradas son: ");
        System.out.println("-------------------------------------------------");
        persona1.mostrarDatos();
        System.out.println("-------------------------------------------------");
        persona2.mostrarDatos();
        System.out.println("-------------------------------------------------");
        persona3.mostrarDatos();
        System.out.println("-------------------------------------------------");
        persona4.mostrarDatos();
        
        cls_Persona personaNueva = new cls_Persona(0, "", "", "", "");
        personaNueva.agregarpersonas();
        
          
    }
    void mostrarDatos (){
        
        System.out.println("Id de la persona: "+idPersona );
        System.out.println("Nombre: " +nombre);
        System.out.println("Apellidos: " +apellido);
        System.out.println("DNI: " +dNI);
        System.out.println("Telefono: " +telefono);
           
    }
    void agregarpersonas(){
        Scanner lector = new Scanner(System.in);
        System.out.println("\n--- AGREGAR NUEVA PERSONA ---");

        System.out.print("Ingrese ID: ");
        this.idPersona = lector.nextInt();
        lector.nextLine(); 
        
        System.out.print("Nombre: ");
        this.nombre = lector.nextLine();
        
        System.out.print("Apellido: ");
        this.apellido = lector.nextLine();
        
        System.out.print("DNI: ");
        this.dNI = lector.nextLine();
        
        System.out.print("Telefono: ");
        this.telefono = lector.nextLine();
        
        System.out.println("\n Registro exitoso ");
        System.out.println("-------------------------------------------------");
        
        mostrarDatos();
    }
}
        