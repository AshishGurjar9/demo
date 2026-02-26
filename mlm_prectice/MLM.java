// // import java.sql.*;
// // import java.util.Scanner;

// // public class MLM {

// //     Scanner r = new Scanner(System.in);

// //     String url = "jdbc:mysql://localhost:3306/MLM";
// //     String user = "root";
// //     String pass = "Ashish@123";

// //     public static void main(String[] args) {
// //         MLM app = new MLM();
// //         app.start();
// //     }

// //     // ================= MAIN MENU =================
// //     public void start() {
// //         while (true) {
// //             System.out.println("\n--- MENU ---");
// //             System.out.println("1. Login");
// //             System.out.println("2. Register");
// //             System.out.println("3. Exit");
// //             System.out.print("Enter choice: ");

// //             int choice = r.nextInt();
// //             r.nextLine();

// //             switch (choice) {
// //                 case 1:
// //                     login();
// //                     break;
// //                 case 2:
// //                     register();
// //                     break;
// //                 case 3:
// //                     System.out.println("Thank you for visiting");
// //                     System.exit(0);
// //                 default:
// //                     System.out.println("Invalid choice");
// //             }
// //         }
// //     }

// //     // ================= LOGIN =================
// //     public void login() {

// //         System.out.print("Enter User ID: ");
// //         int userId = r.nextInt();
// //         r.nextLine();

// //         System.out.print("Enter Email: ");
// //         String email = r.nextLine();

// //         System.out.print("Enter Password: ");
// //         String password = r.nextLine();

// //         try (Connection con = DriverManager.getConnection(url, user, pass)) {

// //             String sql = "SELECT email, password FROM register WHERE user_id=?";
// //             PreparedStatement ps = con.prepareStatement(sql);
// //             ps.setInt(1, userId);
// //             ResultSet rs = ps.executeQuery();

// //             // user_id not found
// //             if (!rs.next()) {
// //                 System.out.println("Your Not Register");
// //                 return;
// //             }

// //             // email / password wrong
// //             if (!rs.getString("email").equals(email) ||
// //                 !rs.getString("password").equals(password)) {

// //                 System.out.println("Invalid information try Again ");
// //                 return;
// //             }

// //             // success login
// //             if (userId == 1) {
// //                 System.out.println("Welcome Admin!");
// //                 adminDashboard();
// //             } else {
// //                 System.out.println("Welcome User!");
// //                 userDashboard(userId);
// //             }

// //         } catch (Exception e) {
// //             System.out.println(e);
// //         }
// //     }

// //     // ================= ADMIN DASHBOARD =================
// //     public void adminDashboard() {

// //         System.out.println("\n--- ADMIN DASHBOARD ---");
// //         System.out.println("1. View Users");
// //         System.out.println("2. Logout");
// //         System.out.print("Enter choice: ");

// //         int choice = r.nextInt();
// //         r.nextLine();

// //         switch (choice) {
// //             case 1:
// //                 viewUsers();
// //                 adminDashboard();
// //                 break;
// //             case 2:
// //                 System.out.println("Admin Logged Out");
// //                 break;
// //             default:
// //                 System.out.println("Invalid choice");
// //                 adminDashboard();
// //         }
// //     }

// //     // ================= USER DASHBOARD =================
// //     public void userDashboard(int userId) {
// //         System.out.println("\n--- USER DASHBOARD ---");
// //         System.out.println("User ID: " + userId);
// //         System.out.println("1. Logout");
// //         r.nextInt();
// //         r.nextLine();
// //         System.out.println("User Logged Out");
// //     }

// //     // ================= VIEW USERS =================
// //     public void viewUsers() {
// //         try (Connection con = DriverManager.getConnection(url, user, pass)) {

// //             String sql = "SELECT user_id, name, email FROM register WHERE user_id != 1";
// //             Statement st = con.createStatement();
// //             ResultSet rs = st.executeQuery(sql);

// //             System.out.println("\nRegistered Users:");
// //             while (rs.next()) {
// //                 System.out.println(
// //                         "ID: " + rs.getInt("user_id") +
// //                         "| Name: " + rs.getString("name") +
// //                         "| Email: " + rs.getString("email22")
// //                 );
// //             }

// //         } catch (Exception e) {
// //             System.out.println(e);
// //         }
// //     }

// //     // ================= REGISTER =================
// //     public void register() {

// //         System.out.print("Enter Name: ");
// //         String name = r.nextLine();

// //         System.out.print("Enter Referral ID: ");
// //         int referId = r.nextInt();
// //         r.nextLine();

// //         System.out.print("Enter Email: ");
// //         String email = r.nextLine();

// //         System.out.print("Enter Password: ");
// //         String password = r.nextLine();

// //         try (Connection con = DriverManager.getConnection(url, user, pass)) {

// //             // check referral id
// //             String checkRef = "SELECT user_id FROM register WHERE user_id=?";
// //             PreparedStatement psRef = con.prepareStatement(checkRef);
// //             psRef.setInt(1, referId);
// //             ResultSet rs = psRef.executeQuery();

// //             if (!rs.next()) {
// //                 System.out.println("Invalid Referral ID");
// //                 return;
// //             }

// //             String insertSql =
// //                     "INSERT INTO register (name, refer_id, email, password) VALUES (?, ?, ?, ?)";
// //             PreparedStatement ps = con.prepareStatement(insertSql);

// //             ps.setString(1, name);
// //             ps.setInt(2, referId);
// //             ps.setString(3, email);
// //             ps.setString(4, password);

// //             ps.executeUpdate();
// //             System.out.println("User Registered Successfully!");

// //         } catch (Exception e) {
// //             System.out.println(e);
// //         }
// //     }
// // }

// import java.sql.*;
// import java.util.Scanner;

// public class MLM {

//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

//     // ================= MAIN MENU =================
//     public void start() {
//         while (true) {
//             System.out.println("\n--- MAIN MENU ---");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     loginMenu();
//                     break;
//                 case 2:
//                     register();
//                     break;
//                 case 3:
//                     System.out.println("Thank you for visiting");
//                     System.exit(0);
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= LOGIN TYPE MENU =================
//     public void loginMenu() {
//         System.out.println("\n--- LOGIN TYPE ---");
//         System.out.println("1. Admin Login");
//         System.out.println("2. User Login");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         switch (choice) {
//             case 1:
//                 adminLogin();
//                 break;
//             case 2:
//                 userLogin();
//                 break;
//             case 3:
//                 return;
//             default:
//                 System.out.println("Invalid choice");
//         }
//     }

//     // ================= ADMIN LOGIN =================
//     public void adminLogin() {

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println("❌ You are not an ADMIN");
//                 return;
//             }

//             System.out.println("✅ Welcome ADMIN");
//             adminDashboard();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER LOGIN =================
//     public void userLogin() {

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("USER")) {
//                 System.out.println("❌ Admin cannot login as User");
//                 return;
//             }

//             int userId = rs.getInt("user_id");
//             System.out.println("✅ Welcome USER");
//             userDashboard(userId);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= ADMIN DASHBOARD =================
//     public void adminDashboard() {

//         while (true) {
//             System.out.println("\n--- ADMIN DASHBOARD ---");
//             System.out.println("1. View Users");
//             System.out.println("2. Block / Manage Users");
//             System.out.println("3. Approve / Reject Withdrawals");
//             System.out.println("4. Set Commission Plan");
//             System.out.println("5. Generate Reports");
//             System.out.println("6. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     viewUsers();
//                     break;
//                 case 2:
//                     System.out.println("User Block / Manage (Future Scope)");
//                     break;
//                 case 3:
//                     System.out.println("Withdrawal Approval (Future Scope)");
//                     break;
//                 case 4:
//                     System.out.println("Commission Plan Setup (Future Scope)");
//                     break;
//                 case 5:
//                     System.out.println("Reports Generated (Future Scope)");
//                     break;
//                 case 6:
//                     System.out.println("Admin Logged Out");
//                     return;
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= USER DASHBOARD =================
//     public void userDashboard(int userId) {

//         while (true) {
//             System.out.println("\n--- USER DASHBOARD ---");
//             System.out.println("User ID: " + userId);
//             System.out.println("1. View Downline");
//             System.out.println("2. Check Wallet Balance");
//             System.out.println("3. Request Withdrawal");
//             System.out.println("4. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     System.out.println("Downline View (Future Scope)");
//                     break;
//                 case 2:
//                     System.out.println("Wallet Balance (Future Scope)");
//                     break;
//                 case 3:
//                     System.out.println("Withdrawal Request (Future Scope)");
//                     break;
//                 case 4:
//                     System.out.println("User Logged Out");
//                     return;
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= VIEW USERS (ADMIN ONLY) =================
//     public void viewUsers() {
//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, role FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n--- REGISTERED USERS ---");
//             while (rs.next()) {
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Role: " + rs.getString("role")
//                 );
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         System.out.print("Enter Name: ");
//         String name = r.nextLine();

//         System.out.print("Enter Referral ID: ");
//         int referId = r.nextInt();
//         r.nextLine();

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String checkRef = "SELECT user_id FROM register WHERE user_id=?";
//             PreparedStatement psRef = con.prepareStatement(checkRef);
//             psRef.setInt(1, referId);
//             ResultSet rs = psRef.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Referral ID");
//                 return;
//             }

//             String insertSql =
//                     "INSERT INTO register (name, refer_id, email, password, role) VALUES (?, ?, ?, ?, 'USER')";
//             PreparedStatement ps = con.prepareStatement(insertSql);

//             ps.setString(1, name);
//             ps.setInt(2, referId);
//             ps.setString(3, email);
//             ps.setString(4, password);

//             ps.executeUpdate();
//             System.out.println("✅ User Registered Successfully!");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

// import java.sql.*;
// import java.util.Scanner;

// public class MLM {

//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

//     // ================= MAIN MENU =================
//     public void start() {
//         while (true) {
//             System.out.println("\n--- MAIN MENU ---");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     loginMenu();
//                     break;
//                 case 2:
//                     register();
//                     break;
//                 case 3:
//                     System.out.println("Thank you for visiting");
//                     System.exit(0);
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= LOGIN TYPE MENU =================
//     public void loginMenu() {
//         System.out.println("\n--- LOGIN TYPE ---");
//         System.out.println("1. Admin Login");
//         System.out.println("2. User Login");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         switch (choice) {
//             case 1:
//                 adminLogin();
//                 break;
//             case 2:
//                 userLogin();
//                 break;
//             case 3:
//                 return;
//             default:
//                 System.out.println("Invalid choice");
//         }
//     }

//     // ================= ADMIN LOGIN =================
//     public void adminLogin() {

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println("❌ You are not an ADMIN");
//                 return;
//             }

//             System.out.println("✅ Welcome ADMIN");
//             adminDashboard();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER LOGIN =================
//     public void userLogin() {

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("USER")) {
//                 System.out.println("❌ Admin cannot login as User");
//                 return;
//             }

//             int userId = rs.getInt("user_id");
//             System.out.println("✅ Welcome USER");
//             userDashboard(userId);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= ADMIN DASHBOARD =================
//     public void adminDashboard() {

//         while (true) {
//             System.out.println("\n--- ADMIN DASHBOARD ---");
//             System.out.println("1. View Users");
//             System.out.println("2. Block / Manage Users");
//             System.out.println("3. Approve / Reject Withdrawals");
//             System.out.println("4. Set Commission Plan");
//             System.out.println("5. Generate Reports");
//             System.out.println("6. View Full User Tree");
//             System.out.println("7. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     viewUsers();
//                     break;
//                 case 2:
//                     System.out.println("User Block / Manage (Future Scope)");
//                     break;
//                 case 3:
//                     System.out.println("Withdrawal Approval (Future Scope)");
//                     break;
//                 case 4:
//                     System.out.println("Commission Plan Setup (Future Scope)");
//                     break;
//                 case 5:
//                     System.out.println("Reports Generated (Future Scope)");
//                     break;
//                 case 6:
//                     printUserTree(0, 0);
//                     break;
//                 case 7:
//                     System.out.println("Admin Logged Out");
//                     return;
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= USER DASHBOARD =================
//     public void userDashboard(int userId) {

//         while (true) {
//             System.out.println("\n--- USER DASHBOARD ---");
//             System.out.println("User ID: " + userId);
//             System.out.println("1. View Downline");
//             System.out.println("2. Check Wallet Balance");
//             System.out.println("3. Request Withdrawal");
//             System.out.println("4. View My Referral Tree");
//             System.out.println("5. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     System.out.println("Downline View (Future Scope)");
//                     break;
//                 case 2:
//                     System.out.println("Wallet Balance (Future Scope)");
//                     break;
//                 case 3:
//                     System.out.println("Withdrawal Request (Future Scope)");
//                     break;
//                 case 4:
//                     printUserTree(userId, 0);
//                     break;
//                 case 5:
//                     System.out.println("User Logged Out");
//                     return;
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= VIEW USERS =================
//     public void viewUsers() {
//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, role FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n--- REGISTERED USERS ---");
//             while (rs.next()) {
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Role: " + rs.getString("role")
//                 );
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         System.out.print("Enter Name: ");
//         String name = r.nextLine();

//         System.out.print("Enter Referral ID: ");
//         int referId = r.nextInt();
//         r.nextLine();

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String checkRef = "SELECT user_id FROM register WHERE user_id=?";
//             PreparedStatement psRef = con.prepareStatement(checkRef);
//             psRef.setInt(1, referId);
//             ResultSet rs = psRef.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Referral ID");
//                 return;
//             }

//             String insertSql =
//                     "INSERT INTO register (name, refer_id, email, password, role) VALUES (?, ?, ?, ?, 'USER')";
//             PreparedStatement ps = con.prepareStatement(insertSql);

//             ps.setString(1, name);
//             ps.setInt(2, referId);
//             ps.setString(3, email);
//             ps.setString(4, password);

//             ps.executeUpdate();
//             System.out.println("✅ User Registered Successfully!");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= TREE PRINT (ADMIN + USER) =================
//     public void printUserTree(int parentId, int level) {
//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql;
//             PreparedStatement ps;

//             if (parentId == 0) {
//                 sql = "SELECT user_id, name FROM register WHERE refer_id IS NULL OR refer_id=0";
//                 ps = con.prepareStatement(sql);
//             } else {
//                 sql = "SELECT user_id, name FROM register WHERE refer_id=?";
//                 ps = con.prepareStatement(sql);
//                 ps.setInt(1, parentId);
//             }

//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {
//                 for (int i = 0; i < level; i++) {
//                     System.out.print("   ");
//                 }
//                 System.out.println("↳ " + rs.getInt("user_id") + " : " + rs.getString("name"));
//                 printUserTree(rs.getInt("user_id"), level + 1);
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

// import java.sql.*;
// import java.util.Scanner;

// public class MLM {

//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

//     // ================= MAIN MENU =================
//     public void start() {
//         while (true) {
//             System.out.println("\n--- MAIN MENU ---");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     loginMenu();
//                     break;
//                 case 2:
//                     register();
//                     break;
//                 case 3:
//                     System.out.println("Thank you for visiting");
//                     System.exit(0);
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= LOGIN TYPE MENU =================
//     public void loginMenu() {
//         System.out.println("\n--- LOGIN TYPE ---");
//         System.out.println("1. Admin Login");
//         System.out.println("2. User Login");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         switch (choice) {
//             case 1:
//                 adminLogin();
//                 break;
//             case 2:
//                 userLogin();
//                 break;
//             case 3:
//                 return;
//             default:
//                 System.out.println("Invalid choice");
//         }
//     }

//     // ================= ADMIN LOGIN =================
//     public void adminLogin() {

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println(" Invalid Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println(" You are not an ADMIN");
//                 return;
//             }

//             System.out.println(" Welcome ADMIN");
//             adminDashboard();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER LOGIN =================
//     public void userLogin() {

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println(" Invalid Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("USER")) {
//                 System.out.println(" Admin cannot login as User");
//                 return;
//             }

//             int userId = rs.getInt("user_id");
//             System.out.println(" Welcome USER");
//             userDashboard(userId);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= ADMIN DASHBOARD =================
//     public void adminDashboard() {

//         while (true) {
//             System.out.println("\n--- ADMIN DASHBOARD ---");
//             System.out.println("1. View Users");
//             System.out.println("2. Block / Manage Users");
//             System.out.println("3. Approve / Reject Withdrawals");
//             System.out.println("4. Set Commission Plan");
//             System.out.println("5. Generate Reports");
//             System.out.println("6. View Full User Tree");
//             System.out.println("7. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     viewUsers();
//                     break;
//                 case 2:
//                     System.out.println("User Block / Manage (Future Scope)");
//                     break;
//                 case 3:
//                     System.out.println("Withdrawal Approval (Future Scope)");
//                     break;
//                 case 4:
//                     System.out.println("Commission Plan Setup (Future Scope)");
//                     break;
//                 case 5:
//                     System.out.println("Reports Generated (Future Scope)");
//                     break;
//                 case 6:
//                     System.out.println("\n--- FULL REFERRAL TREE ---");
//                     printUserTree(0, "");
//                     break;
//                 case 7:
//                     System.out.println("Admin Logged Out");
//                     return;
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= USER DASHBOARD =================
//     public void userDashboard(int userId) {

//         while (true) {
//             System.out.println("\n--- USER DASHBOARD ---");
//             System.out.println("User ID: " + userId);
//             System.out.println("1. View Downline");
//             System.out.println("2. Check Wallet Balance");
//             System.out.println("3. Request Withdrawal");
//             System.out.println("4. View My Referral Tree");
//             System.out.println("5. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             switch (choice) {
//                 case 1:
//                     System.out.println("Downline View (Future Scope)");
//                     break;
//                 case 2:
//                     System.out.println("Wallet Balance (Future Scope)");
//                     break;
//                 case 3:
//                     System.out.println("Withdrawal Request (Future Scope)");
//                     break;
//                 case 4:
//                     System.out.println("\n--- MY REFERRAL TREE ---");
//                     printUserTree(userId, "");
//                     break;
//                 case 5:
//                     System.out.println("User Logged Out");
//                     return;
//                 default:
//                     System.out.println("Invalid choice");
//             }
//         }
//     }

//     // ================= VIEW USERS (ADMIN ONLY) =================
//     public void viewUsers() {
//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, role FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n--- REGISTERED USERS ---");
//             while (rs.next()) {
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Role: " + rs.getString("role")
//                 );
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         System.out.print("Enter Name: ");
//         String name = r.nextLine();

//         System.out.print("Enter Referral ID: ");
//         int referId = r.nextInt();
//         r.nextLine();

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String checkRef = "SELECT user_id FROM register WHERE user_id=?";
//             PreparedStatement psRef = con.prepareStatement(checkRef);
//             psRef.setInt(1, referId);
//             ResultSet rs = psRef.executeQuery();

//             if (!rs.next()) {
//                 System.out.println(" Invalid Referral ID");
//                 return;
//             }

//             String insertSql =
//                     "INSERT INTO register (name, refer_id, email, password, role) VALUES (?, ?, ?, ?, 'USER')";
//             PreparedStatement ps = con.prepareStatement(insertSql);

//             ps.setString(1, name);
//             ps.setInt(2, referId);
//             ps.setString(3, email);
//             ps.setString(4, password);

//             ps.executeUpdate();
//             System.out.println("User Registered Successfully!");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= TREE PRINT (ADMIN + USER) =================
//     public void printUserTree(int parentId, String prefix) {
//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql;
//             PreparedStatement ps;

//             if (parentId == 0) {
//                 sql = "SELECT user_id, name, refer_id FROM register WHERE refer_id IS NULL OR refer_id=0";
//                 ps = con.prepareStatement(sql);
//             } else {
//                 sql = "SELECT user_id, name, refer_id FROM register WHERE refer_id=?";
//                 ps = con.prepareStatement(sql);
//                 ps.setInt(1, parentId);
//             }

//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {
//                 int userId = rs.getInt("user_id");
//                 String name = rs.getString("name");
//                 int refId = rs.getInt("refer_id");

//                 System.out.println(prefix + "[UserID: " + userId + " | Name: " + name + " | ReferrerID: " + refId + "]");
//                 printUserTree(userId, prefix + "   ");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

// import java.sql.*;
// import java.util.Scanner;

// public class MLM {

//     // ================= GLOBAL VARIABLES =================
//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

//     // ================= MAIN METHOD =================
//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

//     // ================= MAIN MENU =================
//     public void start() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        MLM MAIN MENU         ");
//             System.out.println("==============================");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 loginMenu();
//             } 
//             else if (choice == 2) {
//                 register();
//             } 
//             else if (choice == 3) {
//                 System.out.println("Thank you for visiting MLM System");
//                 System.exit(0);
//             } 
//             else {
//                 System.out.println("Invalid choice! Try again");
//             }
//         }
//     }

//     // ================= LOGIN TYPE MENU =================
//     public void loginMenu() {

//         System.out.println("\n------------------------------");
//         System.out.println("        LOGIN TYPE            ");
//         System.out.println("------------------------------");
//         System.out.println("1. Admin Login");
//         System.out.println("2. User Login");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         if (choice == 1) {
//             adminLogin();
//         } 
//         else if (choice == 2) {
//             userLogin();
//         } 
//         else {
//             return;
//         }
//     }

//     // ================= ADMIN LOGIN =================
//     public void adminLogin() {

//         System.out.print("Enter Admin Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Admin Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Admin Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println("❌ Access Denied! Not an Admin");
//                 return;
//             }

//             System.out.println("✅ Admin Login Successful");
//             adminDashboard();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER LOGIN =================
//     public void userLogin() {

//         System.out.print("Enter User Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter User Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, role, status FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Credentials");
//                 return;
//             }

//             String role = rs.getString("role");
//             String status = rs.getString("status");

//             if (!role.equalsIgnoreCase("USER")) {
//                 System.out.println("❌ Admin cannot login as User");
//                 return;
//             }

//             if (status.equalsIgnoreCase("BLOCKED")) {
//                 System.out.println("❌ Your account is BLOCKED by Admin");
//                 return;
//             }

//             int userId = rs.getInt("user_id");

//             System.out.println("✅ User Login Successful");
//             userDashboard(userId);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= ADMIN DASHBOARD =================
//     public void adminDashboard() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        ADMIN DASHBOARD       ");
//             System.out.println("==============================");
//             System.out.println("1. View Users");
//             System.out.println("2. Block / Manage Users");
//             System.out.println("3. Approve / Reject Withdrawals");
//             System.out.println("4. Set Commission Plan");
//             System.out.println("5. Generate Reports");
//             System.out.println("6. View Full User Tree");
//             System.out.println("7. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 viewUsers();
//             } 
//             else if (choice == 2) {
//                 manageUsers();
//             } 
//             else if (choice == 6) {
//                 printUserTree(0, "");
//             } 
//             else if (choice == 7) {
//                 System.out.println("Admin Logged Out");
//                 return;
//             } 
//             else {
//                 System.out.println("Feature Coming Soon");
//             }
//         }
//     }

//     // ================= USER DASHBOARD =================
//     public void userDashboard(int userId) {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        USER DASHBOARD        ");
//             System.out.println("==============================");
//             System.out.println("User ID: " + userId);
//             System.out.println("1. View Downline");
//             System.out.println("2. Check Wallet Balance");
//             System.out.println("3. Request Withdrawal");
//             System.out.println("4. View My Referral Tree");
//             System.out.println("5. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 4) {
//                 printUserTree(userId, "");
//             } 
//             else if (choice == 5) {
//                 System.out.println("User Logged Out");
//                 return;
//             } 
//             else {
//                 System.out.println("Feature Coming Soon");
//             }
//         }
//     }

//     // ================= VIEW USERS =================
//     public void viewUsers() {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, role, status FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n----------- USER LIST -----------");

//             while (rs.next()) {

//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Role: " + rs.getString("role") +
//                         " | Status: " + rs.getString("status")
//                 );
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= BLOCK / UNBLOCK USERS =================
//     public void manageUsers() {

//         System.out.println("\n=========== USER MANAGEMENT ===========");
//         System.out.println("1. Block User");
//         System.out.println("2. Unblock User");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         if (choice == 3) {
//             return;
//         }

//         System.out.print("Enter User ID: ");
//         int userId = r.nextInt();
//         r.nextLine();

//         String newStatus = "";

//         if (choice == 1) {
//             newStatus = "BLOCKED";
//         } 
//         else if (choice == 2) {
//             newStatus = "ACTIVE";
//         } 
//         else {
//             System.out.println("Invalid Option");
//             return;
//         }

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "UPDATE register SET status=? WHERE user_id=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, newStatus);
//             ps.setInt(2, userId);

//             int rows = ps.executeUpdate();

//             if (rows > 0) {
//                 System.out.println("✅ User status updated to " + newStatus);
//             } 
//             else {
//                 System.out.println("❌ Invalid User ID");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         System.out.print("Enter Name: ");
//         String name = r.nextLine();

//         System.out.print("Enter Referral ID: ");
//         int referId = r.nextInt();
//         r.nextLine();

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String insertSql =
//                     "INSERT INTO register (name, refer_id, email, password, role, status) " +
//                     "VALUES (?, ?, ?, ?, 'USER', 'ACTIVE')";

//             PreparedStatement ps = con.prepareStatement(insertSql);

//             ps.setString(1, name);
//             ps.setInt(2, referId);
//             ps.setString(3, email);
//             ps.setString(4, password);

//             ps.executeUpdate();

//             System.out.println("✅ User Registered Successfully");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER TREE =================
//     public void printUserTree(int parentId, String prefix) {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql;

//             if (parentId == 0) {
//                 sql = "SELECT user_id, name, refer_id FROM register WHERE refer_id IS NULL OR refer_id=0";
//             } 
//             else {
//                 sql = "SELECT user_id, name, refer_id FROM register WHERE refer_id=?";
//             }

//             PreparedStatement ps = con.prepareStatement(sql);

//             if (parentId != 0) {
//                 ps.setInt(1, parentId);
//             }

//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {

//                 int uid = rs.getInt("user_id");
//                 String uname = rs.getString("name");

//                 System.out.println(prefix + "|-- UserID: " + uid + " | Name: " + uname);
//                 printUserTree(uid, prefix + "    ");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

// import java.sql.*;
// import java.util.Scanner;

// public class MLM {

//     // ================= GLOBAL VARIABLES =================
//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

//     // ================= MAIN METHOD =================
//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

//     // ================= MAIN MENU =================
//     public void start() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        MLM MAIN MENU         ");
//             System.out.println("==============================");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 loginMenu();
//             } 
//             else if (choice == 2) {
//                 register();
//             } 
//             else if (choice == 3) {
//                 System.out.println("Thank you for visiting MLM System");
//                 System.exit(0);
//             } 
//             else {
//                 System.out.println("Invalid choice! Try again");
//             }
//         }
//     }

//     // ================= LOGIN TYPE MENU =================
//     public void loginMenu() {

//         System.out.println("\n------------------------------");
//         System.out.println("        LOGIN TYPE            ");
//         System.out.println("------------------------------");
//         System.out.println("1. Admin Login");
//         System.out.println("2. User Login");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         if (choice == 1) {
//             adminLogin();
//         } 
//         else if (choice == 2) {
//             userLogin();
//         } 
//         else {
//             return;
//         }
//     }

//     // ================= ADMIN LOGIN =================
//     public void adminLogin() {

//         System.out.print("Enter Admin Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Admin Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Admin Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println("❌ Access Denied! Not an Admin");
//                 return;
//             }

//             System.out.println("✅ Admin Login Successful");
//             adminDashboard();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER LOGIN =================
//     public void userLogin() {

//         System.out.print("Enter User Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter User Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, role, status FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println(" Invalid Credentials");
//                 return;
//             }

//             if (rs.getString("status").equalsIgnoreCase("BLOCKED")) {
//                 System.out.println(" Your account is BLOCKED by Admin");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("USER")) {
//                 System.out.println(" Admin cannot login as User");
//                 return;
//             }

//             int userId = rs.getInt("user_id");
//             System.out.println(" User Login Successful");
//             userDashboard(userId);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= ADMIN DASHBOARD =================
//     public void adminDashboard() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        ADMIN DASHBOARD       ");
//             System.out.println("==============================");
//             System.out.println("1. View All Users");
//             System.out.println("2. Block / Unblock User");
//             System.out.println("3. View Blocked Users");
//             System.out.println("4. View Full User Tree");
//             System.out.println("5. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 viewUsers();
//             }
//             else if (choice == 2) {
//                 manageUsers();
//             }
//             else if (choice == 3) {
//                 viewBlockedUsers();
//             }
//             else if (choice == 4) {
//                 printUserTree(0, "");
//             }
//             else if (choice == 5) {
//                 System.out.println("Admin Logged Out");
//                 return;
//             }
//             else {
//                 System.out.println("Invalid Option");
//             }
//         }
//     }

//     // ================= VIEW ALL USERS =================
//     public void viewUsers() {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, role, status FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n----------- ALL USERS -----------");

//             while (rs.next()) {
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Role: " + rs.getString("role") +
//                         " | Status: " + rs.getString("status")
//                 );
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= VIEW BLOCKED USERS =================
//     public void viewBlockedUsers() {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, role, status FROM register WHERE status='BLOCKED'";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n-------- BLOCKED USERS --------");

//             boolean found = false;

//             while (rs.next()) {

//                 found = true;

//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Role: " + rs.getString("role") +
//                         " | Status: " + rs.getString("status")
//                 );
//             }

//             if (!found) {
//                 System.out.println(" No Blocked Users Found");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= BLOCK / UNBLOCK =================
//     public void manageUsers() {

//         System.out.println("\n1. Block User");
//         System.out.println("2. Unblock User");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         System.out.print("Enter User ID: ");
//         int userId = r.nextInt();
//         r.nextLine();

//         String status = (choice == 1) ? "BLOCKED" : "ACTIVE";

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "UPDATE register SET status=? WHERE user_id=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, status);
//             ps.setInt(2, userId);

//             int rows = ps.executeUpdate();

//             if (rows > 0) {
//                 System.out.println(" User status updated to " + status);
//             } else {
//                 System.out.println(" Invalid User ID");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         System.out.print("Enter Name: ");
//         String name = r.nextLine();

//         System.out.print("Enter Referral ID: ");
//         int referId = r.nextInt();
//         r.nextLine();

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "INSERT INTO register (name, refer_id, email, password, role, status) " +
//                          "VALUES (?, ?, ?, ?, 'USER', 'ACTIVE')";

//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, name);
//             ps.setInt(2, referId);
//             ps.setString(3, email);
//             ps.setString(4, password);

//             ps.executeUpdate();

//             System.out.println(" User Registered Successfully");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER TREE =================
//     public void printUserTree(int parentId, String prefix) {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = (parentId == 0)
//                     ? "SELECT user_id, name FROM register WHERE refer_id IS NULL OR refer_id=0"
//                     : "SELECT user_id, name FROM register WHERE refer_id=?";

//             PreparedStatement ps = con.prepareStatement(sql);

//             if (parentId != 0) {
//                 ps.setInt(1, parentId);
//             }

//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {

//                 int uid = rs.getInt("user_id");
//                 String uname = rs.getString("name");

//                 System.out.println(prefix + "|-- UserID: " + uid + " | Name: " + uname);
//                 printUserTree(uid, prefix + "    ");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }// ================= USER DASHBOARD =================
// public void userDashboard(int userId) {

//     while (true) {

//         System.out.println("\n==============================");
//         System.out.println("        USER DASHBOARD        ");
//         System.out.println("==============================");
//         System.out.println("User ID: " + userId);
//         System.out.println("1. View My Referral Tree");
//         System.out.println("2. Check Wallet Balance");
//         System.out.println("3. Request Withdrawal");
//         System.out.println("4. Logout");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         if (choice == 1) {
//             System.out.println("\n--- MY REFERRAL TREE ---");
//             printUserTree(userId, "");
//         }
//         else if (choice == 2) {
//             System.out.println(" Wallet Balance Feature Coming Soon");
//         }
//         else if (choice == 3) {
//             System.out.println(" Withdrawal Feature Coming Soon");
//         }
//         else if (choice == 4) {
//             System.out.println("User Logged Out Successfully");
//             return;
//         }
//         else {
//             System.out.println("Invalid Option! Try Again");
//         }
//     }
// }

// }

// import java.sql.*;
// import java.util.Scanner;

// public class MLM {

//     // ================= GLOBAL VARIABLES =================
//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

//     // ================= MAIN METHOD =================
//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

//     // ================= MAIN MENU =================
//     public void start() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        MLM MAIN MENU         ");
//             System.out.println("==============================");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 loginMenu();
//             } 
//             else if (choice == 2) {
//                 register();
//             } 
//             else if (choice == 3) {
//                 System.out.println("Thank you for visiting MLM System");
//                 System.exit(0);
//             } 
//             else {
//                 System.out.println("Invalid choice! Try again");
//             }
//         }
//     }

//     // ================= LOGIN TYPE MENU =================
//     public void loginMenu() {

//         System.out.println("\n------------------------------");
//         System.out.println("        LOGIN TYPE            ");
//         System.out.println("------------------------------");
//         System.out.println("1. Admin Login");
//         System.out.println("2. User Login");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         if (choice == 1) {
//             adminLogin();
//         } 
//         else if (choice == 2) {
//             userLogin();
//         } 
//         else {
//             return;
//         }
//     }

//     // ================= ADMIN LOGIN =================
//     public void adminLogin() {

//         System.out.print("Enter Admin Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Admin Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Admin Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println("❌ Access Denied! Not an Admin");
//                 return;
//             }

//             System.out.println("✅ Admin Login Successful");
//             adminDashboard();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER LOGIN =================
//     public void userLogin() {

//         System.out.print("Enter User Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter User Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, role, status FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("USER")) {
//                 System.out.println("❌ Admin cannot login as User");
//                 return;
//             }

//             if (rs.getString("status").equalsIgnoreCase("BLOCKED")) {
//                 System.out.println("❌ Your account is BLOCKED by Admin");
//                 return;
//             }

//             int userId = rs.getInt("user_id");

//             System.out.println("✅ User Login Successful");
//             userDashboard(userId);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= ADMIN DASHBOARD =================
//     public void adminDashboard() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        ADMIN DASHBOARD       ");
//             System.out.println("==============================");
//             System.out.println("1. View Users");
//             System.out.println("2. Block / Manage Users");
//             System.out.println("3. Approve / Reject Withdrawals");
//             System.out.println("4. Set Commission Plan");
//             System.out.println("5. Generate Reports");
//             System.out.println("6. View Full User Tree");
//             System.out.println("7. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 viewUsers();
//             } 
//             else if (choice == 2) {
//                 manageUsers();
//             } 
//             else if (choice == 6) {
//                 printUserTree(0, "");
//             } 
//             else if (choice == 7) {
//                 System.out.println("Admin Logged Out");
//                 return;
//             } 
//             else {
//                 System.out.println("Feature Coming Soon");
//             }
//         }
//     }

//     // ================= USER DASHBOARD =================
//     public void userDashboard(int userId) {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        USER DASHBOARD        ");
//             System.out.println("==============================");
//             System.out.println("User ID: " + userId);
//             System.out.println("1. View Downline");
//             System.out.println("2. Check Wallet Balance");
//             System.out.println("3. Request Withdrawal");
//             System.out.println("4. View My Referral Tree");
//             System.out.println("5. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 4) {
//                 printUserTree(userId, "");
//             } 
//             else if (choice == 5) {
//                 System.out.println("User Logged Out");
//                 return;
//             } 
//             else {
//                 System.out.println("Feature Coming Soon");
//             }
//         }
//     }

//     // ================= VIEW USERS =================
//     public void viewUsers() {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, role, status FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n----------- USER LIST -----------");

//             while (rs.next()) {
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Role: " + rs.getString("role") +
//                         " | Status: " + rs.getString("status")
//                 );
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= BLOCK / MANAGE USERS (EXTENDED) =================
//     public void manageUsers() {

//         while (true) {

//             System.out.println("\n=========== USER MANAGEMENT ===========");
//             System.out.println("1. Block User");
//             System.out.println("2. Unblock User");
//             System.out.println("3. View Blocked Users"); // ✅ NEW ADD
//             System.out.println("4. Back");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 4) {
//                 return;
//             }

//             if (choice == 3) {
//                 viewBlockedUsers();   // ✅ NEW CALL
//                 continue;
//             }

//             System.out.print("Enter User ID: ");
//             int userId = r.nextInt();
//             r.nextLine();

//             String newStatus = "";

//             if (choice == 1) {
//                 newStatus = "BLOCKED";
//             } 
//             else if (choice == 2) {
//                 newStatus = "ACTIVE";
//             } 
//             else {
//                 System.out.println("Invalid Option");
//                 continue;
//             }

//             try (Connection con = DriverManager.getConnection(url, user, pass)) {

//                 String sql = "UPDATE register SET status=? WHERE user_id=?";
//                 PreparedStatement ps = con.prepareStatement(sql);

//                 ps.setString(1, newStatus);
//                 ps.setInt(2, userId);

//                 int rows = ps.executeUpdate();

//                 if (rows > 0) {
//                     System.out.println("✅ User status updated to " + newStatus);
//                 } 
//                 else {
//                     System.out.println("❌ Invalid User ID");
//                 }

//             } catch (Exception e) {
//                 System.out.println(e);
//             }
//         }
//     }

//     // ================= VIEW BLOCKED USERS (NEW ADD) =================
//     public void viewBlockedUsers() {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email FROM register WHERE status='BLOCKED'";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n------- BLOCKED USERS LIST -------");

//             boolean found = false;

//             while (rs.next()) {
//                 found = true;
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email")
//                 );
//             }

//             if (!found) {
//                 System.out.println("✅ No Blocked Users Found");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         System.out.print("Enter Name: ");
//         String name = r.nextLine();

//         System.out.print("Enter Referral ID: ");
//         int referId = r.nextInt();
//         r.nextLine();

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql =
//                 "INSERT INTO register (name, refer_id, email, password, role, status) " +
//                 "VALUES (?, ?, ?, ?, 'USER', 'ACTIVE')";

//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, name);
//             ps.setInt(2, referId);
//             ps.setString(3, email);
//             ps.setString(4, password);

//             ps.executeUpdate();

//             System.out.println("✅ User Registered Successfully");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER TREE =================
//     public void printUserTree(int parentId, String prefix) {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = (parentId == 0)
//                     ? "SELECT user_id, name FROM register WHERE refer_id IS NULL OR refer_id=0"
//                     : "SELECT user_id, name FROM register WHERE refer_id=?";

//             PreparedStatement ps = con.prepareStatement(sql);

//             if (parentId != 0) {
//                 ps.setInt(1, parentId);
//             }

//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {
//                 int uid = rs.getInt("user_id");
//                 String uname = rs.getString("name");

//                 System.out.println(prefix + "|-- UserID: " + uid + " | Name: " + uname);
//                 printUserTree(uid, prefix + "    ");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

// import java.sql.*;
// import java.util.Scanner;
// import java.util.regex.Pattern;

// public class MLM {

//     // ================= GLOBAL VARIABLES =================
//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

//     // ================= MAIN METHOD =================
//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

// ================= MAIN MENU =================
//     public void start() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        MLM MAIN MENU         ");
//             System.out.println("==============================");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 loginMenu();
//             } 
//             else if (choice == 2) {
//                 register();
//             } 
//             else if (choice == 3) {
//                 System.out.println("Thank you for visiting MLM System");
//                 System.exit(0);
//             } 
//             else {
//                 System.out.println("Invalid choice! Try again");
//             }
//         }
//     }

//     // ================= LOGIN TYPE MENU =================
//     public void loginMenu() {

//         System.out.println("\n------------------------------");
//         System.out.println("        LOGIN TYPE            ");
//         System.out.println("------------------------------");
//         System.out.println("1. Admin Login");
//         System.out.println("2. User Login");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice = r.nextInt();
//         r.nextLine();

//         if (choice == 1) {
//             adminLogin();
//         } 
//         else if (choice == 2) {
//             userLogin();
//         } 
//         else {
//             return;
//         }
//     }

//     // ================= ADMIN LOGIN =================
//     public void adminLogin() {

//         System.out.print("Enter Admin Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Admin Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT role FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Admin Credentials");
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println("❌ Access Denied! Not an Admin");
//                 return;
//             }

//             System.out.println("✅ Admin Login Successful");
//             adminDashboard();

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= USER LOGIN =================
//     public void userLogin() {

//         System.out.print("Enter User Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter User Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, role, status, referral_code FROM register WHERE email=? AND password=?";
//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, email);
//             ps.setString(2, password);

//             ResultSet rs = ps.executeQuery();

//             if (!rs.next()) {
//                 System.out.println("❌ Invalid Credentials");
//                 return;
//             }

//             String role = rs.getString("role");
//             String status = rs.getString("status");
//             String myCode = rs.getString("referral_code");

//             if (!role.equalsIgnoreCase("USER")) {
//                 System.out.println("❌ Admin cannot login as User");
//                 return;
//             }

//             if (status.equalsIgnoreCase("BLOCKED")) {
//                 System.out.println("❌ Your account is BLOCKED by Admin");
//                 return;
//             }

//             System.out.println("✅ User Login Successful");
//             userDashboard(myCode);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= ADMIN DASHBOARD =================
//     public void adminDashboard() {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        ADMIN DASHBOARD       ");
//             System.out.println("==============================");
//             System.out.println("1. View Users");
//             System.out.println("2. Block / Manage Users");
//             System.out.println("3. Approve / Reject Withdrawals");
//             System.out.println("4. Set Commission Plan");
//             System.out.println("5. Generate Reports");
//             System.out.println("6. View Full User Tree");
//             System.out.println("7. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 1) {
//                 viewUsers();
//             } 
//             else if (choice == 2) {
//                 manageUsers();
//             } 
//             else if (choice == 6) {
//                 printUserTree(null, ""); // null means root
//             } 
//             else if (choice == 7) {
//                 System.out.println("Admin Logged Out");
//                 return;
//             } 
//             else {
//                 System.out.println("Feature Coming Soon");
//             }
//         }
//     }

//     // ================= USER DASHBOARD =================
//     public void userDashboard(String myCode) {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        USER DASHBOARD        ");
//             System.out.println("==============================");
//             System.out.println("Referral Code: " + myCode);
//             System.out.println("1. View Downline");
//             System.out.println("2. Check Wallet Balance");
//             System.out.println("3. Request Withdrawal");
//             System.out.println("4. View My Referral Tree");
//             System.out.println("5. Logout");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 4) {
//                 printUserTree(myCode, "");
//             } 
//             else if (choice == 5) {
//                 System.out.println("User Logged Out");
//                 return;
//             } 
//             else {
//                 System.out.println("Feature Coming Soon");
//             }
//         }
//     }

//     // ================= VIEW USERS =================
//     public void viewUsers() {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, referral_code, parent_referral_code, role, status FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n----------- USER LIST -----------");

//             while (rs.next()) {
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Referral: " + rs.getString("referral_code") +
//                         " | Parent: " + rs.getString("parent_referral_code") +
//                         " | Role: " + rs.getString("role") +
//                         " | Status: " + rs.getString("status")
//                 );
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= BLOCK / MANAGE USERS =================
//     public void manageUsers() {

//         while (true) {

//             System.out.println("\n=========== USER MANAGEMENT ===========");
//             System.out.println("1. Block User");
//             System.out.println("2. Unblock User");
//             System.out.println("3. View Blocked Users");
//             System.out.println("4. Back");
//             System.out.print("Enter choice: ");

//             int choice = r.nextInt();
//             r.nextLine();

//             if (choice == 4) return;

//             if (choice == 3) {
//                 viewBlockedUsers();
//                 continue;
//             }

//             System.out.print("Enter User ID: ");
//             int userId = r.nextInt();
//             r.nextLine();

//             String newStatus = "";
//             if (choice == 1) newStatus = "BLOCKED";
//             else if (choice == 2) newStatus = "ACTIVE";
//             else {
//                 System.out.println("Invalid Option");
//                 continue;
//             }

//             try (Connection con = DriverManager.getConnection(url, user, pass)) {

//                 String sql = "UPDATE register SET status=? WHERE user_id=?";
//                 PreparedStatement ps = con.prepareStatement(sql);
//                 ps.setString(1, newStatus);
//                 ps.setInt(2, userId);

//                 int rows = ps.executeUpdate();

//                 if (rows > 0) System.out.println("✅ User status updated to " + newStatus);
//                 else System.out.println("❌ Invalid User ID");

//             } catch (Exception e) {
//                 System.out.println(e);
//             }
//         }
//     }

//     // ================= VIEW BLOCKED USERS =================
//     public void viewBlockedUsers() {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT user_id, name, email, referral_code, parent_referral_code FROM register WHERE status='BLOCKED'";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);

//             System.out.println("\n------- BLOCKED USERS LIST -------");

//             boolean found = false;

//             while (rs.next()) {
//                 found = true;
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                         " | Name: " + rs.getString("name") +
//                         " | Email: " + rs.getString("email") +
//                         " | Referral: " + rs.getString("referral_code") +
//                         " | Parent: " + rs.getString("parent_referral_code")
//                 );
//             }

//             if (!found) System.out.println("✅ No Blocked Users Found");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         System.out.print("Enter Name: ");
//         String name = r.nextLine();

//         String parentCode;
//         while (true) {
//             System.out.print("Enter Referral Code (MLM@number): ");
//             parentCode = r.nextLine().trim();

//             if (parentCode.isEmpty()) {
//                 parentCode = null; // allow root users
//                 break;
//             }

//             if (!Pattern.matches("MLM@\\d+", parentCode)) {
//                 System.out.println("❌ Invalid format. Format should be MLM@number");
//                 continue;
//             }

//             if (!referralExists(parentCode)) {
//                 System.out.println("❌ Referral Code does not exist. Try again.");
//                 continue;
//             }
//             break;
//         }

//         System.out.print("Enter Email: ");
//         String email = r.nextLine();

//         System.out.print("Enter Password: ");
//         String password = r.nextLine();

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String myCode = generateReferralCode(con);

//             String sql = "INSERT INTO register (name, email, password, role, referral_code, parent_referral_code) VALUES (?, ?, ?, 'USER', ?, ?)";

//             PreparedStatement ps = con.prepareStatement(sql);

//             ps.setString(1, name);
//             ps.setString(2, email);
//             ps.setString(3, password);
//             ps.setString(4, myCode);
//             ps.setString(5, parentCode);

//             ps.executeUpdate();

//             System.out.println("✅ User Registered Successfully. Your Referral Code: " + myCode);

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= HELPER: Check Referral Exists =================
//     public boolean referralExists(String code) {
//         if (code == null) return true;

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {
//             String sql = "SELECT referral_code FROM register WHERE referral_code=?";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, code);
//             ResultSet rs = ps.executeQuery();
//             return rs.next();
//         } catch (Exception e) {
//             System.out.println(e);
//             return false;
//         }
//     }

//     // ================= HELPER: Generate Referral Code =================
//     public String generateReferralCode(Connection con) {

//         try {
//             String sql = "SELECT COUNT(*) AS total FROM register";
//             Statement st = con.createStatement();
//             ResultSet rs = st.executeQuery(sql);
//             if (rs.next()) {
//                 int next = rs.getInt("total") + 1;
//                 return "MLM@" + next;
//             }
//         } catch (Exception e) {
//             System.out.println(e);
//         }
//         return "MLM@999"; // fallback
//     }

//     // ================= USER TREE =================
//     public void printUserTree(String parentCode, String prefix) {

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql;
//             if (parentCode == null) {
//                 sql = "SELECT name, referral_code FROM register WHERE parent_referral_code IS NULL";
//             } else {
//                 sql = "SELECT name, referral_code FROM register WHERE parent_referral_code=?";
//             }

//             PreparedStatement ps = con.prepareStatement(sql);
//             if (parentCode != null) ps.setString(1, parentCode);

//             ResultSet rs = ps.executeQuery();

//             while (rs.next()) {
//                 String code = rs.getString("referral_code");
//                 String uname = rs.getString("name");

//                 System.out.println(prefix + "|-- " + uname + " (" + code + ")");
//                 printUserTree(code, prefix + "    ");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
// }

import java.sql.*;
import java.util.Scanner;
import java.util.regex.Pattern;

public class MLM {

    // ================= GLOBAL VARIABLES =================
    Scanner r = new Scanner(System.in);

    String url = "jdbc:mysql://localhost:3306/MLM";
    String user = "root";
    String pass = "Ashish@123";

    // ================= MAIN METHOD =================
    public static void main(String[] args) {
        MLM app = new MLM();
        app.start();
    }

    // ================= MAIN MENU =================
    public void start() {
        System.out.println("\n                   .......................................");
        System.out.println("                                Radhe Radhe               ");
        System.out.println("                   .......................................");

        System.out.println("________________________________________________________________________________");
        System.out.println("        WELCOME TO THE MLM (Multi-Level Marketing) MANAGEMENT SYSTEM            ");
        System.out.println("________________________________________________________________________________");

        while (true) {

            System.out.println("\n================================");
            System.out.println("     @@ MLM MAIN MENU @@        ");
            System.out.println("================================");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = r.nextInt();
                r.nextLine();
            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter number only (1-3)");
                r.nextLine();
                continue;
            }

            if (choice == 1) {
                loginMenu();
            } else if (choice == 2) {
                register();
            } else if (choice == 3) {
                System.out.println("Thank you for visiting MLM System");
                System.out.println(" _____________________________________");
                System.out.println("             Radhe Radhe              ");
                System.out.println(" _____________________________________");

                System.exit(0);

            } else {
                System.out.println("Invalid choice! Try again (1-3)");

            }
        }
    }

    // ================= LOGIN TYPE MENU =================
    public void loginMenu() {

        System.out.println("\n------------------------------");
        System.out.println("        LOGIN TYPE            ");
        System.out.println("------------------------------");
        System.out.println("1. Admin Login");
        System.out.println("2. User Login");
        System.out.println("3. Back");
        System.out.print("Enter choice: ");

        int choice;
        try {
            choice = r.nextInt();
            r.nextLine();
        } catch (Exception e) {
            System.out.println(" Invalid input! Please enter number only (1-3)");
            r.nextLine();
            loginMenu();
            return;

        }
        if (choice == 1) {
            adminLogin();
        } else if (choice == 2) {
            userLogin();
        } else {

            return;
        }
    }

    // ================= ADMIN LOGIN =================
    public void adminLogin() {

        System.out.print("Enter Admin Email: ");
        String email = r.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = r.nextLine();

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String sql = "SELECT role FROM register WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println(" Invalid Admin imformation");
                loginMenu();
                return;
            }

            if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
                System.out.println(" Access Denied! Not an Admin");
                return;
            }

            System.out.println(" Admin Login Successful");
            adminDashboard();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ================= USER LOGIN =================
    public void userLogin() {

        System.out.print("Enter User Email: ");
        String email = r.nextLine();

        System.out.print("Enter User Password: ");
        String password = r.nextLine();

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String sql = "SELECT user_id, role, status, referral_code FROM register WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.out.println(" Invalid Credentials");
                return;
            }

            String role = rs.getString("role");
            String status = rs.getString("status");
            String myCode = rs.getString("referral_code");

            if (!role.equalsIgnoreCase("USER")) {
                System.out.println(" Admin cannot login as User");
                return;
            }

            if (status.equalsIgnoreCase("BLOCKED")) {
                System.out.println(" Your account is BLOCKED by Admin");
                return;
            }

            System.out.println(" User Login Successful");
            userDashboard(myCode);

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ================= ADMIN DASHBOARD =================
    public void adminDashboard() {

        while (true) {

            System.out.println("\n==============================");
            System.out.println("        ADMIN DASHBOARD       ");
            System.out.println("==============================");
            System.out.println("1. View Users");
            System.out.println("2. Block / Manage Users");
            System.out.println("3. Approve / Reject Withdrawals");
            System.out.println("4. Set Commission Plan");
            System.out.println("5. Commission Reports");
            System.out.println("6. View Full User Tree");
            System.out.println("7. Logout");
            System.out.print("Enter choice: ");

            int choice ;
            try {
                choice = r.nextInt();
                r.nextLine();
            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter number only (1-7)");
                r.nextLine();
                continue;
            }

            if (choice == 1) {
                viewUsers();
            } else if (choice == 2) {
                manageUsers();
            } else if (choice == 4) {
               commissionPlanMenu();
            }

            else if (choice == 5) {
                commissionReports();
            }

            else if (choice == 6) {
                printUserTree(null, "");
            } else if (choice == 7) {
                System.out.println("Admin Logged Out");
                return;
            } else {
                System.out.println("Feature Coming Soon");
            }
        }
    }

    // ================= USER DASHBOARD =================
    public void userDashboard(String myCode) {

        while (true) {

            System.out.println("\n==============================");
            System.out.println("        USER DASHBOARD        ");
            System.out.println("==============================");
            System.out.println("Referral Code: " + myCode);
            System.out.println("1. View Downline");
            System.out.println("2. Check Wallet Balance");
            System.out.println("3. Request Withdrawal");
            System.out.println("4. View My Referral Tree");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int choice ;
            try {
                choice = r.nextInt();
                r.nextLine();
            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter number only (1-5)");
                r.nextLine();
                continue;
            }
            if (choice == 4) {
                printUserTree(myCode, "");
            } else if (choice == 5) {
                System.out.println("User Logged Out");
                return;
            } else {
                System.out.println("Feature Coming Soon");
            }
        }
    }

    // ================= VIEW USERS =================
    public void viewUsers() {

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String sql = "SELECT user_id, name, email, referral_code, parent_referral_code, role, status FROM register";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n----------- USER LIST -----------");

            while (rs.next()) {
                System.out.println(
                        "___________________________________________________________________________________________________________");
                System.out.println(
                        "ID: " + rs.getInt("user_id") +
                                " | Name: " + rs.getString("name") +
                                " | Email: " + rs.getString("email") +
                                " | Referral: " + rs.getString("referral_code") +
                                " | Parent: " + rs.getString("parent_referral_code") +
                                " | Role: " + rs.getString("role") +
                                " | Status: " + rs.getString("status"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ================= BLOCK / MANAGE USERS =================
    // ================= BLOCK / UNBLOCK USERS =================
    public void manageUsers() {

        while (true) {

            System.out.println("\n=========== USER MANAGEMENT ===========");
            System.out.println("1. Block User");
            System.out.println("2. Unblock User");
            System.out.println("3. View Blocked Users");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");

            int choice ;
            try {
                choice = r.nextInt();
                r.nextLine();
            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter number only (1-4)");
                r.nextLine();
                continue;
            }
            if (choice == 4)
                return;

            if (choice == 3) {
                viewBlockedUsers();
                continue;
            }

            System.out.print("Enter User ID: ");
            int userId = r.nextInt();
            r.nextLine();

            try (Connection con = DriverManager.getConnection(url, user, pass)) {

                // First check user exists and get current status
                String checkSql = "SELECT role, status FROM register WHERE user_id=?";
                PreparedStatement checkPs = con.prepareStatement(checkSql);
                checkPs.setInt(1, userId);
                ResultSet rs = checkPs.executeQuery();

                if (!rs.next()) {
                    System.out.println(" Invalid User ID");
                    continue;
                }

                String role = rs.getString("role");
                String status = rs.getString("status");

                if (role.equalsIgnoreCase("ADMIN")) {
                    System.out.println(" Admin cannot be blocked or unblocked");
                    continue;
                }

                String newStatus = "";

                if (choice == 1) { // Block
                    if (status.equalsIgnoreCase("BLOCKED")) {
                        System.out.println(" User is already BLOCKED");
                        continue;
                    }
                    newStatus = "BLOCKED";
                } else if (choice == 2) { // Unblock
                    if (status.equalsIgnoreCase("ACTIVE")) {
                        System.out.println(" User is already ACTIVE");
                        continue;
                    }
                    newStatus = "ACTIVE";
                } else {
                    System.out.println(" Invalid Option");
                    continue;
                }

                // Update status in DB
                String updateSql = "UPDATE register SET status=? WHERE user_id=?";
                PreparedStatement updatePs = con.prepareStatement(updateSql);
                updatePs.setString(1, newStatus);
                updatePs.setInt(2, userId);

                int rows = updatePs.executeUpdate();

                if (rows > 0) {
                    System.out.println(" User status updated to " + newStatus);
                } else {
                    System.out.println(" Something went wrong!");
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    // ================= VIEW BLOCKED USERS =================
    public void viewBlockedUsers() {

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String sql = "SELECT user_id, name, email, referral_code, parent_referral_code FROM register WHERE status='BLOCKED'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n------- BLOCKED USERS LIST -------");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        "____________________________________________________________________________________________");
                System.out.println(
                        "ID: " + rs.getInt("user_id") +
                                " | Name: " + rs.getString("name") +
                                " | Email: " + rs.getString("email") +
                                " | Referral: " + rs.getString("referral_code") +
                                " | Parent: " + rs.getString("parent_referral_code"));
            }

            if (!found)
                System.out.println(" No Blocked Users Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ================= REGISTER =================
    public void register() {

        String name;
        String email;
        String password;
        String referralCode;
        String parentReferralCode;

        System.out.print("Enter Name: ");
        name = r.nextLine();

        // ================= EMAIL VALIDATION =================
        while (true) {
            System.out.print("Enter Email (@mlm.com only): ");
            email = r.nextLine();
            if (!email.matches("^[a-zA-Z0-9._%+-]+@mlm\\.com$")) {
                System.out.println("? Invalid email format. Must be @mlm.com");
                continue;
            }
            break;
        }

        // ================= REFERRAL CODE VALIDATION =================
        while (true) {
            System.out.print("Create your referral code (MLM@number): ");
            referralCode = r.nextLine();
            if (!referralCode.matches("^MLM@\\d+$")) {
                System.out.println("? Invalid format. Format should be MLM@number");
                continue;
            }
            break;
        }

        // ================= PARENT REFERRAL CODE =================
        while (true) {
            System.out.print("Enter Parent Referral Code (MLM@number) or press Enter for Admin: ");
            parentReferralCode = r.nextLine().trim();

            if (parentReferralCode.isEmpty()) {
                parentReferralCode = "MLM@0"; // Admin default referral
                break;
            }

            if (!parentReferralCode.matches("^MLM@\\d+$")) {
                System.out.println("? Invalid format. Format should be MLM@number");
                continue;
            }

            // Check if parentReferralCode exists in DB
            try (Connection con = DriverManager.getConnection(url, user, pass)) {
                String sqlCheck = "SELECT referral_code FROM register WHERE referral_code=?";
                PreparedStatement psCheck = con.prepareStatement(sqlCheck);
                psCheck.setString(1, parentReferralCode);
                ResultSet rsCheck = psCheck.executeQuery();
                if (!rsCheck.next()) {
                    System.out.println("? Referral Code does not exist. Try again.");
                    continue;
                }
            } catch (Exception e) {
                System.out.println(e);
                continue;
            }
            break;
        }

        // ================= PASSWORD =================
        System.out.print("Enter Password: ");
        password = r.nextLine();

        // ================= INSERT INTO DATABASE =================
        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String sql = "INSERT INTO register (name, email, password, referral_code, parent_referral_code, role) " +
                    "VALUES (?, ?, ?, ?, ?, 'USER')";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, referralCode);
            ps.setString(5, parentReferralCode);

            ps.executeUpdate();
            System.out.println(" User Registered Successfully with Referral Code: " + referralCode);

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(" Referral code or email already exists. Try again.");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ================= HELPER: Check Referral Exists =================
    public boolean referralExists(String code) {
        if (code == null)
            return true;

        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            String sql = "SELECT referral_code FROM register WHERE referral_code=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    // ================= HELPER: Generate Referral Code =================
    public String generateReferralCode(Connection con) {

        try {
            String sql = "SELECT COUNT(*) AS total FROM register";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                int next = rs.getInt("total") + 1;
                return "MLM@" + next;
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return "MLM@999"; // fallback
    }

    // ================= USER TREE =================
    public void printUserTree(String parentCode, String prefix) {

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String sql;
            if (parentCode == null) {
                sql = "SELECT name, referral_code FROM register WHERE parent_referral_code IS NULL";
            } else {
                sql = "SELECT name, referral_code FROM register WHERE parent_referral_code=?";
            }

            PreparedStatement ps = con.prepareStatement(sql);
            if (parentCode != null)
                ps.setString(1, parentCode);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String code = rs.getString("referral_code");
                String uname = rs.getString("name");

                System.out.println(prefix + "|-- " + uname + " (" + code + ")");
                printUserTree(code, prefix + "    ");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ================= SET COMMISSION PLAN =================
    public void commissionPlanMenu() {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("        SET COMMISSION PLAN");
            System.out.println("====================================");
            System.out.println("1. Set new commission Plan");
            System.out.println("2. View Commission Plan");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = r.nextInt();
                r.nextLine();
            } catch (Exception e) {
                System.out.println(" Invalid input. Enter number only.");
                r.nextLine();
                continue;
            }

            if (choice == 1) {
                setCommissionPlan(); // update
            } else if (choice == 2) {
                viewCommissionPlan(); // view
            } else if (choice == 3) {
                return;
            } else {
                System.out.println(" Invalid choice! Try again (1-3)");
            }
        }
    }

    public void viewCommissionPlan() {

        System.out.println("\n======= CURRENT COMMISSION PLAN =======");

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String sql = "SELECT level, commission_percent FROM commission_plan ORDER BY level";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next())
             {
                found = true;
                System.out.println(
                        "Level " + rs.getInt("level") +
                                " → " + rs.getInt("commission_percent") + " %");
            }

            if (!found) {
                System.out.println(" No commission plan set yet.");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void setCommissionPlan() {

        System.out.println("\n====================================");
        System.out.println("     SET / UPDATE COMMISSION PLAN");
        System.out.println("          (MAX 4 LEVELS)");
        System.out.println("====================================");

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String upsertSql = "INSERT INTO commission_plan (level, commission_percent) " +
                    "VALUES (?, ?) " +
                    "ON DUPLICATE KEY UPDATE commission_percent=?";

            PreparedStatement ps = con.prepareStatement(upsertSql);

            for (int level = 1; level <= 4; level++) {

                int percent;

                while (true)
                 {
                    System.out.print("Enter commission % for Level " + level + ": ");

                    try {
                        percent = r.nextInt();
                        r.nextLine();

                        if (percent < 0 || percent > 100) {
                            System.out.println(" Enter valid percentage (0–100)");
                            continue;
                        }
                        break;

                    } catch (Exception e) {
                        System.out.println(" Invalid input. Enter number only.");
                        r.nextLine();
                    }
                }

                ps.setInt(1, level);
                ps.setInt(2, percent);
                ps.setInt(3, percent);
                ps.executeUpdate();
            }

            System.out.println("\n Commission Plan Saved Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    // ================= COMMISSION REPORTS =================

    public void commissionReports() 
    {

        while (true) {

            System.out.println("\n======= COMMISSION REPORTS =======");
            System.out.println("1. View All Commission History");
            System.out.println("2. View User-wise Commission");
            System.out.println("3. View Level-wise Commission ");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");

            int choice ;
            try {
                choice = r.nextInt();
                r.nextLine();
            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter number only (1-4)");
                r.nextLine();
                continue;
            }
            if (choice == 4)
                return;

            try (Connection con = DriverManager.getConnection(url, user, pass)) {

                PreparedStatement ps = null;

                if (choice == 1) {
                    // All commission transactions with from and to user
                    String sql = "SELECT c.id, r1.name AS receiver, r2.name AS fromUser, " +
                            "c.level, c.amount, t.created_at " +
                            "FROM commission c " +
                            "JOIN register r1 ON c.user_id = r1.user_id " +
                            "JOIN register r2 ON c.from_user_id = r2.user_id " +
                            "JOIN transactions t ON t.user_id = c.user_id AND t.from_user_id = c.from_user_id AND t.level = c.level AND t.transaction_type='COMMISSION' "
                            +
                            "ORDER BY t.created_at DESC";
                    ps = con.prepareStatement(sql);
                }

                else if (choice == 2) {
                    System.out.print("Enter User ID: ");
                    int uid = r.nextInt();
                    r.nextLine();

                    String sql = "SELECT r2.name AS fromUser, c.level, c.amount, t.created_at " +
                            "FROM commission c " +
                            "JOIN register r2 ON c.from_user_id = r2.user_id " +
                            "JOIN transactions t ON t.user_id = c.user_id AND t.from_user_id = c.from_user_id AND t.level = c.level AND t.transaction_type='COMMISSION' "
                            +
                            "WHERE c.user_id=? " +
                            "ORDER BY t.created_at DESC";
                    ps = con.prepareStatement(sql);
                    ps.setInt(1, uid);
                }

                else if (choice == 3) {
                    String sql = "SELECT level, SUM(amount) AS total_commission, COUNT(*) AS total_transactions " +
                            "FROM commission " +
                            "GROUP BY level " +
                            "ORDER BY level ASC";
                    ps = con.prepareStatement(sql);
                }

                else {
                    System.out.println(" Invalid option");
                    continue;
                }

                ResultSet rs = ps.executeQuery();

                System.out.println("\n-----------------------------------");
                if (choice == 3) { // Level-wise summary
                    System.out.println("Level | Total Commission | Transactions");
                    while (rs.next()) {
                        System.out.println(
                                rs.getInt("level") + " | " +
                                        rs.getDouble("total_commission") + " | " +
                                        rs.getInt("total_transactions"));
                    }
                } else { // All or User-wise
                    System.out.println("ID | Receiver | From User | Level | Amount | Date");
                    while (rs.next()) 
                    {
                        System.out.println(
                                rs.getInt(1) + " | " +
                                        rs.getString(2) + " | " +
                                        rs.getString(3) + " | " +
                                        rs.getInt(4) + " | " +
                                        rs.getDouble(5) + " | " +
                                        rs.getTimestamp(6));
                    }
                }

            } catch (Exception e)
             {
                System.out.println(e);
            }
        }
    }

    public void adminWalletAndTransactionsMenu()
     {

        while (true)
        {
            System.out.println("\n======= WALLET & TRANSACTIONS =======");
            System.out.println("1. View Specific User Wallet & Transactions");
            System.out.println("2. View All Users Wallet & Transactions ");
            System.out.println("3. Back");
            System.out.print("Enter choice: ");

            int choice ;
            try {
                choice = r.nextInt();
                r.nextLine();
            } catch (Exception e) {
                System.out.println(" Invalid input! Please enter number only (1-3)");
                r.nextLine();
                continue;
            }
            if (choice == 3)
                return;

            if (choice == 1)
                 {
                System.out.print("Enter User ID: ");
                int uid = r.nextInt();
                r.nextLine();
                view_oneuser_Tractions(uid); // User-wise
            } else if (choice == 2)
                 {
                view_alluser_transactions(); // All users
            } else {
                System.out.println(" Invalid Option, Try Again!");
            }
        }
    }

    // ================= VIEW ALL USERS WALLET & TRANSACTIONS (ADMIN)
    // =================
    public void view_alluser_transactions()
     {

        try (Connection con = DriverManager.getConnection(url, user, pass)) {

            String usersSql = "SELECT user_id, name FROM register ORDER BY user_id ASC";
            Statement st = con.createStatement();
            ResultSet rsUsers = st.executeQuery(usersSql);

            while (rsUsers.next()) 
                {
                int userId = rsUsers.getInt("user_id");
                String userName = rsUsers.getString("name");

                // -------------------- Wallet Balance --------------------
                String walletSql = "SELECT balance FROM wallet WHERE user_id=?";
                PreparedStatement walletPs = con.prepareStatement(walletSql);
                walletPs.setInt(1, userId);
                ResultSet walletRs = walletPs.executeQuery();
                double balance = 0;
                if (walletRs.next())
                    balance = walletRs.getDouble("balance");

                System.out.println("\n==========================================");
                System.out.println("User: " + userName + " (ID: " + userId + ")");
                System.out.println("Wallet Balance: " + balance);

                // -------------------- Deposits --------------------
                String depositSql = "SELECT amount, deposit_date FROM deposit WHERE user_id=? ORDER BY deposit_date DESC";

                PreparedStatement depPs = con.prepareStatement(depositSql);

                depPs.setInt(1, userId);

                ResultSet depRs = depPs.executeQuery();
                double totalDeposit = 0;

                System.out.println("\nDeposits:");
                System.out.println("Amount | Date");
                while (depRs.next()) 
                    {
                    double amt = depRs.getDouble("amount");
                    String date = depRs.getString("deposit_date");
                    totalDeposit += amt;
                    System.out.println(amt + " | " + date);
                }
                System.out.println("Total Deposits: " + totalDeposit);

                // -------------------- Withdrawals --------------------
                String withSql = "SELECT amount, status FROM withdrawal WHERE user_id=? ORDER BY id DESC";
                PreparedStatement withPs = con.prepareStatement(withSql);
                withPs.setInt(1, userId);
                ResultSet withRs = withPs.executeQuery();
                double totalWithdrawal = 0;
                System.out.println("\nWithdrawals:");
                System.out.println("Amount | Status");
                while (withRs.next())
                     {
                    double amt = withRs.getDouble("amount");
                    String status = withRs.getString("status");
                    if (status.equalsIgnoreCase("APPROVED"))
                        totalWithdrawal += amt;
                    System.out.println(amt + " | " + status);
                }
                System.out.println("Total Approved Withdrawals: " + totalWithdrawal);

                // -------------------- Commissions --------------------
                String commSql = "SELECT ch.amount, ch.level, r2.name AS fromUser, ch.created_at " +
                        "FROM commission ch " +
                        "JOIN register r2 ON ch.from_user_id = r2.user_id " +
                        "WHERE ch.user_id=? ORDER BY ch.id DESC";
                PreparedStatement commPs = con.prepareStatement(commSql);
                commPs.setInt(1, userId);
                ResultSet commRs = commPs.executeQuery();
                double totalCommission = 0;
                System.out.println("\nCommissions:");
                System.out.println("Amount | Level | From User | Date");
                while (commRs.next()) 
                    {
                    double amt = commRs.getDouble("amount");
                    int level = commRs.getInt("level");
                    String fromUser = commRs.getString("fromUser");
                    Timestamp date = commRs.getTimestamp("created_at");
                    totalCommission += amt;
                    System.out.println(amt + " | " + level + " | " + fromUser + " | " + date);
                }
                System.out.println("Total Commissions: " + totalCommission);

                // -------------------- Summary --------------------
                System.out.println("\n------- History -------");
                System.out.println("Wallet Balance: " + balance);
                System.out.println("Total Deposits: " + totalDeposit);
                System.out.println("Total Withdrawals: " + totalWithdrawal);
                System.out.println("Total Commissions: " + totalCommission);
            }

            rsUsers.close();
            st.close();

        } catch (Exception e)
         {
            System.out.println(e);
        }
    }

    // ================= VIEW MY WALLET & TRANSACTIONS (USER) =================
    public void view_oneuser_Tractions(int userId) {

        try (Connection con = DriverManager.getConnection(url, user, pass))
         {

            // -------------------- 1️⃣ Wallet Balance --------------------
            String walletSql = "SELECT balance FROM wallet WHERE user_id=?";
            PreparedStatement walletPs = con.prepareStatement(walletSql);
            walletPs.setInt(1, userId);
            ResultSet walletRs = walletPs.executeQuery();
            double balance = 0;
            if (walletRs.next())
                balance = walletRs.getDouble("balance");
            System.out.println("\n💰 Your Wallet Balance: " + balance);

            // -------------------- 2️⃣ Deposits --------------------
            String depositSql = "SELECT amount, deposit_date FROM deposit WHERE user_id=? ORDER BY deposit_date DESC";
            PreparedStatement depPs = con.prepareStatement(depositSql);
            depPs.setInt(1, userId);
            ResultSet depRs = depPs.executeQuery();
            double totalDeposit = 0;
            System.out.println("\n----------- DEPOSITS -----------");
            System.out.println("Amount | Date");
            while (depRs.next()) 
                {
                double amt = depRs.getDouble("amount");
                String date = depRs.getString("deposit_date");
                totalDeposit += amt;
                System.out.println(amt + " | " + date);
            }
            System.out.println("Total Deposits: " + totalDeposit);

            // -------------------- 3️⃣ Withdrawals --------------------
            String withSql = "SELECT amount, status FROM withdrawal WHERE user_id=? ORDER BY id DESC";
            PreparedStatement withPs = con.prepareStatement(withSql);
            withPs.setInt(1, userId);
            ResultSet withRs = withPs.executeQuery();
            double totalWithdrawal = 0;
            System.out.println("\n----------- WITHDRAWALS -----------");
            System.out.println("Amount | Status");
            while (withRs.next())
                 {
                double amt = withRs.getDouble("amount");
                String status = withRs.getString("status");
                if (status.equalsIgnoreCase("APPROVED"))
                    totalWithdrawal += amt;
                System.out.println(amt + " | " + status);
            }
            System.out.println("Total Approved Withdrawals: " + totalWithdrawal);

            // -------------------- 4️⃣ Commissions --------------------
            String commSql = "SELECT ch.amount, ch.level, r2.name AS fromUser, ch.created_at " +
                    "FROM commission ch " +
                    "JOIN register r2 ON ch.from_user_id = r2.user_id " +
                    "WHERE ch.user_id=? ORDER BY ch.id DESC";
            PreparedStatement commPs = con.prepareStatement(commSql);
            commPs.setInt(1, userId);
            ResultSet commRs = commPs.executeQuery();
            double totalCommission = 0;
            System.out.println("\n----------- COMMISSIONS -----------");
            System.out.println("Amount | Level | From User | Date");
            while (commRs.next())
                 {
                double amt = commRs.getDouble("amount");
                int level = commRs.getInt("level");
                String fromUser = commRs.getString("fromUser");
                Timestamp date = commRs.getTimestamp("created_at");
                totalCommission += amt;
                System.out.println(amt + " | " + level + " | " + fromUser + " | " + date);
            }
            System.out.println("Total Commissions: " + totalCommission);

            // -------------------- 5️⃣ Summary --------------------
            System.out.println("\n======= SUMMARY =======");
            System.out.println("Wallet Balance: " + balance);
            System.out.println("Total Deposits: " + totalDeposit);
            System.out.println("Total Withdrawals: " + totalWithdrawal);
            System.out.println("Total Commissions: " + totalCommission);

        } catch (Exception e) 
        {
            System.out.println(e);
        }
    }

}