/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba2parcialiiprogramacioniivaleriaserrano;

import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author valer
 */
public class Main {
    static Scanner lea= new Scanner(System.in);
    static GestorTareas tareas= new GestorTareas();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opcion=0;
        do
        {
            System.out.println("GESTOR DE TAREAS\n=================\n1. Agregar tarea\n2. Mostrar Tareas \n3.Completar tarea\n4. Salir\nSelecciona una opción: ");
            opcion= lea.nextInt();lea.nextLine();
            try
            {
                tareas.setFileTareas("tareas.txt");
                switch(opcion)
                {
                    case 1:
                        tareas.agregarTarea(true);
                        break;
                    case 2:
                        tareas.leerTareas();
                        break;
                    case 3:
                        tareas.completarTarea();
                        break;
                    case 4:
                        System.out.println("BYE");
                        break;
                }
            }
            catch(IOException e)
            {
                System.out.println("");
            }
        }while(opcion!=4);
    }
    
}
