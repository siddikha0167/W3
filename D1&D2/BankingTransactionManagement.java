
import java.sql.*;
import java.util.Scanner;

public class BankingTransactionManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            int choice;

            do {
                System.out.println("\n1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        String accountNumber = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        if (balance < 0) {
                            System.out.println("Balance cannot be negative.");
                            break;
                        }

                        String insert = "INSERT INTO accounts(account_holder, account_number, balance) VALUES(?,?,?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);
                        ps1.setString(1, name);
                        ps1.setString(2, accountNumber);
                        ps1.setBigDecimal(3, new java.math.BigDecimal(String.valueOf(balance)));

                        ps1.executeUpdate();
                        System.out.println("Account created successfully.");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM accounts");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("account_id") + " " +
                                rs.getString("account_holder") + " " +
                                rs.getString("account_number") + " " +
                                rs.getBigDecimal("balance")
                            );
                        }
                        break;

                    case 3:
                        sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        String searchNumber = sc.nextLine();

                        String search = "SELECT * FROM accounts WHERE account_number=?";
                        PreparedStatement ps2 = con.prepareStatement(search);
                        ps2.setString(1, searchNumber);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("Account ID: " + rs2.getInt("account_id"));
                            System.out.println("Account Holder: " + rs2.getString("account_holder"));
                            System.out.println("Account Number: " + rs2.getString("account_number"));
                            System.out.println("Balance: " + rs2.getBigDecimal("balance"));
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 4:
                        sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        String depositNumber = sc.nextLine();

                        System.out.print("Enter Deposit Amount: ");
                        double deposit = sc.nextDouble();

                        if (deposit <= 0) {
                            System.out.println("Deposit amount must be greater than zero.");
                            break;
                        }

                        String depositQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number=?";
                        PreparedStatement ps3 = con.prepareStatement(depositQuery);
                        ps3.setBigDecimal(1, new java.math.BigDecimal(String.valueOf(deposit)));
                        ps3.setString(2, depositNumber);

                        int deposited = ps3.executeUpdate();

                        if (deposited > 0) {
                            System.out.println("Money deposited successfully.");
                        } else {
                            System.out.println("Account not found.");
                        }
                        break;

                    case 5:
                        sc.nextLine();

                        System.out.print("Enter Account Number: ");
                        String withdrawNumber = sc.nextLine();

                        System.out.print("Enter Withdrawal Amount: ");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= 0) {
                            System.out.println("Withdrawal amount must be greater than zero.");
                            break;
                        }

                        String withdrawQuery = "UPDATE accounts SET balance = balance - ? WHERE account_number=? AND balance >= ?";
                        PreparedStatement ps4 = con.prepareStatement(withdrawQuery);
                        java.math.BigDecimal amount = new java.math.BigDecimal(String.valueOf(withdraw));
                        ps4.setBigDecimal(1, amount);
                        ps4.setString(2, withdrawNumber);
                        ps4.setBigDecimal(3, amount);

                        int withdrawn = ps4.executeUpdate();

                        if (withdrawn > 0) {
                            System.out.println("Money withdrawn successfully.");
                        } else {
                            String check = "SELECT balance FROM accounts WHERE account_number=?";
                            PreparedStatement ps5 = con.prepareStatement(check);
                            ps5.setString(1, withdrawNumber);

                            ResultSet rs3 = ps5.executeQuery();

                            if (rs3.next()) {
                                System.out.println("Insufficient balance.");
                            } else {
                                System.out.println("Account not found.");
                            }
                        }
                        break;

                    case 6:
                        System.out.println("Exiting Banking Transaction Management.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 6);

            con.close();

        } catch (SQLException e) {
            System.out.println(e);
        }

        sc.close();
    }
}
