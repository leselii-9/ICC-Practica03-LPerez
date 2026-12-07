# ICC-Practica03-LPerez

## Descripción

Simulación sencilla de una contestadora telefónica con capacidad para 10 mensajes (o la capacidad que se indique). Permite guardar mensajes, "escucharlos" (mostrarlos en pantalla) y marcarlos como escuchados. La práctica ejercita el trabajo con arreglos de objetos.

## Estructura del proyecto

Los archivos se encuentran en la siguiente estructura de carpetas:

/LPerez/practica03/src/icc/
    Mensaje.java
    Contestadora.java

## Clase Mensaje

La clase `Mensaje` representa un mensaje individual de la contestadora. Tiene dos atributos privados: `contenido`, una cadena con el texto del mensaje, y `escuchado`, un booleano que indica si el mensaje ya fue escuchado.

Su constructor recibe el contenido del mensaje y deja el atributo `escuchado` en `false`. La clase incluye métodos inspectores (`getContenido` y `getEscuchado`) y modificadores (`setContenido` y `setEscuchado`) para ambos atributos. Además, el método `escuchar()` marca el mensaje como escuchado y devuelve su contenido, mientras que `fueEscuchado()` indica si el mensaje ya fue escuchado.

## Clase Contestadora

La clase `Contestadora` guarda los mensajes en un arreglo de objetos `Mensaje`. Cuenta con dos constructores: el constructor por omisión crea una contestadora con capacidad para 10 mensajes, y el otro crea una con la capacidad indicada como parámetro (si el valor no es positivo, se usan 10 casillas).

El método `agregarMensaje` guarda el mensaje recibido en la primera casilla que esté vacía (`null`) o que contenga un mensaje que ya fue escuchado. Si no hay ninguna casilla disponible, imprime `La Contestadora está llena!`.

El método `escucharMensaje` muestra en pantalla el mensaje más reciente que no se ha escuchado, y avisa si no hay ninguno. El método `escucharMensajes` muestra en orden todos los mensajes no escuchados y, al terminar, indica cuántos se escucharon; si no había ninguno, imprime `No hay mensajes`.

El método `main` muestra un menú que se repite hasta que el usuario elige la opción de salir. Sus opciones son agregar un mensaje, revisar el mensaje reciente, revisar todos los mensajes y salir.

## Compilación y ejecución

Desde la carpeta donde están los archivos, primero se compila `Mensaje` y después `Contestadora`, y se ejecuta la clase que contiene el método `main`:

javac Mensaje.java
javac Contestadora.java
java Contestadora
