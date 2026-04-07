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

public class Admin {

    // ================= LOGIN =================
    public static void login(Scanner sc) {
        while(true) {
            System.out.println("===== Admin Login =====");
            System.out.print("Username: ");
            String u = sc.nextLine();

            System.out.print("Password: ");
            String p = sc.nextLine();

            if(u.equals("admin") && p.equals("1234")) {
                menu(sc);
                break;
            } else {
                System.out.println("Wrong login.");
            }
        }
    }

    // ================= MENU =================
    public static void menu(Scanner sc) {
        while(true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Tenant");
            System.out.println("2. Record Payment");
            System.out.println("3. View Tenants");
            System.out.println("4. Check Overdue");
            System.out.println("5. Logout");
            System.out.print("Choose: ");

            int c = sc.nextInt();
            sc.nextLine(); 

            if(c == 1) add(sc);
            else if(c == 2) pay(sc);
            else if(c == 3) Utils.view();
            else if(c == 4) Utils.overdue();
            else if(c == 5) return;
            else System.out.println("Invalid choice.");
        }
    }

    // ================= ADD TENANT =================
    public static void add(Scanner sc) {

        while (true) {

            // ===== NAME =====
            System.out.print("Name: ");
            String name = sc.nextLine();

            if (!name.matches("[a-zA-Z ]+")) {
                System.out.println("❌ Invalid name. Restarting...\n");
                continue;
            }

            // ===== ROOM =====
            System.out.print("Room: ");
            String room = sc.nextLine();

            if (!room.matches("[0-9]+")) {
                System.out.println("❌ Invalid room. Restarting...\n");
                continue;
            }

            // ===== RENT =====
            System.out.print("Rent: ");
            if (!sc.hasNextDouble()) {
                System.out.println("❌ Invalid rent. Restarting...\n");
                sc.nextLine();
                continue;
            }
            double rent = sc.nextDouble();
            sc.nextLine(); 

            // ===== DEPOSIT =====
            System.out.print("Deposit: ");
            if (!sc.hasNextDouble()) {
                System.out.println("❌ Invalid deposit. Restarting...\n");
                sc.nextLine();
                continue;
            }
            double deposit = sc.nextDouble();
            sc.nextLine(); 


            // ===== DUE DAY =====
            System.out.print("Due Day (1-31): ");
            if (!sc.hasNextInt()) {
                System.out.println("❌ Invalid due day. Restarting...\n");
                sc.nextLine();
                continue;
            }
            int dueDay = sc.nextInt();
            sc.nextLine();

            if (dueDay < 1 || dueDay > 31) {
                System.out.println("❌ Due day must be 1–31. Restarting...\n");
                continue;
            }

            // ===== USERNAME =====
            System.out.print("Username: ");
            String user = sc.nextLine();

            if (user.isEmpty()) {
                System.out.println("❌ Username cannot be empty. Restarting...\n");
                continue;
            }

            // ===== PASSWORD =====
            System.out.print("Password: ");
            String pass = sc.nextLine();

            if (pass.length() < 4) {
                System.out.println("❌ Password too short. Restarting...\n");
                continue;
            }

            //  SAVE
            Utils.addTenant(name, room, rent, deposit, dueDay, user, pass);

            System.out.println("✅ Tenant added successfully!\n");
            break;
        }
    }

    // ================= PAYMENT =================
    public static void pay(Scanner sc) {

    //  SHOW TENANTS FIRST
    Utils.showTenantsForPayment();

    System.out.println("\nRecording payment for...");

    String name;

    // ===== NAME VALIDATION =====
    while (true) {
        System.out.print("Name: ");
        name = sc.nextLine();

        if (!name.matches("[a-zA-Z ]+")) {
            System.out.println("❌ Invalid name.");
        } else {
            break;
        }
    }

    double payment;

    // ===== PAYMENT VALIDATION =====
    while (true) {
        System.out.print("Payment: ");

        if (sc.hasNextDouble()) {
            payment = sc.nextDouble();
            sc.nextLine();
            break;
        } else {
            System.out.println("❌ Invalid amount.");
            sc.nextLine();
        }
    }

    //  CONFIRMATION STEP
    while (true) {
        System.out.print("Confirm payment? (Y/N): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("Y")) {
            Utils.pay(name, payment);
            break;
        }
        else if (confirm.equalsIgnoreCase("N")) {
            System.out.println("❌ Payment cancelled.");
            break;
        }
        else {
            System.out.println("❌ Please enter Y or N.");
        }
    }
    }
}
