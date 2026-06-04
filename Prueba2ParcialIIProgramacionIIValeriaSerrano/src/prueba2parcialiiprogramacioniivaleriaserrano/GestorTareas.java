package prueba2parcialiiprogramacioniivaleriaserrano;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author valer
 */
public class GestorTareas {
    protected File file;

    public void setFileTareas(String ruta) throws IOException 
    {
        file= new File(ruta);
        if(file.exists()==false)
        {
            file.createNewFile();
        }
    }
    
    public void agregarTarea(boolean append) throws IOException
    {
        try(FileWriter fw= new FileWriter(this.file, append))
        {
            System.out.println("Ingrese la nueva tarea: ");
            String tarea= Main.lea.nextLine();
            fw.write("[ ]"+tarea+"\n");
            System.out.println("Tarea agregada: "+tarea);
        }
    }
    
    public void leerTareas() throws IOException
    {
        try(FileReader fr= new FileReader(this.file))
        {
            char buffer[]= new char[(int) file.length()];
            int bytes= fr.read(buffer);
            System.out.println("LISTA DE TAREAS\n=================\n");
            System.out.println(buffer);
        }
    }
    
    public void completarTarea() throws IOException
    {
        FileReader fr= new FileReader(this.file);
        char buffer[]= new char[(int) file.length()];
        fr.read(buffer);
        fr.close();
        String contenidoFile= new String(buffer);
        String[] arregloTareas= contenidoFile.split("\n");
        System.out.println("Numero de tarea a completar: ");
        int numero= Main.lea.nextInt();
        if(numero>=1 && numero<= arregloTareas.length)
        {
            String tareaPosicionCorrecta = arregloTareas[numero-1];
            arregloTareas[numero-1]=tareaPosicionCorrecta.replace("[ ]", "[/]");//no pude ponerle el check
            FileWriter fw= new FileWriter(file);
            for (int i = 0; i < arregloTareas.length; i++) {
                fw.write(arregloTareas[i]+"\n");
            }
            fw.close();
            System.out.println("Tarea #"+numero+" completada.");
        }
        else
        {
            System.out.println("Numero fuera del rango.");
        }
    }
}

