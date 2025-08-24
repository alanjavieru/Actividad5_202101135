/*
Opción 1: Implementar un bloque try-catch que permita al programa recuperarse de un error que normalmente cerraría la aplicación (por ejemplo, ingresar un dato no válido o una división por cero). El estudiante deberá demostrar que la aplicación continúa ejecutándose sin finalizar abruptamente.

Opción 2: Ejecutar el mismo caso de error, pero sin utilizar try-catch, de modo que el programa se cierre al producirse la excepción.
El estudiante deberá entregar el archivo .java con el código completo de la aplicación y capturas de pantalla que evidencien:
Cómo el programa se recupera del error en la opción 1.
Cómo el programa se detiene debido al error en la opción 2.
 */
package actividad5;

public class Actividad5 {

    public static void main(String[] args) {

        // Opción 1  try-catch
        try {
            int resultado = 8 / 0;
        } catch (Exception e) {
            System.out.println("No se puede dividir entre cero");
        }

        // Opción 2 Error 
          int resultado = 8 / 0;
    }

}
