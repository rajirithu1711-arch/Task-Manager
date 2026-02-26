package TaskManager;


import java.util.Scanner;

public class Main {
    public static void main (String[] args){


        User[] existingUser=new User[10];

        Scanner sc=new Scanner(System.in);
        System.out.println("TaskManager ");
        System.out.println("Welcome to TaskManager ");
        System.out.println("Enter the username ");
        String userName =sc.nextLine();
        User currentuser; //oru oru time current user podraku bathila common ah podrom

        boolean isuserfound=false;
        int pos=0;

        for(int i=0;i<existingUser.length;i++){
            if(existingUser[i]!=null && existingUser[i].equals(userName))
            {
                System.out.println("Welcome Back"+(userName));
                pos=i;
                isuserfound=true;
            }
        }
        for(int i=0;i<existingUser.length;i++)
        {
            if(existingUser==null){
                currentuser=new User(userName);
                existingUser[i]=currentuser;

            }

        }
        if(!isuserfound)
        {
            currentuser=existingUser[pos];
            System.out.println("new user created: "+ userName);
        }

        System.out.println("Menu:");
        System.out.println("1.Add Task");
        System.out.println("2.List the tasks");
        System.out.println("3.Update");
        System.out.println("4.Delete");
        System.out.println("5.Exit");
        System.out.println("Enter your choice");
        String choice= sc.nextLine();

        if(choice=="1"){
            System.out.println("Enter the Task ");
            String task=sc.nextLine();//console la koodukura task ah vangi store panraku(task variable la store pannum)
            Task t =new Task(task);



            System.out.println("Task Created");

        }

        if(choice=="5"){
            System.out.println("Exit");
        }



    }
}
