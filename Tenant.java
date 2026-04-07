/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package greenstaymonitoringsystem;
import java.util.Scanner;
import java.util.*;
import java.io.*;
import java.time.LocalDate;


/**
 *
 * @author juliepearledoria
 */


public class Tenant {

    public static void login(Scanner sc) {
        while(true) {
            System.out.println("===== Tenant Login =====");
            System.out.print("Username: ");
            String user = sc.nextLine().trim();

            System.out.print("Password: ");
            String pass = sc.nextLine().trim();

            if(check(user, pass)) {
                menu(sc, user);
                break;
            } else {
                System.out.println("Invalid login.");
            }
        }
    }

    public static void menu(Scanner sc, String user) {
        while(true) {
            System.out.println("\n===== TENANT MENU =====");
            System.out.println("1. Overdue");
            System.out.println("2. Payment History");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int c = sc.nextInt();
            sc.nextLine();

            if(c == 1) overdue(user);
            else if(c == 2) history(user); 
            else if(c == 3) return;
            else System.out.println("Invalid choice.");
    }
}

    static boolean check(String user, String pass) {
    try {
        Scanner sc = new Scanner(new File("tenants.txt"));

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] d = line.split(",");

            if (d.length >= 8) {

                String fileUser = d[6].trim();
                String filePass = d[7].trim();

                if (fileUser.equals(user.trim()) && filePass.equals(pass.trim())) {
                    sc.close();
                    return true;
                }
            }
        }

        sc.close();

    } catch (Exception e) {
        System.out.println("Error reading file.");
    }

    return false;
}

    static void overdue(String user) {
    try {
        Scanner sc = new Scanner(new File("tenants.txt"));

        int today = LocalDate.now().getDayOfMonth();
        String todayDate = LocalDate.now().toString();

        while (sc.hasNextLine()) {
            String[] d = sc.nextLine().split(",");

            //  correct format check
            if (d.length < 10) continue;

            //  match username
            if (d[6].equals(user)) {

                double balance = Double.parseDouble(d[4]);
                int dueDay = Integer.parseInt(d[5]);
                String dateAdded = d[9];

                //  if fully paid
                if (balance == 0) {
                    System.out.println("✅ Paid.");
                }
                //  skip if just added today
                else if (dateAdded.equals(todayDate)) {
                    System.out.println("Not yet due. Balance: " + balance);
                }
                //  overdue
                else if (today > dueDay) {
                    System.out.println("⚠ Overdue: " + balance);
                }
                //  not yet due
                else {
                    System.out.println("Not yet due. Balance: " + balance);
                }
            }
        }

        sc.close();

    } catch (Exception e) {
        System.out.println("Error.");
    }
    }
    
    static void history(String user) {
    try {
        Scanner sc = new Scanner(new File("tenants.txt"));

        boolean found = false;

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] d = line.split(",");

            //  ensure correct format
            if (d.length < 10) continue;

            //  match user
            if (d[6].equals(user)) {

                System.out.println("\n===== PAYMENT HISTORY =====");
                System.out.println("Room: " + d[1]);
                System.out.println("Name: " + d[0]);

                //  SHOW DEPOSIT
                System.out.println("Deposit: " + d[3]);

                // ===== PAYMENT HISTORY =====
                if (!d[8].equals("-")) {

                    String[] historyList = d[8].split("\\|");

                    for (String h : historyList) {

                        if (h.contains("@")) {
                            String[] parts = h.split("@");

                            if (parts.length == 2) {
                                System.out.println("Payment: " + parts[0] +
                                                   " | Date: " + parts[1]);
                            }
                        }
                    }

                } else {
                    System.out.println("No payment history.");
                }

                //  BALANCE
                System.out.println("Balance: " + d[4]);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No record found.");
        }

        sc.close();

    } catch (Exception e) {
        System.out.println("Error reading file.");
    }
}
}


