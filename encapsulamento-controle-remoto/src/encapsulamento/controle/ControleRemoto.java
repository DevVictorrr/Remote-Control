package encapsulamento.controle;
import java.util.Scanner;


public class ControleRemoto {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Functions c = new Functions();
        c.setOn(true);
        System.out.println("Qual o volume desejado?");
        int volume = sc.nextInt();
        c.setVolume(volume);
        c.openMenu();


    }


}
