
package edades;
import java.util.Scanner;


public class Edades {
    public static int edadAlberto (int edadJuan){
        return (edadJuan *2)/3;
    }
    public static int edadAna (int edadJuan) {
        return (edadJuan *4)/3;
    }
    public static int edadMama (int edadJuan, int edadAlberto, int edadAna){
        return edadJuan+edadAlberto+edadAna;
}
    public static void main(String[] args) {
        Scanner entrada_teclado = new Scanner(System.in);

        System.out.println("Ingrese la edad de Juan: ");
        int edadJuan = entrada_teclado.nextInt();
        int edadAlberto =edadAlberto(edadJuan);
        int edadAna =edadAna(edadJuan);
        int edadMama =edadMama(edadJuan, edadAlberto,edadAna);
        
        System.out.println("Edad Juan :"+ edadJuan);
        System.out.println("Edad Alberto :"+ edadAlberto);
        System.out.println("Edad Ana :"+ edadAna);
        System.out.println("Edad Mamá :"+ edadMama);
    }
    
}



