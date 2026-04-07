/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greenstaymonitoringsystem;
import java.util.Scanner;
/**
 *
 * @author juliepearledoria
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n===== GREENSTAY RENTAL MONITORING & TENANT INFO SYSTEM =====");
            System.out.println("1. Admin");
            System.out.println("2. Tenant");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
                Admin.login(sc);
            }
            else if(choice == 2) {
                Tenant.login(sc);
            }
            else if(choice == 3) {
                break;
            }
            else {
                System.out.println("Invalid.");
            }
        }

        sc.close();
    }
}
