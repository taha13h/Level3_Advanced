package Level1_Basic;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public  static  void  main(String[] args){
        Scanner scanner= new Scanner(System.in);

        Random rand=new Random();

        int numbergame=rand.nextInt(100)+1;
        boolean numberguess=false;
        int gameps=5;

        System.out.println("enter jeu  devinettes  !");

        System.out.println("Tu as "+gameps+" tentatives pour deviner un nomber entre un number 1 est 100.\n");

        while (gameps> 0 && !numberguess){

            System.out.println("enter number : ");

            int number=scanner.nextInt();

            if (number==numbergame){
                System.out.println(" Felicitation Tu  as devine  le   bon nomber");
                numberguess=true;
            } else if (number>numbergame) {
                System.out.println(" le  nomber a deviner  est plus grand  que "+number);
            }else{
                System.out.println("le  nomber a divoiner est plus petit que "+ number);
            }
            gameps--;
            if (!numberguess && gameps>0){
                System.out.println("te resset"+gameps+"tentatives.\n");
            }
        }

if (!numberguess){
    System.out.println("les tentatives sont terminees ? !");
    System.out.println("le number  correct  etait : "+numbergame);
}
scanner.close();    }
}
