/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s4_e1_benjamin_fernandeznino;

import java.util.Scanner;

/**
 *
 * @author benja
 */
public class S4_E1_Benjamin_FernandezNino {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Entrada
        Scanner tc = new Scanner(System.in);
        
        final int FILAS = 5;            //final: son variables constantes, osea no se podrán cambiar al iniciarse
        final int COLUMNAS = 6;
        final int PRECIO_BASE = 15000;
        
        boolean [][] asientos = new boolean [FILAS][COLUMNAS];   //False = libre,   True = ocupado
        
        boolean continuarPrograma = true;
        
        while (continuarPrograma) {
             System.out.println("Bienvenido a la compra de entradas del teatro Moro :D");
             System.out.println("******** MENU PRINCIPAL ********");
             System.out.println("1. Comprar entrada");
             System.out.println("2. Salir");
             System.out.println("Seleccione una opcion: ");
             
             int opcion = leerEntero(tc);
             
             switch (opcion){
                 case 1:
                     boolean compraExitosa = false;
                     do{
                         // Mostrar plano del teatro
                         System.out.println("****** PLANO DEL TEATRO ******");
                         for (int i = 0; i < FILAS; i++) {
                             for (int j = 0; j < COLUMNAS; j++) {
                                 if (asientos [i][j])
                                     System.out.print("[X]");  //X seria el True = ocupado
                                 else
                                     System.out.print("[O]");  //O seria el False = libre   
                                                                 // les quite el ln al sout para que imprima en la misma linea y salgan uno al lado del otro
                             }
                             System.out.println("<- Fila" + (i + 1)); // se usa i + 1 porque en java los indices empiezan en 0, asi el usuario vera las filas como 1,2, etc
                     }
                     System.out.print("\nIngrese fila (1-5): ");
                     int fila = leerEntero(tc);
                     
                     System.out.print("Ingrese columna (1-6): ");
                     int columna = leerEntero(tc);
                     
                     // Validar ubicación del asiento
                     if (fila < 1 || fila > FILAS || columna < 1 || columna > COLUMNAS){
                         System.out.println("Ubicacion invalida. Intente de nuevo.");
                         continue; 
                     }
                     // Validar si el asiento está ocupado
                     if (asientos[fila - 1][columna - 1]) {
                         System.out.println("Ese asiento ya esta ocupado, seleccione otro.");
                         continue;
                     }
                     // Solicitar edad con validación, para que no coloquen negativos
                     int edad = -1;
                     while (edad <= 0){
                         System.out.println("Ingrese su edad: ");
                         edad = leerEntero(tc);
                         if (edad <= 0){
                             System.out.println("Edad invalida. Intente nuevamente");
                         }  
                     }
                     // Descuento según condición
                     double descuento = 0;
                     int precioFinal = PRECIO_BASE;
                     boolean descuentoAplicado = false;
                     
                     while (!descuentoAplicado) { // mientras no se haya aplicado el descuento, por eso el !, se asegura que se aplique una sola vez el dscto si corresponde
                         if (edad < 19) { // Estudiante de colegio
                             descuento = PRECIO_BASE * 0.10;
                         } else if (edad >= 60) { // Tercera edad
                             descuento = PRECIO_BASE * 0.15;
                         } else {
                             descuento = 0;
                         }
                         descuentoAplicado = true;  // se aplica o no descuento, pasara a true
                     }
                     
                     precioFinal = (int) (PRECIO_BASE - descuento);
                     
                     // Marcar asiento como ocupado
                     asientos[fila - 1][columna - 1] = true;
                     
                     // Mostrar resumen de la compra
                     System.out.println("\n**** RESUMEN DE COMPRA ****");
                     System.out.println("Asiento: Fila " + fila + " Columna " + columna);
                     System.out.println("Precio base: $" + PRECIO_BASE);
                     System.out.println("Descuento aplicado: $" + (int)descuento);
                     System.out.println("Precio final: $" + precioFinal);
                     System.out.println("******************************");
                     
                     compraExitosa = true;
                     
                     // Preguntar si desea otra compra
                     System.out.println("Desea realizar otra compra?");
                     System.out.println("1. Si");
                     System.out.println("2. No");
                     int seguir = leerEntero(tc);
                     if(seguir != 1) {
                         continuarPrograma = false;
                         System.out.println("Gracias por su compra!. Disfrute de la funcion :)");
                     }
                   } while (!compraExitosa);
                   break;
                 case 2:
                     continuarPrograma = false;
                     System.out.println("Saliendo del sistema.");
                     break;
                     
                 default: 
                     System.out.println("Opcion invalida. Intente de nuevo.");
                }
        }
        tc.close();
    }
    // Depurar, para que no coloquen comas, ni puntos, etc.
    private static int leerEntero(Scanner tc){
        while (!tc.hasNextInt()) {
            System.out.println("Entrada invalida. Ingrese un numero entero: ");
            tc.next();
        }
        return tc.nextInt();
    }   
}