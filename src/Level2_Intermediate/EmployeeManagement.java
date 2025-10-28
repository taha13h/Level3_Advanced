package Level2_Intermediate;



import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagement {

    public  static  void  main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Employee>employes=new ArrayList<>();
        while (true){
            System.out.println("==== Systeme de gestion des employes ====");
            System.out.println(" 1. Ajouter un employe :" );
            System.out.println("2.  Voir tous les employes : ");
            System.out.println("3 . odifier un employee");
            System.out.println("4. Supprimer un employe");
            System.out.println("5. Sortie");
            System.out.println("Choisissez le processus : ");
            int choice= sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("enter  un number employee : ");
                    int id =sc.nextInt();
                    sc.nextLine();

                    System.out.println("enter un nome employee: ");
                    String name=sc.nextLine();

                    System.out.println("enter un salaire");

                    double salary=sc.nextDouble();
                    employes.add(new Employee(id,name,salary));

                    System.out.println("lemploye a ete ajouter avec succes");
                    break;

                case 2:
                    System.out.println("\n list des employes :");
                     for ( Employee e: employes)e.display();
                     break;

                case 3:

                    System.out.println("enter un  number employee modifer");

                    int updateId= sc.nextInt();
                    boolean found=false;
                    for (Employee e: employes){
                        if (e.getId()==updateId){
                            System.out.println("enter nome nouveau employe : ");

                            sc.nextLine();
                            String newname=sc.nextLine();
                            System.out.println("enter un salaire nouveau : "  );
                             double newSalary= sc.nextDouble();
                            e.setName(newname);
                            e.setSalary(newSalary);

                            System.out.println("Mis a jour  avce  succes : ");
                            found =true;
                            break;
                        }
                    }
                    if (!found)System.out.println("lemploye nest pas present  :");
                    break;

                case 4:
                    System.out.println("enter un  number de employees supprimer : ");
                    int deletedId=sc.nextInt();
                    boolean removed=employes.removeIf(e->e.getId() ==deletedId);

              if (removed)
                  System.out.println("Employe supprime avec succes!");
              else
                  System.out.println("Employe non trouve!");

              break;
                case 5:
                    System.out.println("Sortie du programme. Merci");
                    return;

                default:
                    System.out.println("option invalide");




            }
        }
    }
    static class  Employee{
        private  int id;
        private String name;
        private double salary;
        public  Employee(int id,String  name,double salary){
            this.id=id;
            this.name=name;
            this.salary=salary;
        }
        public int getId(){
            return  id;

        }
        public void setName(String name){
            this.name=name;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }
        public void display(){
            System.out.println("Id : "  +  id + " | nome :  "  + name   + " | salary :  " + salary);
        }

    }

}
