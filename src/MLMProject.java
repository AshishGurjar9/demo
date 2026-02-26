

import java.sql.*;
import java.util.Scanner;

public class MLMProject {

    static Scanner sc = new Scanner(System.in);

    static Connection getCon() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/mlm_project",
            "root",
            "Ashish@123"
        );
    }

    public static void main(String[] args) {
        int ch;
        do {
            System.out.println("\n=== MLM SYSTEM ===");
            System.out.println("1. Admin Login");
            System.out.println("2. User Login");
            System.out.println("3. User Register");
            System.out.println("4. Exit");
            ch = sc.nextInt();

            if (ch == 1) adminLogin();
            else if (ch == 2) userLogin();
            else if (ch == 3) userRegister();

        } while (ch != 4);
    }

    // ================= ADMIN =================

    static void adminLogin() {
        try {
            Connection con = getCon();
            System.out.print("Email: ");
            String e = sc.next();
            System.out.print("Password: ");
            String p = sc.next();

            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM admin WHERE email=? AND password=?");
            ps.setString(1, e);
            ps.setString(2, p);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) adminDashboard();
            else System.out.println(" Wrong Admin Login");

            con.close();
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    static void adminDashboard() {
        int ch;
        do {
            System.out.println("\n--- ADMIN DASHBOARD ---");
            System.out.println("1. Set Commission %");
            System.out.println("2. View MLM Tree");
            System.out.println("3. View All Transactions");
            System.out.println("4. Approve Withdraw");
            System.out.println("5. Logout");
            ch = sc.nextInt();

            if (ch == 1) setCommission();
            else if (ch == 2) showTree();
            else if (ch == 3) allTransactions();
            else if (ch == 4) approveWithdraw();

        } while (ch != 5);
    }

    static void setCommission() {
        try {
            Connection con = getCon();
            System.out.print("Level (1-4): ");
            int l = sc.nextInt();
            System.out.print("Percentage: ");
            double p = sc.nextDouble();

            PreparedStatement ps =
                con.prepareStatement("UPDATE commission_plan SET percentage=? WHERE level_no=?");
            ps.setDouble(1, p);
            ps.setInt(2, l);
            ps.executeUpdate();

            System.out.println("Commission Updated");
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void showTree() {
        try {
            Connection con = getCon();
            ResultSet rs = con.createStatement()
                .executeQuery("SELECT user_id,name,referral_id FROM users");

            System.out.println("USER | NAME | REFERRAL");
            while (rs.next()) {
                System.out.println(
                    rs.getInt(1)+" | "+rs.getString(2)+" | "+rs.getInt(3)
                );
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void allTransactions() {
        try {
            Connection con = getCon();
            ResultSet rs = con.createStatement().executeQuery(
                "SELECT u.name,w.amount,w.type,w.created_at " +
                "FROM wallet_txn w JOIN users u ON w.user_id=u.user_id"
            );

            System.out.println("NAME | AMOUNT | TYPE | DATE");
            while (rs.next()) {
                System.out.println(
                    rs.getString(1)+" | "+
                    rs.getDouble(2)+" | "+
                    rs.getString(3)+" | "+
                    rs.getTimestamp(4)
                );
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void approveWithdraw() {
        try {
            Connection con = getCon();
            System.out.print("Request ID: ");
            int id = sc.nextInt();

            PreparedStatement ps =
                con.prepareStatement("UPDATE withdraw_request SET status='APPROVED' WHERE request_id=?");
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println(" Withdraw Approved");
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    // ================= USER =================

    static void userRegister() {
        try {
            Connection con = getCon();

            System.out.print("Name: ");
            String n = sc.next();
            System.out.print("Email: ");
            String e = sc.next();
            System.out.print("Password: ");
            String p = sc.next();
            System.out.print("Referral ID (0 if none): ");
            int r = sc.nextInt();

            if (r != 0) {
                PreparedStatement chk =
                    con.prepareStatement("SELECT user_id FROM users WHERE user_id=?");
                chk.setInt(1, r);
                ResultSet rs = chk.executeQuery();
                if (!rs.next()) {
                    System.out.println(" Invalid Referral ID");
                    con.close();
                    return;
                }
            }

            PreparedStatement ps =
                con.prepareStatement("INSERT INTO users(name,email,password,referral_id) VALUES(?,?,?,?)");
            ps.setString(1, n);
            ps.setString(2, e);
            ps.setString(3, p);
            ps.setObject(4, r == 0 ? null : r);
            ps.executeUpdate();

            System.out.println(" User Registered Successfully");
            con.close();
        } catch (Exception ex) {
            System.out.println(" Email Already Exists");
        }
    }

    static void userLogin() {
        try {
            Connection con = getCon();
            System.out.print("Email: ");
            String e = sc.next();
            System.out.print("Password: ");
            String p = sc.next();

            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM users WHERE email=? AND password=?");
            ps.setString(1, e);
            ps.setString(2, p);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) userDashboard(rs.getInt("user_id"));
            else System.out.println(" Wrong Login");

            con.close();
        } catch (Exception ex) { ex.printStackTrace(); }
    }

    static void userDashboard(int uid) {
        int ch;
        do {
            System.out.println("\n--- USER DASHBOARD ---");
            System.out.println("1. Wallet Balance");
            System.out.println("2. Withdraw Request");
            System.out.println("3. My Downline");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");
            ch = sc.nextInt();

            if (ch == 1) wallet(uid);
            else if (ch == 2) withdraw(uid);
            else if (ch == 3) downline(uid);
            else if (ch == 4) transactionHistory(uid);

        } while (ch != 5);
    }

    static void wallet(int uid) {
        try {
            Connection con = getCon();
            PreparedStatement ps =
                con.prepareStatement("SELECT wallet FROM users WHERE user_id=?");
            ps.setInt(1, uid);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                System.out.println(" Wallet Balance: ₹"+rs.getDouble(1));
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void withdraw(int uid) {
        try {
            System.out.print("Withdraw Amount: ");
            double a = sc.nextDouble();

            if (a <= 0) {
                System.out.println(" Amount must be greater than 0");
                return;
            }

            Connection con = getCon();
            PreparedStatement ps =
                con.prepareStatement("INSERT INTO withdraw_request(user_id,amount,status) VALUES(?,?,'PENDING')");
            ps.setInt(1, uid);
            ps.setDouble(2, a);
            ps.executeUpdate();

            System.out.println(" Withdraw Request Sent");
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void downline(int uid) {
        try {
            Connection con = getCon();
            PreparedStatement ps =
                con.prepareStatement("SELECT user_id,name FROM users WHERE referral_id=?");
            ps.setInt(1, uid);
            ResultSet rs = ps.executeQuery();

            System.out.println("My Downline:");
            while (rs.next()) {
                System.out.println(rs.getInt(1)+" - "+rs.getString(2));
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void transactionHistory(int uid) {
        try {
            Connection con = getCon();
            PreparedStatement ps =
                con.prepareStatement("SELECT amount,type,created_at FROM wallet_txn WHERE user_id=?");
            ps.setInt(1, uid);
            ResultSet rs = ps.executeQuery();

            System.out.println("AMOUNT | TYPE | DATE");
            while (rs.next()) {
                System.out.println(
                    rs.getDouble(1)+" | "+
                    rs.getString(2)+" | "+
                    rs.getTimestamp(3)
                );
            }
            con.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}

