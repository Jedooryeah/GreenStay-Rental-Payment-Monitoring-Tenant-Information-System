package greenstaymonitoringsystem;

import java.io.*;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utils {

    static String FILE = "tenants.txt";

    // ================= ADD TENANT =================
    public static void addTenant(String name, String room, double rent, double deposit, int dueDay, String user, String pass) {
        try {
            double balance = rent - deposit;
            if (balance < 0) balance = 0;

            // ?ADD HISTORY FIELD 
            FileWriter fw = new FileWriter(FILE, true);
            String today = LocalDate.now().toString();
            fw.write(name + "," + room + "," + rent + "," + deposit + "," + balance + "," + dueDay + "," + user + "," + pass + ",-," + today + "\n");
            fw.close();

        } catch (Exception e) {
            System.out.println("❌ Error adding tenant.");
        }
    }

    // ================= VIEW TENANTS =================
    public static void view() {
        try {
            File file = new File(FILE);

            if (!file.exists()) {
                System.out.println("No tenants yet.");
                return;
            }

            Scanner sc = new Scanner(file);

            System.out.println("\n=========================");
            System.out.println("      TENANT LIST");
            System.out.println("=========================");

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] d = line.split(",");

                if (d.length < 7) continue;

                //  FIX OLD FILE (auto add history)
                if (d.length < 8) {
                    d = Arrays.copyOf(d, 8);
                    d[7] = "-";
                }

                System.out.println("\nRoom: " + d[1]);
                System.out.println("Name: " + d[0]);
                System.out.println("Rent: " + d[2]);
                System.out.println("Deposit: " + d[3]);

                // ===== PAYMENTS =====

                if (!d[7].equals("-")) {
                    String[] history = d[7].split("\\|");

                    for (String h : history) {
                        if (h.contains("@")) {
                            String[] parts = h.split("@");

                            if (parts.length == 2) {
                                System.out.println("Payment: " + parts[0] +
                                        " | Date: " + parts[1]);
                            }
                        }
                    }
                } else {
                    System.out.println("No payments yet.");
                }

                System.out.println("Balance: " + d[4]);
                System.out.println("Due Day: " + d[5]);
                System.out.println("----------------------");
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("❌ Error reading tenants.");
        }
    }

    // ================= SHOW TENANTS FOR PAYMENT =================
    public static void showTenantsForPayment() {
        try {
            File file = new File(FILE);

            if (!file.exists()) {
                System.out.println("No tenants found.");
                return;
            }

            Scanner sc = new Scanner(file);

            System.out.println("\n===== TENANTS =====");

            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");

                if (d.length < 4) continue;

                System.out.println("Room: " + d[1] +
                                   " | Name: " + d[0] +
                                   " | Balance: " + d[3]);
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("❌ Error reading tenants.");
        }
    }

    // ================= RECORD PAYMENT =================
    public static void pay(String name, double payment) {
    try {
        File file = new File(FILE);

        if (!file.exists()) {
            System.out.println("No data found.");
            return;
        }

        ArrayList<String> list = new ArrayList<>();
        Scanner sc = new Scanner(file);

        boolean found = false;

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] d = line.split(",");

            //  ensure correct format (10 fields)
            if (d.length < 10) {
                d = Arrays.copyOf(d, 10);
                if (d[8] == null) d[8] = "-"; // history
                if (d[9] == null) d[9] = LocalDate.now().toString(); // dateAdded
            }

            if (d[0].equalsIgnoreCase(name)) {

                //  balance is index 4
                double balance = Double.parseDouble(d[4]);
                balance -= payment;
                if (balance < 0) balance = 0;

                d[4] = String.valueOf(balance);

                //  current date & time
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter format =
                        DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a");

                String record = payment + "@" + now.format(format);

                //  FIXED: history is index 8 (NOT 7)
                if (d[8].equals("-")) {
                    d[8] = record;
                } else {
                    d[8] += "|" + record;
                }

                line = String.join(",", d);
                found = true;
            }

            list.add(line);
        }

        sc.close();

        //  rewrite file
        FileWriter fw = new FileWriter(FILE);
        for (String l : list) {
            fw.write(l + "\n");
        }
        fw.close();

        if (found) {
            System.out.println("✅ Payment recorded.");
        } else {
            System.out.println("❌ Tenant not found.");
        }

    } catch (Exception e) {
        System.out.println("❌ Error processing payment.");
    }
}

    // ================= CHECK OVERDUE =================
public static void overdue() {
    try {
        File file = new File(FILE);

        if (!file.exists()) {
            System.out.println("No tenant overdue.");
            return;
        }

        Scanner sc = new Scanner(file);

        int today = LocalDate.now().getDayOfMonth();
        String todayDate = LocalDate.now().toString();

        System.out.println("\n===== OVERDUE =====");

        boolean found = false;

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] d = line.split(",");

            //  check correct format (with dateAdded)
            if (d.length < 10) continue;

            double balance = Double.parseDouble(d[4]); // balance
            int dueDay = Integer.parseInt(d[5]);       // due day
            String dateAdded = d[9];                   // date added

            //  skip if tenant was just added today
            if (dateAdded.equals(todayDate)) {
                continue;
            }

            //  overdue condition
            if (balance > 0 && today > dueDay) {
                System.out.println("Room: " + d[1] +
                                   " | Name: " + d[0] +
                                   " | Deposit: " + balance);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No tenant overdue.");
        }

        sc.close();

    } catch (Exception e) {
        System.out.println("No tenant overdue.");
    }
}
}