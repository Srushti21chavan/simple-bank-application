import javax.xml.namespace.QName;
import java.util.Scanner;
import java.util.ArrayList;
public class bankingApp {
    static String name;
    static long contact;
    static int pin;
    static long accountNo=123_456_789;
    static double balance;
    final  String IFSCCODE="LFB000001";
    public static void main(String[] args) {

        welcomeloop:
        for(;;){
            System.out.println("---- WEL-COME PAGE----");
            System.out.println("1. Login");
            System.out.println("2. Create Account");
            Scanner sc=new Scanner(System.in);
            ArrayList<String> transactions =new ArrayList<>();
            System.out.println("Enter your option");
            int opt=sc.nextInt();
            switch (opt){
                case 1:
                {//login module
                    System.out.println("---- LOGIN PAGE ----");
                    System.out.println("Enter contact number");
                    long userContact= sc.nextLong();
                    System.out.println("Enter pin");
                    int UserPin= sc.nextInt();
                    if(userContact==contact && UserPin==pin)
                    {
                        for (;;){
                        System.out.println("login Successful !!");
                        System.out.println("Welcome to home page");
                        System.out.println("1. Deposite");
                        System.out.println("2. Withdrow");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Transaction");
                        System.out.println("enter your option");
                        int opt1=sc.nextInt();
                        switch (opt1) {
                            case 1: {//deposite amount cred
                                System.out.println("Enter pin");
                                int pin2 = sc.nextInt();
                                if (pin2 == pin) {
                                    System.out.println("Enter amount you want to deposite");
                                    double amount = sc.nextDouble();
                                    balance += amount;
                                    System.out.println("amount deposite succesfully !");
                                    transactions.add("deposited:"+amount);
                                    break;
                                } else {
                                    System.out.println("Invalid pin");
                                    break;
                                }
                            }
                            case 2: {//withdraw amount cred
                                System.out.println("Enter pin");
                                int pin2 = sc.nextInt();
                                if (pin2 == pin) {
                                    System.out.println("Enter amount you want to withdraw");
                                    double amount2 = sc.nextDouble();
                                    if (amount2 <= balance) {
                                        balance -= amount2;
                                        System.out.println("withdraw amount successfull");
                                        transactions.add("Withdraw:"+amount2);
                                    }
                                    else {
                                        System.out.println("insufficient balance");
                                    }
                                }

                                break;
                            }
                            case 3: {//check bank balance cred
                                System.out.println("enter pin");
                                int pin3 = sc.nextInt();
                                if (pin3 == pin) {
                                    System.out.println(name + "your account balance is" + balance);

                                }
                                else System.out.println("Invalid pin");

                                break;
                            }
                            case 4:
                            {
                                //transaction module
                                System.out.println("---transaction module---");
                                for(String ele:transactions){
                                    System.out.println(ele);

                                    continue welcomeloop;



                                }
                                break ;
                            }
                            default:
                                System.out.println("enter valid pin");
                        }
                        }

                    }
                    else {
                        System.out.println("Create account first");

                    }


                    break;
                }
                case 2:
                { //account creaton
                    System.out.println("Enter your name");
                    name=sc.next();
                    System.out.println("enter your contact no");
                    contact=sc.nextLong();
                    System.out.println("enter pin");
                    pin=sc.nextInt();
                    System.out.println("enter balance(creation)");
                    balance= sc.nextDouble();
                    System.out.println("Account Creation Successful");


                    break;
                }
            }


        }
    }
}
