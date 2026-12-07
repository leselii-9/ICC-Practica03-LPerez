import java.util.Scanner;

/**
 * Clase que simula una contestadora de teléfono con un arreglo de mensajes, permite guardar mensajes, escucharlos y marcarlos como escuchados.
 * @author Lesly Elizabeth Pérez Facio
 * @version 1.0
 */
 
public class Contestadora {

  /** Arreglo donde se guardan los mensajes */
  private Mensaje[] mensajes;
  
  /**
     * Constructor por omisión. Crea una contestadora con capacidad
     * para 10 mensajes.
     */
    public Contestadora() {
        this(10);
    }
    
    /**
     * Crea una contestadora con la capacidad indicada. Si la capacidad
     * no es positiva, se crea con capacidad para 10 mensajes.
     * @param capacidad - número máximo de mensajes que puede almacenar
     */
    public Contestadora(int capacidad) {
        mensajes = (capacidad > 0) ? new Mensaje[capacidad] : new Mensaje[10];
    }
    
    /**
     * Agrega un mensaje en la primera casilla que esté vacía (null) o que
     * contenga un mensaje ya escuchado. Si no hay espacio, lo avisa en pantalla
     * @param el mensaje a agregar
     */
    public void agregarMensaje(Mensaje mensaje) {
        boolean agregado = false;
        for (int i = 0; i < mensajes.length && !agregado; i++) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes[i] = mensaje;
                agregado = true;
            }
        }
        if (!agregado) {
            System.out.println("La Contestadora está llena!");
        }
    }
    
    /**
     * Muestra en pantalla el mensaje más reciente que no se haya escuchado
     * (el de la casilla más alta). Si no hay mensajes sin escuchar, lo indica
     */
    public void escucharMensaje() {
        boolean encontrado = false;
        for (int i = mensajes.length - 1; i >= 0 && !encontrado; i--) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                System.out.println("Mensaje: " + mensajes[i].escuchar());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay mensajes sin escuchar");
        }
    }
    
     /**
     * Muestra en pantalla todos los mensajes no nulos que no han sido
     * escuchados, en orden, y al final indica cuántos se escucharon.
     * Si no había ninguno, indica que no hay mensaje
     */
    public void escucharMensajes() {
        int contador = 0;
        for (int i = 0; i < mensajes.length; i++) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                contador++;
                System.out.println("Mensaje " + contador + ": " + mensajes[i].escuchar());
            }
        }
        if (contador == 0) {
            System.out.println("No hay mensajes");
        } else {
            System.out.println(contador + " mensaje(s) escuchados");
        }
    }
    
     /**
     * Método principal. Muestra un menú para interactuar con la contestadora.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        String opcion;
 
        do {
            System.out.println();
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");
            opcion = sc.nextLine().trim();
 
            if (opcion.equals("1")) {
                System.out.print("Introduce Mensaje ");
                String texto = sc.nextLine();
                contestadora.agregarMensaje(new Mensaje(texto));
            } else if (opcion.equals("2")) {
                contestadora.escucharMensaje();
            } else if (opcion.equals("3")) {
                contestadora.escucharMensajes();
            } else if (!opcion.equals("4")) {
                System.out.println("Opcion no valida");
            }
        } while (!opcion.equals("4"));
 
    }
    
}
