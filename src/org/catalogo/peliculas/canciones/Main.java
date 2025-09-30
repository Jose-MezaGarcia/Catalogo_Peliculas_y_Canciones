package org.catalogo.peliculas.canciones;

import java.util.ArrayList;
public class Main{
    private ArrayList<pelicula> ListaPeliculas = new ArrayList<>();
    private ArrayList<canciones> listaCanciones = new ArrayList<>();
    private Scanner lectura = new Scanner(System.in);

    public Pelicula solicitarPelicula(){
        System.out.println("Añadir pelicula:");
        System.out.print("ID: ");
        int id = lectura.nextInt();
        lectura. nextLine();

        System.out.print("Nombre: ");
        String nombre = lectura.nextLine();

        System.out.print("Año: ");
        int anio = lectura.nextInt();

        System.out.print("Calificaciòn: ");
        int calificacionp = lectura.nextInt();

        System.out.print("Notas: ");
        String notas = lectura.nextLine();

        return new Pelicula (id, nombre, cantante, calificacion, notas);
    }

    public int menu(){
        System.out.println("\n Menú Catálogo");
        System.out.println("1.-Añadir Pelicula");
        System.out.println("2.-Añadir Canción");
        System.out.println("3.-Buscar pelicula por nombre ");
        System.out.println("4.-Buscar Canción por nombre");
        System.out.println("5.-Mostar todas las peliculas");
        System.out.println("6.Mostrar todas las canciones");
        System.out.println("7.-Salir");
        System.out.println("Opción: ");
        return lectura.nextInt();
    }

    public void agregarPelicula(pelicula p){
        ListaPeliculas.add(p);
    }

    public void agregarCanciones(canciones c){
        listaCanciones.add(c);
    }

    public Pelicula buscarPelicula(String nombre){
        for(pelicula p :ListaPeliculas){
            if(p.getNombre().equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }
    

    public pelicula buscarCanciones(String nombre){
        for(canciones c : listaCanciones){
            if(p.getNombre().equalsIgnoreCase(nombre)) return c;
        }
        return null;
    }

    public void mostarPeliculas(){
        System.out.println("Peliculas:");
        ListaPeliculas.forEach(System.out::println);
    }

    public void mostrarCanciones(){
        System.out.println("Canciones: ");
        listaCanciones.forEach(System.out::println);
    }

}