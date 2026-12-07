/**
 * Clase que representa un mensaje de la contestadora, con su contenido
 * y la indicación de si ya fue escuchado o no.
 * @author Lesly Elizabeth Pérez Facio
 * @version 1.0
 */
 
 
 public class Mensaje {
 
  /**
  *Atributo contenido que es una cadena donde se guardara el
  *contenido del mensaje
  */
  private String contenido;
  
  /**
  *Atributo escuchado que es un boleano que nos indicara si el
  *mensaje ya fue escuchado o no
  */
  private boolean escuchado;
  
  /**
  *Metodo constructor que recibe el contenido de un mensaje y que deja
  *el atributo escuchado en false
  * @param contenido - texto del mensaje
  */

  public Mensaje(String contenido){
    this.contenido = contenido;
    this.escuchado = false; 
  }
  
  /**
  * Regresa el contenido del mensaje.
  * @return string contenido del mensaje
  */
    public String getContenido() {
        return contenido;
    }
    
    /**
     * Regresa el valor del atributo escuchado
     * @return boolean, true si el mensaje ya fue escuchado, false en otro caso
     */
    public boolean getEscuchado() {
        return escuchado;
    }
    
    /**
     * Modifica el contenido del mensaje
     * @param contenido el nuevo contenido
     */
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
    
    /**
     * Modifica el valor del atributo escuchado
     * @param escuchado el nuevo valor
     */
    public void setEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }
    /**
     * Escucha el mensaje, lo marca como escuchado y regresa su contenido
     * @return el contenido del mensaje
     */
    public String escuchar() {
        escuchado = true;
        return contenido;
    }

      /**
     * Verifica si el mensaje ya fue escuchado
     * @return boolean, true si ya fue escuchado, false en otro caso
     */
    public boolean fueEscuchado() {
        return escuchado;
    }



}
