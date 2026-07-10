import java.util.Scanner;

public class Validador {

    public static int leerEntero(Scanner entrada, String mensaje){

        while (true) {
            System.out.print(mensaje);
            if(entrada.hasNextInt()){
                int valor = entrada.nextInt();
                entrada.nextLine();
                return valor;
            }else{
                System.out.println("DIGITE SU APCION CORRECTAMENTE: ");
                entrada.nextLine();


            }
            
        }

    }


     public static double leerDesimal (Scanner entrada, String mensaje){

        while (true) {
            System.out.println(mensaje);
            if(entrada.hasNextDouble()){
                double valor = entrada.nextDouble();
                entrada.nextLine();
                return valor;
            }else{
                System.out.println("DIGITE UNA RESPUESTA VALIDAD: ");
                entrada.nextLine();
            }

        }
        
     }

     public static String leerTexto(Scanner entrada, String mensaje){
        System.out.println(mensaje);
        return entrada.nextLine();
     }

    
        

}
    
    
     
    
    
