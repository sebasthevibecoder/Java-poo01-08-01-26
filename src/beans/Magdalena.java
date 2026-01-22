package beans;

public class Magdalena {

     // 1º) Atributos

    private int id;
    private String nombre;
    private double precio;
    private boolean hasChocolate;
    // 2º) Constructores - Mismo nombre de la clase
         // 2.1 - Constructor Vacío (Debe ser público por norma general.
    public Magdalena(String nombre) {

        this.nombre = nombre;
    }
    public String getNombre() {
        return this.nombre;
    }
    public String printNombre(){
        return this.nombre;
    }

    // 3º) Métodos (Funciones/Procedimientos
        // getter/setters
    // fin
}
