package Task5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("Zeynal", 2000);
        Scanner sc = new Scanner(System.in);
        boolean  run =true;
        while (run) {
            System.out.println("\n--- BANK MENYU ---");
            System.out.println("1 - Depozit");
            System.out.println("2 - Pul çıxarma");
            System.out.println("3 - Hesab balansı");
            System.out.println("4 - Çıxış");
            System.out.print("Seçim edin: ");
            int choice=sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Depozit");
                    bankAccount.deposit(sc.nextDouble());
                    System.out.println();
                    break;
                    case 2:
                        System.out.println("Withdraw");
                        bankAccount.withdraw(sc.nextDouble());
                        break;
                        case 3:
                            System.out.println("Hesab");
                            System.out.println(bankAccount.balance);
                            break;
                            case 4:
                                System.out.println("Exit");
                                run =false;
                                System.out.println("cixis edildi");
                                break;
                                default:
                                    System.out.println("yalnis secim");

            }
        }


    }
}