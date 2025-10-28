package Level1_Basic;

import java.util.Scanner;

public class FactorialRecursion {
    public  static  long factorial(int number) {
          if (number < 0){
            System.out.println("le facteur  d'un  nomber  negatif peut pas etre calculer");
            return -1;
        } else if (number ==0 || number ==1) {
            return  1;
          } else{
              return  number * factorial(number-1);

          }
    }
    public static  void  main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("entre un numbre : ");
        int number=sc.nextInt();
        long result =factorial(number);
        if(result !=-1) {
            System.out.println("le factorile de " + number + " : " + result);
        }
  sc.close();
    }


}
