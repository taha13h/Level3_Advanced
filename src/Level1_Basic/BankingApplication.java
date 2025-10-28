package Level1_Basic;

import java.util.Scanner;

public class BankingApplication {

    public static class BankAccount {

        private  double balance;

        public   void  deposit (double amount){

            if (amount > 0) {

                balance +=amount;
                System.out.println("le depot a ette effectue " + amount + "avec succes");
                checkBalance();
            }else {
                System.out.println("le montan nest pas valide");
            }
        }

        public   void  withdraw(double amunt){
            if (amunt <= 0) {
                System.out.println("le montant  nest pas valide !");
            }else if (amunt>balance){
                System.out.println("sold insuffisant  !");
            }else {
                balance -=amunt;
                System.out.println("le montont retire "  + amunt + "avec succes !");
                checkBalance();
            }
        }

        public   void   checkBalance(){
            System.out.println("Votre solde actule : " + balance +"$");
        }

    }
    public  static  void  main(String[] args){
        Scanner scanner=new Scanner(System.in);

        BankAccount  account=new BankAccount();
        int choice;
        do {
            System.out.println("\n===== Un system bancaire ===== ");
            System.out.println("1. Depot : ");
            System.out.println("2. se retirer : " );
            System.out.println("3. afficher le  solde  : ");
            System.out.println("4.  sortie  : ");
            System.out.println(" choisir : ");

         while (!scanner.hasNextInt()){
             System.out.println("Veuillez  choisir  enter  un number  correct : ");
             System.out.println("Choisir : ");
             scanner.next();

         }
         choice=scanner.nextInt();

         switch (choice){
             case 1:
                 System.out.println("enter un number solde  Depot :");

                 account.deposit(scanner.nextDouble());
                 break;

             case 2:
                 System.out.println("enter  un solde pour  un  montant  a retirer  : ");
                 account.withdraw(scanner.nextDouble());
                 break;
             case 3:
                 account.checkBalance();
                 break;
             case 4:
                 System.out.println("option invalide !  : ");
         }

        }while (choice!=4);
        scanner.close();
    }
}
