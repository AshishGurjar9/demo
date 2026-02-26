// public class lib {
//     import java.sql.*;
// import java.util.Scanner;
// import java.util.regex.Pattern;

// public class MLM {

//     // ================= GLOBAL VARIABLES =================
//     Scanner r = new Scanner(System.in);

//     String url = "jdbc:mysql://localhost:3306/MLM";
//     String user = "root";
//     String pass = "Ashish@123";

    
// public int getUserIdByReferralCode(String referralCode) {
//     int userId = 0; // 
//     try (Connection con = DriverManager.getConnection(url, user, pass)) {
//         String sql = "SELECT user_id FROM register WHERE referral_code = ?";
//         PreparedStatement ps = con.prepareStatement(sql);
//         ps.setString(1, referralCode);
//         ResultSet rs = ps.executeQuery();
//         if (rs.next()) {
//             userId = rs.getInt("user_id");
//         }
//     } catch (Exception e) {
//         System.out.println("Error fetching user ID: " + e.getMessage());
//     }
//     return userId;
// }


//     // ================= MAIN METHOD =================
//     public static void main(String[] args) {
//         MLM app = new MLM();
//         app.start();
//     }

//     // ================= MAIN MENU =================
//     public void start() {
//         System.out.println("\n                   .......................................");
//         System.out.println("                                Radhe Radhe               ");
//         System.out.println("                   .......................................");

//         System.out.println("________________________________________________________________________________");
//         System.out.println("        WELCOME TO THE MLM (Multi-Level Marketing) MANAGEMENT SYSTEM            ");
//         System.out.println("________________________________________________________________________________");

//         while (true) {

//             System.out.println("\n================================");
//             System.out.println("     @@ MLM MAIN MENU @@        ");
//             System.out.println("================================");
//             System.out.println("1. Login");
//             System.out.println("2. Register");
//             System.out.println("3. Exit");
//             System.out.print("Enter choice: ");

//             int choice;

//             try {
//                 choice = r.nextInt();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input! Please enter number only (1-3)");
//                 r.nextLine();
//                 continue;
//             }

//             if (choice == 1) {
//                 loginMenu();
//             } else if (choice == 2) {
//                 register();
//             } else if (choice == 3) {
//                 System.out.println("Thank you for visiting MLM System");
//                 System.out.println(" _____________________________________");
//                 System.out.println("             Radhe Radhe              ");
//                 System.out.println(" _____________________________________");

//                 System.exit(0);

//             } else {
//                 System.out.println("Invalid choice! Try again (1-3)");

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

//         int choice;
//         try {
//             choice = r.nextInt();
//             r.nextLine();
//         } catch (Exception e) {
//             System.out.println(" Invalid input! Please enter number only (1-3)");
//             r.nextLine();
//             loginMenu();
//             return;

//         }
//         if (choice == 1) {
//             adminLogin();
//         } else if (choice == 2) {
//             userLogin();
//         } else {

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
//                 System.out.println(" Invalid Admin imformation");
//                 loginMenu();
//                 return;
//             }

//             if (!rs.getString("role").equalsIgnoreCase("ADMIN")) {
//                 System.out.println(" Access Denied! Not an Admin");
//                 return;
//             }

//             System.out.println(" Admin Login Successful");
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
//                 System.out.println("  Invalid user imformation");
//                 loginMenu();
//                 return;
//             }

//             String role = rs.getString("role");
//             String status = rs.getString("status");
//             String myCode = rs.getString("referral_code");

//             if (!role.equalsIgnoreCase("USER")) {
//                 System.out.println(" Admin cannot login as User");
//                 return;
//             }

//             if (status.equalsIgnoreCase("BLOCKED")) {
//                 System.out.println(" Your account is BLOCKED by Admin");
//                 return;
//             }

//             System.out.println(" User Login Successful");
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
//             System.out.println("3. Approve / Reject Withdrawa & Deposit");
//             System.out.println("4. Set Commission Plan");
//             System.out.println("5. Commission Reports");
//             System.out.println("6. View Full User Tree");
//             System.out.println("7. View all user wallets balances");         
//             System.out.println("8. Logout");
//             System.out.print("Enter choice: ");

//             int choice ;
//             try {
//                 choice = r.nextInt();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input! Please enter number only (1-7)");
//                 r.nextLine();
//                 continue;
//             }

//             if (choice == 1) {
//                 viewUsers();
//             }
//              else if (choice == 2) {
//                 manageUsers();
//             }  
//             else if (choice == 3) {
//                withdraw_Approva();
//             }
            
//             else if (choice == 4) {
//                commission_plan();
//             }

//             else if (choice == 5) {
//                 commissionReports();
//             }

//             else if (choice == 6) {
//                 viewUserTree(null);
//             } 
//             else if (choice == 7) {
//                    view_wallet_balance();
//             } 
//             else if (choice == 8) {
//                 System.out.println("Admin Logged Out");
//                 return;
//             }
//              else {
//                 System.out.println("invalid choice! try again (1-7)");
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
//                         "___________________________________________________________________________________________________________");
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                                 " | Name: " + rs.getString("name") +
//                                 " | Email: " + rs.getString("email") +
//                                 " | Referral: " + rs.getString("referral_code") +
//                                 " | Parent: " + rs.getString("parent_referral_code") +
//                                 " | Role: " + rs.getString("role") +
//                                 " | Status: " + rs.getString("status"));
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

    
//     // ================= BLOCK / UNBLOCK USERS =================
//     public void manageUsers() {

//         while (true) {

//             System.out.println("\n=========== USER MANAGEMENT ===========");
//             System.out.println("1. Block User");
//             System.out.println("2. Unblock User");
//             System.out.println("3. View Blocked Users");
//             System.out.println("4. Back");
//             System.out.print("Enter choice: ");

//             int choice ;
//             try {
//                 choice = r.nextInt();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input! Please enter number only (1-4)");
//                 r.nextLine();
//                 continue;
//             }
//             if (choice == 4)
//                 return;

//             else if (choice == 3) {
//                 viewBlockedUsers();
//                 continue;
//             }
//             else if (choice != 1 && choice != 2){
//                 System.out.println(" Invalid choice! Please enter (1-4)");
//                 continue;
//             }

            
//             System.out.print("Enter User ID: ");
//             int userId = r.nextInt();
//             r.nextLine();

//             try (Connection con = DriverManager.getConnection(url, user, pass)) {

//                 // First check user exists and get current status
//                 String checkSql = "SELECT role, status FROM register WHERE user_id=?";
//                 PreparedStatement checkPs = con.prepareStatement(checkSql);
//                 checkPs.setInt(1, userId);
//                 ResultSet rs = checkPs.executeQuery();

//                 if (!rs.next()) {
//                     System.out.println(" Invalid User ID");
//                     continue;
//                 }

//                 String role = rs.getString("role");
//                 String status = rs.getString("status");

//                 if (role.equalsIgnoreCase("ADMIN")) {
//                     System.out.println(" Admin cannot be blocked or unblocked");
//                     continue;
//                 }

//                 String newStatus = "";

//                 if (choice == 1) { // Block
//                     if (status.equalsIgnoreCase("BLOCKED")) {
//                         System.out.println(" User is already BLOCKED");
//                         continue;
//                     }
//                     newStatus = "BLOCKED";
//                 } else if (choice == 2) { // Unblock
//                     if (status.equalsIgnoreCase("ACTIVE")) {
//                         System.out.println(" User is already ACTIVE");
//                         continue;
//                     }
//                     newStatus = "ACTIVE";
//                 } else {
//                     System.out.println(" Invalid Option");
//                     continue;
//                 } 

//                 // Update status in DB
//                 String updateSql = "UPDATE register SET status=? WHERE user_id=?";
//                 PreparedStatement updatePs = con.prepareStatement(updateSql);
//                 updatePs.setString(1, newStatus);
//                 updatePs.setInt(2, userId);

//                 int rows = updatePs.executeUpdate();

//                 if (rows > 0) {
//                     System.out.println(" User status updated to " + newStatus);
//                 } else {
//                     System.out.println(" Something went wrong!");
//                 }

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
//                         "____________________________________________________________________________________________");
//                 System.out.println(
//                         "ID: " + rs.getInt("user_id") +
//                                 " | Name: " + rs.getString("name") +
//                                 " | Email: " + rs.getString("email") +
//                                 " | Referral: " + rs.getString("referral_code") +
//                                 " | Parent: " + rs.getString("parent_referral_code"));
//             }

//             if (!found)
//                 System.out.println(" No Blocked Users Found");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     // ================= REGISTER =================
//     public void register() {

//         String name;
//         String email;
//         String password;
//         String referralCode;
//         String parentReferralCode;

//         System.out.print("Enter Name: ");
//         name = r.nextLine();

//         // ================= EMAIL VALIDATION =================
//         while (true) {
//             System.out.print("Enter Email (@mlm.com only): ");
//             email = r.nextLine();
//             if (!email.matches("^[a-zA-Z0-9._%+-]+@mlm\\.com$")) {
//                 System.out.println("? Invalid email format. Must be @mlm.com");
//                 continue;
//             }
//             break;
//         }

//         // ================= REFERRAL CODE VALIDATION =================
//         while (true) {
//             System.out.print("Create your referral code (MLM@number): ");
//             referralCode = r.nextLine();
//             if (!referralCode.matches("^MLM@\\d+$")) {
//                 System.out.println("? Invalid format. Format should be MLM@number");
//                 continue;
//             }
//             break;
//         }

//         // ================= PARENT REFERRAL CODE =================
//         while (true) {
//             System.out.print("Enter Parent Referral Code (MLM@number) or press Enter for Admin: ");
//             parentReferralCode = r.nextLine().trim();

//             if (parentReferralCode.isEmpty()) {
//                 parentReferralCode = "MLM@0"; // Admin default referral
//                 break;
//             }

//             if (!parentReferralCode.matches("^MLM@\\d+$")) {
//                 System.out.println("? Invalid format. Format should be MLM@number");
//                 continue;
//             }

//             // Check if parentReferralCode exists in DB
//             try (Connection con = DriverManager.getConnection(url, user, pass)) {
//                 String sqlCheck = "SELECT referral_code FROM register WHERE referral_code=?";
//                 PreparedStatement psCheck = con.prepareStatement(sqlCheck);
//                 psCheck.setString(1, parentReferralCode);
//                 ResultSet rsCheck = psCheck.executeQuery();
//                 if (!rsCheck.next()) {
//                     System.out.println("? Referral Code does not exist. Try again.");
//                     continue;
//                 }
//             } catch (Exception e) {
//                 System.out.println(e);
//                 continue;
//             }
//             break;
//         }

//         // ================= PASSWORD =================
//         System.out.print("Enter Password: ");
//         password = r.nextLine();

//         // ================= INSERT INTO DATABASE =================
//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "INSERT INTO register (name, email, password, referral_code, parent_referral_code, role) " +
//                     "VALUES (?, ?, ?, ?, ?, 'USER')";

//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setString(1, name);
//             ps.setString(2, email);
//             ps.setString(3, password);
//             ps.setString(4, referralCode);
//             ps.setString(5, parentReferralCode);

//             ps.executeUpdate();
//             System.out.println(" User Registered Successfully with Referral Code: " + referralCode);

//         } catch (Exception e) {
//             System.out.println(" Referral code or email already exists. Try again.");
//         }
//     }

//     // ================= HELPER: Check Referral Exists =================
//     public boolean referralExists(String code) {
//         if (code == null)
//             return true;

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

//     // ================= USER TREE =================5
//     public void viewUserTree(String myCode) {
//     System.out.println("\n========= USER TREE ========="); //  sirf yahan
//     printUserTree(myCode, "");
// }
//     public void printUserTree(String parentCode, String prefix) {
            

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {
              
//             String sql;
//             if (parentCode == null) {
//                 sql = "SELECT name, referral_code FROM register WHERE parent_referral_code IS NULL";
//             } else {
//                 sql = "SELECT name, referral_code FROM register WHERE parent_referral_code=?";
//             }

//             PreparedStatement ps = con.prepareStatement(sql);
//             if (parentCode != null)
//                 ps.setString(1, parentCode);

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
//     // ================= APPROVE / REJECT WITHDRAWALS =================
// public void withdraw_Approva() {

//     while (true) {

//         System.out.println("\n======= WITHDRAWAL & DEPOSIT REQUESTS =======");
//         System.out.println("1. View Pending Requests");
//         System.out.println("2. Approve Request");
//         System.out.println("3. Reject Request");
//         System.out.println("4. Back");
//         System.out.print("Enter choice: ");

//         int choice;
//         try {
//             choice = r.nextInt();
//             r.nextLine();
//         } catch (Exception e) {
//             System.out.println(" Invalid input! Enter number only (1-4)");
//             r.nextLine();
//             continue;
//         }

//         if (choice == 4) return;

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             if (choice == 1) { // View Pending Requests
//                 String sql = "SELECT w.id, r.name, w.amount, w.status FROM withdrawal w " +
//                              "JOIN register r ON w.user_id = r.user_id " +
//                              "WHERE w.status='PENDING'";
//                 PreparedStatement ps = con.prepareStatement(sql);
//                 ResultSet rs = ps.executeQuery();

//                 System.out.println("\nID | User | Amount | Status");
//                 boolean hasRequests = false;
//                 while (rs.next()) {
//                     hasRequests = true;
//                     System.out.println(rs.getInt("id") + " | " +
//                                        rs.getString("name") + " | " +
//                                        rs.getDouble("amount") + " | " +
//                                        rs.getString("status"));
//                 }
//                 if (!hasRequests) System.out.println("No pending withdrawal requests.");
//             }

//             else if (choice == 2 || choice == 3) { // Approve or Reject
//                 System.out.print("Enter Withdrawal ID: ");
//                 int wid = r.nextInt();
//                 r.nextLine();

//                 // Get withdrawal details
//                 String sql = "SELECT user_id, amount, status FROM withdrawal WHERE id=?";
//                 PreparedStatement ps = con.prepareStatement(sql);
//                 ps.setInt(1, wid);
//                 ResultSet rs = ps.executeQuery();

//                 if (!rs.next()) {
//                     System.out.println(" Invalid Withdrawal ID");
//                     continue;
//                 }

//                 int uid = rs.getInt("user_id");
//                 double amount = rs.getDouble("amount");
//                 String status = rs.getString("status");

//                 if (!status.equalsIgnoreCase("PENDING")) {
//                     System.out.println(" Withdrawal already " + status);
//                     continue;
//                 }

//                 String newStatus = (choice == 2) ? "APPROVED" : "REJECTED";

//                 // Update withdrawal status
//                 String updateSql = "UPDATE withdrawal SET status=? WHERE id=?";
//                 PreparedStatement updatePs = con.prepareStatement(updateSql);
//                 updatePs.setString(1, newStatus);
//                 updatePs.setInt(2, wid);
//                 updatePs.executeUpdate();

//                 // If approved, deduct from wallet and add transaction
//                 if (choice == 2) {
//                     String walletSql = "UPDATE wallet SET balance = balance - ? WHERE user_id=?";
//                     PreparedStatement walletPs = con.prepareStatement(walletSql);
//                     walletPs.setDouble(1, amount);
//                     walletPs.setInt(2, uid);
//                     walletPs.executeUpdate();

//                     String txnSql = "INSERT INTO transactions (user_id, amount, transaction_type, status) VALUES (?, ?, 'WITHDRAW', 'SUCCESS')";
//                     PreparedStatement txnPs = con.prepareStatement(txnSql);
//                     txnPs.setInt(1, uid);
//                     txnPs.setDouble(2, amount);
//                     txnPs.executeUpdate();
//                 }

//                 System.out.println(" Withdrawal ID " + wid + " " + newStatus);
//             }

//             else {
//                 System.out.println(" Invalid option! enter  (1-4)");
//             }

//         } catch (Exception e) {
//             System.out.println(e.getStackTrace());
//         }
//     }
// }


//     // ================= SET COMMISSION PLAN =================
//     public void commission_plan() {

//         while (true) {

//             System.out.println("\n====================================");
//             System.out.println("        SET COMMISSION PLAN");
//             System.out.println("====================================");
//             System.out.println("1. Set reffral commission Plan");
//             System.out.println("2. Set deposit commission Plan");
//             System.out.println("3. View Commission Plan");
//             System.out.println("4. Back");
//             System.out.print("Enter choice: ");

//             int choice;
//             try {
//                 choice = r.nextInt();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input. Enter number only.(1-3)");
//                 r.nextLine();
//                 continue;
//             }

//             if (choice == 1) {
//                 set_commission_refrral(); // update
//             } else if (choice == 2) {
//                 set_commission_deposit(); // update
//             } else if (choice == 3) {
//                 view_commission_plan(); // view
//             } else if (choice == 4) {
//                 return;
//             } else {
//                 System.out.println(" Invalid choice! Try again (1-4)");
//             }
//         }
//     }

//     public void view_commission_plan() {

//         System.out.println("\n======= CURRENT COMMISSION PLAN =======");

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String sql = "SELECT level, commission_percent FROM commission_plan ORDER BY level";
//             PreparedStatement ps = con.prepareStatement(sql);
//             ResultSet rs = ps.executeQuery();

//             boolean found = false;

//             while (rs.next())
//              {
//                 found = true;
//                 System.out.println(
//                         "Level " + rs.getInt("level") +
//                                 " = " + rs.getInt("commission_percent") + " %");
//             }

//             if (!found) {
//                 System.out.println(" No commission plan set yet.");
//             }

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }

//     public void set_commission_refrral() {

//         System.out.println("\n====================================");
//         System.out.println("     SET / UPDATE COMMISSION PLAN");
//         System.out.println("          (MAX 4 LEVELS)");
//         System.out.println("====================================");

//         try (Connection con = DriverManager.getConnection(url, user, pass)) {

//             String upsertSql = "INSERT INTO commission_plan (level, commission_percent) " +
//                     "VALUES (?, ?) " +
//                     "ON DUPLICATE KEY UPDATE commission_percent=?";

//             PreparedStatement ps = con.prepareStatement(upsertSql);

//             for (int level = 1; level <= 4; level++) {

//                 int percent;

//                 while (true)
//                  {
//                     System.out.print("Enter commission % for Level " + level + ": ");

//                     try {
//                         percent = r.nextInt();
//                         r.nextLine();

//                         if (percent < 0 || percent > 100) {
//                             System.out.println(" Enter valid percentage (0–100)");
//                             continue;
//                         }
//                         break;

//                     } catch (Exception e) {
//                         System.out.println(" Invalid input. Enter number only.");
//                         r.nextLine();
//                     }
//                 }

//                 ps.setInt(1, level);
//                 ps.setInt(2, percent);
//                 ps.setInt(3, percent);
//                 ps.executeUpdate();
//             }

//             System.out.println("\n Commission Plan Saved Successfully");

//         } catch (Exception e) {
//             System.out.println(e);
//         }
//     }
//     // ========== SET DEPOSIT COMMISSION LEVEL WISE ==========
// public void  set_commission_deposit() {

//     try (Connection con = DriverManager.getConnection(url, user, pass)) {

//         for (int level = 1; level <= 4; level++) {

//             System.out.print("Enter Deposit Commission % for Level " + level + ": ");
//             double percent;

//             try {
//                 percent = r.nextDouble();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input! Number only");
//                 r.nextLine();
//                 level--; // same level dobara pooche
//                 continue;
//             }

//             String sql =
//               "UPDATE commission_plan SET deposit_commi_percent=? WHERE level=?";

//             PreparedStatement ps = con.prepareStatement(sql);
//             ps.setDouble(1, percent);
//             ps.setInt(2, level);
//             ps.executeUpdate();
//         }

//         System.out.println(" Deposit Commission Plan Saved (Level Wise)");

//     } catch (Exception e) {
//         System.out.println(e.getStackTrace());
//     }
// }

//     // ================= COMMISSION REPORTS =================

//     public void commissionReports() 
//     {

//         while (true) {

//             System.out.println("\n======= COMMISSION REPORTS =======");
//             System.out.println("1. View All Commission History");
//             System.out.println("2. View User-wise Commission");
//             System.out.println("3. View Level-wise Commission ");
//             System.out.println("4. Back");
//             System.out.print("Enter choice: ");

//             int choice ;
//             try {
//                 choice = r.nextInt();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input! Please enter number only (1-4)");
//                 r.nextLine();
//                 continue;
//             }
//             if (choice == 4)
//                 return;

//             try (Connection con = DriverManager.getConnection(url, user, pass)) {

//                 PreparedStatement ps = null;

//                 if (choice == 1) {
//                     // All commission transactions with from and to user
//                     String sql = "SELECT c.id, r1.name AS receiver, r2.name AS fromUser, " +
//                             "c.level, c.amount, t.created_at " +
//                             "FROM commission c " +
//                             "JOIN register r1 ON c.user_id = r1.user_id " +
//                             "JOIN register r2 ON c.from_user_id = r2.user_id " +
//                             "JOIN transactions t ON t.user_id = c.user_id AND t.from_user_id = c.from_user_id AND t.level = c.level AND t.transaction_type='COMMISSION' "
//                             +
//                             "ORDER BY t.created_at DESC";
//                     ps = con.prepareStatement(sql);
//                 }

//                 else if (choice == 2) {
//                     System.out.print("Enter User ID: ");
//                     int uid = r.nextInt();
//                     r.nextLine();

//                     String sql = "SELECT r2.name AS fromUser, c.level, c.amount, t.created_at " +
//                             "FROM commission c " +
//                             "JOIN register r2 ON c.from_user_id = r2.user_id " +
//                             "JOIN transactions t ON t.user_id = c.user_id AND t.from_user_id = c.from_user_id AND t.level = c.level AND t.transaction_type='COMMISSION' "
//                             +
//                             "WHERE c.user_id=? " +
//                             "ORDER BY t.created_at DESC";
//                     ps = con.prepareStatement(sql);
//                     ps.setInt(1, uid);
//                 }

//                 else if (choice == 3) {
//                     String sql = "SELECT level, SUM(amount) AS total_commission, COUNT(*) AS total_transactions " +
//                             "FROM commission " +
//                             "GROUP BY level " +
//                             "ORDER BY level ASC";
//                     ps = con.prepareStatement(sql);
//                 }

//                 else {
//                     System.out.println(" Invalid option select (1-4)");
//                     continue;
//                 }

//                 ResultSet rs = ps.executeQuery();

//                 System.out.println("\n-----------------------------------");
//                 if (choice == 3) { // Level-wise summary
//                     System.out.println("Level | Total Commission | Transactions");
//                     while (rs.next()) {
//                         System.out.println(
//                                 rs.getInt("level") + " | " +
//                                         rs.getDouble("total_commission") + " | " +
//                                         rs.getInt("total_transactions"));
//                     }
//                 } else { // All or User-wise
//                     System.out.println("ID | Receiver | From User | Level | Amount | Date");
//                     while (rs.next()) 
//                     {
//                         System.out.println(
//                                 rs.getInt(1) + " | " +
//                                         rs.getString(2) + " | " +
//                                         rs.getString(3) + " | " +
//                                         rs.getInt(4) + " | " +
//                                         rs.getDouble(5) + " | " +
//                                         rs.getTimestamp(6));
//                     }
//                 }

//             } catch (Exception e)
//              {
//                 System.out.println(e);
//             }
//         }
//     }

//     public void view_wallet_balance()
//      {

//         while (true)
//         {
//             System.out.println("\n======= WALLET & TRANSACTIONS =======");
//             System.out.println("1. View specific user wallet & tranction");
//             System.out.println("2. View all users wallet balance ");
//             System.out.println("3. Back");
//             System.out.print("Enter choice: ");

//             int choice ;
//             try {
//                 choice = r.nextInt();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input! Please enter number only (1-3)");
//                 r.nextLine();
//                 continue;
//             }
//             if (choice == 3)
//                 return;

//             if (choice == 1)
//                  {
//                 System.out.print("Enter User ID: ");
//                 int uid = r.nextInt();
//                 r.nextLine();
//                 view_oneuser_Tractions(uid); // User-wise
//             } else if (choice == 2)
//                  {
//                 view_wallet(); // All users
//             } else {
//                 System.out.println(" Invalid option  enter (1-3)");
//             }
//         }
//     }

//     // ================= VIEW ALL USERS WALLET & TRANSACTIONS (ADMIN)
  
//     public void view_wallet() {
//     try (Connection con = DriverManager.getConnection(url, user, pass)) {

//         String sql = "SELECT r.user_id, r.name, w.balance " +
//                      "FROM register r " +
//                      "LEFT JOIN wallet w ON r.user_id = w.user_id " +
//                      "ORDER BY r.user_id ASC";

//         PreparedStatement ps = con.prepareStatement(sql);
//         ResultSet rs = ps.executeQuery();

//         System.out.println("\n========= ALL USERS WALLET =========");
//         System.out.println("ID   "+ " Name                 "+"Current Balance");

//         while (rs.next()) {
//             int id = rs.getInt("user_id");
//             String name = rs.getString("name");
//             double balance = rs.getDouble("balance");

//             System.out.println( id +"     "+ name+"                         " + balance);
//         }

//     } catch (Exception e) {
//         System.out.println(e.getStackTrace());
//     }
// }

//     // ================= VIEW MY WALLET & TRANSACTIONS (USER) =================
//     public void view_oneuser_Tractions(int userId) {

//         try (Connection con = DriverManager.getConnection(url, user, pass))
//          {

//             // -------------------- 1️ Wallet Balance --------------------
//             String walletSql = "SELECT balance FROM wallet WHERE user_id=?";
//             PreparedStatement walletPs = con.prepareStatement(walletSql);
//             walletPs.setInt(1, userId);
//             ResultSet walletRs = walletPs.executeQuery();
//             double balance = 0;
//             if (walletRs.next())
//                 balance = walletRs.getDouble("balance");
//             System.out.println("\n Your Wallet Balance: " + balance);

//             // -------------------- 2️ Deposits --------------------
//             String depositSql = "SELECT amount, deposit_date FROM deposit WHERE user_id=? ORDER BY deposit_date DESC";
//             PreparedStatement depPs = con.prepareStatement(depositSql);
//             depPs.setInt(1, userId);
//             ResultSet depRs = depPs.executeQuery();
//             double totalDeposit = 0;
//             System.out.println("\n----------- DEPOSITS -----------");
//             System.out.println("Amount | Date");
//             while (depRs.next()) 
//                 {
//                 double amt = depRs.getDouble("amount");
//                 String date = depRs.getString("deposit_date");
//                 totalDeposit += amt;
//                 System.out.println(amt + " | " + date);
//             }
//             System.out.println("Total Deposits: " + totalDeposit);

//             // -------------------- 3️ Withdrawals --------------------
//             String withSql = "SELECT amount, status FROM withdrawal WHERE user_id=? ORDER BY id DESC";
//             PreparedStatement withPs = con.prepareStatement(withSql);
//             withPs.setInt(1, userId);
//             ResultSet withRs = withPs.executeQuery();
//             double totalWithdrawal = 0;
//             System.out.println("\n----------- WITHDRAWALS -----------");
//             System.out.println("Amount | Status");
//             while (withRs.next())
//                  {
//                 double amt = withRs.getDouble("amount");
//                 String status = withRs.getString("status");
//                 if (status.equalsIgnoreCase("APPROVED"))
//                     totalWithdrawal += amt;
//                 System.out.println(amt + " | " + status);
//             }
//             System.out.println("Total Approved Withdrawals: " + totalWithdrawal);

//             // -------------------- 4️ Commissions --------------------
//             String commSql = "SELECT ch.amount, ch.level, r2.name AS fromUser, ch.created " +
//                     "FROM commission ch " +
//                     "JOIN register r2 ON ch.from_user_id = r2.user_id " +
//                     "WHERE ch.user_id=? ORDER BY ch.id DESC";
//             PreparedStatement commPs = con.prepareStatement(commSql);
//             commPs.setInt(1, userId);
//             ResultSet commRs = commPs.executeQuery();
//             double totalCommission = 0;
//             System.out.println("\n----------- COMMISSIONS -----------");
//             System.out.println("Amount | Level | From User | Date");
//             while (commRs.next())
//                  {
//                 double amt = commRs.getDouble("amount");
//                 int level = commRs.getInt("level");
//                 String fromUser = commRs.getString("fromUser");
//                 Timestamp date = commRs.getTimestamp("created_at");
//                 totalCommission += amt;
//                 System.out.println(amt + " | " + level + " | " + fromUser + " | " + date);
//             }
//             System.out.println("Total Commissions: " + totalCommission);

//             // -------------------- 5️Summary --------------------
//             System.out.println("\n======= SUMMARY =======");
//             System.out.println("Wallet Balance: " + balance);
//             System.out.println("Total Deposits: " + totalDeposit);
//             System.out.println("Total Withdrawals: " + totalWithdrawal);
//             System.out.println("Total Commissions: " + totalCommission);

//         } catch (Exception e) 
//         {
//             System.out.println(e);
//         }
//     }
//      // ================= USER DASHBOARD =================
//     public void userDashboard(String myCode) {

//         while (true) {

//             System.out.println("\n==============================");
//             System.out.println("        USER DASHBOARD        ");
//             System.out.println("==============================");
//             System.out.println("Referral Code: " + myCode);
//             System.out.println("1. View user tree");
//             System.out.println("2. Check wallet balance");
//             System.out.println("3. Request withdrawal");  
//             System.out.println("4. Request deposit");            
//             System.out.println("5. View My Referral Tree");
//             System.out.println("6. View transction History");
//             System.out.println("7. Logout");
//             System.out.print("Enter choice: ");

//             int choice ;
//             try {
//                 choice = r.nextInt();
//                 r.nextLine();
//             } catch (Exception e) {
//                 System.out.println(" Invalid input! Please enter number only (1-7)");
//                 r.nextLine();
//                 continue;
//             }
//             if (choice == 1) {

//              view_user_tree(myCode); 
//             }
//             else if (choice == 2) {

//             int userId = getUserIdByReferralCode(myCode);

//                 WalletBalance(userId);
//             }
//             else if (choice == 3) {
                
//             int userId = getUserIdByReferralCode(myCode);

//                  requestwithdraw(userId);
//             }
//              else if (choice == 4) {
                
//             int userId = getUserIdByReferralCode(myCode);

//                 requestdeposit(userId);
//             }

//             else if (choice == 5) {
//                 printUserTree(myCode, "");
//             } 
//             else if (choice == 6) {
                
//             int userId = getUserIdByReferralCode(myCode);

//                  viewTransactionHistory(userId);
//             }
//             else if (choice == 7) {
//                 System.out.println("User Logged Out");
//                 return;
//             } else {
//                 System.out.println("invalid choice! try again (1-7)");
//             }
//         }
//     }
//     public void view_user_tree(String myReferralCode) {

//     while (true) {
//         System.out.println("\n====== VIEW USER TREE ======");
//         System.out.println("1. View Downline");
//         System.out.println("2. View Upline");
//         System.out.println("3. Back");
//         System.out.print("Enter choice: ");

//         int choice;
//         try {
//             choice = r.nextInt();
//             r.nextLine();
//         } catch (Exception e) {
//             System.out.println(" Invalid input! Please enter number only (1-3)");
//             r.nextLine();
//             continue;
//         }

//         if (choice == 3)
//             return;

//         if (choice == 1) {
//             view_downline(myReferralCode);
//         } 
//         else if (choice == 2) {
//             view_upline(myReferralCode);
//         } 
//         else {
//             System.out.println(" Invalid option!");
//         }
//     }
// }

//     // ================= VIEW DOWNLINE =================

//     public void view_downline(String myReferralCode) {

//     System.out.println("\n========= MY DOWNLINE =========");

//     printReferralTree(myReferralCode, 1, "");
// }

   
// public void printReferralTree(String parentCode, int level, String prefix) {


//     try (Connection con = DriverManager.getConnection(url, user, pass)) {

//         String sql =
//           "SELECT name, referral_code FROM register " +
//           "WHERE parent_referral_code = ?";

//         PreparedStatement ps = con.prepareStatement(sql);
//         ps.setString(1, parentCode);

//         ResultSet rs = ps.executeQuery();

//         boolean hasChild = false;

//         while (rs.next()) {
//             hasChild = true;

//             String name = rs.getString("name");
//             String code = rs.getString("referral_code");

//             System.out.println(
//                 prefix + "├─ " + name + " (Level " + level + ")"
//             );

//             // recursion (child ke children)
//             printReferralTree(code, level + 1, prefix + "│   ");
//         }

//         if (!hasChild && level == 1) {
//             System.out.println("No downline found.");
//         }

//     } catch (Exception e) {
//         System.out.println(e.getMessage());
//     }
// }
 
// public void view_upline(String referralCode) {

//     System.out.println("\n========= MY UPLINE =========");
//     print_upline(referralCode, "");
// }

// public void print_upline(String referralCode, String prefix) {

//     try (Connection con = DriverManager.getConnection(url, user, pass)) {

//         String sql = "SELECT name, parent_referral_code FROM register WHERE referral_code = ?";
//         PreparedStatement ps = con.prepareStatement(sql);
//         ps.setString(1, referralCode);
//         ResultSet rs = ps.executeQuery();

//         if (rs.next()) {
//             String name = rs.getString("name");
//             String parentCode = rs.getString("parent_referral_code");

//             // Pehle parent call (UPLINE)
//             if (parentCode != null) {
//                 print_upline(parentCode, prefix + "   ");
//             }

//             //  Phir  
//             System.out.println(  "└─ " + name);
          

//         }

//     } catch (Exception e) {
//         System.out.println(e.getMessage());
//     }
// }


// public void WalletBalance(int userId) {

//     try (Connection con = DriverManager.getConnection(url, user, pass)) {

//         String sql = "SELECT balance FROM wallet WHERE user_id=?";
//         PreparedStatement ps = con.prepareStatement(sql);
//         ps.setInt(1, userId);

//         ResultSet rs = ps.executeQuery();

//         System.out.println("\n====== WALLET BALANCE ======");
//         if (rs.next()) {
//             System.out.println("Current Balance :  " + rs.getDouble("balance"));
//         } else {
//             System.out.println("Wallet not found!");
//         }

//     } catch (Exception e) {
//         System.out.println(e.getMessage());
//     }
// }
// public void viewTransactionHistory(int userId) {

//     try (Connection con = DriverManager.getConnection(url, user, pass)) {

//         String sql =
//             "SELECT transaction_id, transaction_type, amount, level, status, created_at " +
//             "FROM transactions WHERE user_id=? ORDER BY created_at DESC";

//         PreparedStatement ps = con.prepareStatement(sql);
//         ps.setInt(1, userId);

//         ResultSet rs = ps.executeQuery();

//         System.out.println("\n====== TRANSACTION HISTORY ======");
//         System.out.println("TYPE | AMOUNT | LEVEL | STATUS | DATE");

//         boolean found = false;
//         while (rs.next()) {
//             found = true;
//             System.out.println(
//                 rs.getInt(" transaction_id ") + " | " +
//                 rs.getString("transaction_type") + " | " +
//                 rs.getDouble("amount") + " | " +
//                 rs.getInt("level") + " | " +
//                 rs.getString("status") + " | " +
//                 rs.getTimestamp("created_at")
//             );
//         }

//         if (!found) {
//             System.out.println("No transactions found.");
//         }

//     } catch (Exception e) {
//         System.out.println(e.getMessage());
//     }
// }

// // ================= REQUEST WITHDRAWAL =================
// public void requestwithdraw(int userId) {

//     try (Connection con = DriverManager.getConnection(url, user, pass)) {

//         // 1. Get wallet balance
//         String walletSql = "SELECT balance FROM wallet WHERE user_id = ?";
//         PreparedStatement walletPs = con.prepareStatement(walletSql);
//         walletPs.setInt(1, userId);
//         ResultSet walletRs = walletPs.executeQuery();

//         if (!walletRs.next()) {
//             System.out.println("Wallet not found!");
//             return;
//         }

//         double balance = walletRs.getDouble("balance");

//         // 2. Get withdrawal amount
//         System.out.print("Enter amount to withdraw: ");
//         double amount = r.nextDouble();
//         r.nextLine();

//         if (amount <= 0) {
//             System.out.println(" Invalid amount!");
//             return;
//         }

//         if (amount > balance) {
//             System.out.println(" Insufficient amount! Your wallet Balance is " + balance+" Rs.");
//             return;
//         }

//         //   3. Insert request into withdrawal table
//         String insertSql = "INSERT INTO withdrawal (user_id, amount, status) values (?, ?, 'PENDING')";
//         PreparedStatement insertPs = con.prepareStatement(insertSql);
//         insertPs.setInt(1, userId);
//         insertPs.setDouble(2, amount);

//         int rows = insertPs.executeUpdate();

//         if (rows > 0) {
//             System.out.println(" Withdrawal request submitted successfully. Amount: " + amount);
//         } else {
//             System.out.println(" Failed to submit withdrawal request.");
//         }

//     } catch (Exception e) {
//         System.out.println("Error: " + e.getMessage());
//     }
// }

// public void requestdeposit(int userId) {
//     System.out.print("Enter amount to deposit: ");
//     double amount = r.nextDouble();
//     r.nextLine();

//     try (Connection con = DriverManager.getConnection(url, user, pass)) {
//         String sql = "INSERT INTO deposit(user_id, amount, deposit_date, status) VALUES (?, ?, current_date, 'PENDING')";
//         PreparedStatement ps = con.prepareStatement(sql);
//         ps.setInt(1, userId);
//         ps.setDouble(2, amount);
//         int rows = ps.executeUpdate();

//         if (rows > 0) {
//             System.out.println(" Deposit request submitted successfully.");
//         } else {
//             System.out.println(" Failed to submit deposit request.");
//         }
//     } catch (Exception e) {
//         System.out.println(e.getStackTrace());
//     }
// }




// }


// CREATE TABLE wallet (
//     wallet_id INT AUTO_INCREMENT PRIMARY KEY,
//     user_id INT UNIQUE,
//     balance DOUBLE DEFAULT 0,
//     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
//     FOREIGN KEY (user_id) REFERENCES register(user_id)
//);
