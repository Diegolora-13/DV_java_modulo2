import java.util.Scanner;

public class Operaciones {
    static String nombre = "";
    static int cantidad = 0;
    static double precio = 0.0;
    static boolean hayProducto = false;

     public static void registrar(Scanner entrada){
        nombre = Validador.leerTexto(entrada, "NOMBRE DEL PRODUCTO: ");
        cantidad = Validador.leerEntero(entrada, "CANTIDAD DE PRODUCTOS: ");
        precio = Validador.leerDesimal(entrada, "PRECIO DEL PRODUCTO: ");
        hayProducto = true;
     }

     public static void ver(Scanner entrada){
        if(!hayProducto){
            System.out.println("Aun no hay productos registrados: ");
            return;
        }

        System.out.println("NOMBRE: "+nombre);
        System.out.println("CANTIDAD: "+cantidad);
        System.out.println("PRECIO: "+precio);
     }

     public static void actualizarCantidad(Scanner entrada){
        if(!hayProducto){
            System.out.println("Aun no hay productos registrados: ");
            return;
        }

        cantidad = Validador.leerEntero(entrada, "NUEVA CANTIDAD");
        System.out.println("CANTIDAD ACTUALIZADA: ");
      
     }

     public static void valorTotal(){
         if(!hayProducto){
            System.out.println("Aun no hay productos registrados: ");
            return;
        }

        double total = cantidad * precio ;
        System.out.println("El valor del inventario es de: "+total);

     }

     public static void listar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listar'");
     }



   
}
