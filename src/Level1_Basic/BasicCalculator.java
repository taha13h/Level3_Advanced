package Level1_Basic;

import java.util.Scanner;

public class BasicCalculator {

    public static  double add(double a, double b){
        return  a+b;

    }
    public  static  double sub(double a, double b){
        return  a-b;

    }
    public static   double mul(double a,double b){
        return  a*b;
    }
    public   static  double div(double a,double b){
        if (b==0){
            System.out.println("Errure :Impossible de  division by zero");
            return 0;

        }
        return a/b;


    }
    public  static  void main (String[] args){
        Scanner scanner=new Scanner(System.in);

            System.out.println("Entre un number1:");
            double number1=scanner.nextDouble();

            System.out.println("Entre un number2:");

            double number2=scanner.nextDouble();

            System.out.println("Enter un (+,-,*,/):");
            char operation=scanner.next().charAt(0);
            double c=0;
             switch (operation){
                 case '+':
                     c=add(number1,number2);
                     break;
                 case '-':
                     c=sub(number1,number2);
                     break;
                 case '*':
                     c=mul(number1,number2);
                     break;
                 default:
                     System.out.println("Invalid operation");
                     return;
             }
        System.out.println(" resultat: " + c);
    }


}
