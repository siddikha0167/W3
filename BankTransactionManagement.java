
import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class BankTransactionManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Enter sender account number:");
            String sender = sc.nextLine();

            System.out.println("Enter receiver account number:");
            String receiver = sc.nextLine();

            System.out.println("Enter transfer amount:");
            BigDecimal amount = sc.nextBigDecimal();

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println("Transfer amount must be greater than zero.");
                con.close();
                sc.close();
                return;
            }

            if (sender.equals(receiver)) {
                System.out.println("Sender and receiver cannot be the same.");
                con.close();
                sc.close();
                return;
            }

            con.setAutoCommit(false);

            try {
                String selectQuery =
                    "SELECT balance FROM accounts WHERE account_number=? FOR UPDATE";

                PreparedStatement ps = con.prepareStatement(selectQuery);

                ps.setString(1, sender);
                ResultSet rs1 = ps.executeQuery();

                if (!rs1.next()) {
                    throw new SQLException("Sender account does not exist.");
                }

                BigDecimal senderBalance = rs1.getBigDecimal("balance");

                ps.setString(1, receiver);
                ResultSet rs2 = ps.executeQuery();

                if (!rs2.next()) {
                    throw new SQLException("Receiver account does not exist.");
                }

                if (senderBalance.compareTo(amount) < 0) {
                    throw new SQLException("Insufficient balance.");
                }

                String debitQuery =
                    "UPDATE accounts SET balance = balance - ? WHERE account_number=? AND balance >= ?";

                PreparedStatement debit = con.prepareStatement(debitQuery);
                debit.setBigDecimal(1, amount);
                debit.setString(2, sender);
                debit.setBigDecimal(3, amount);

                int debitResult = debit.executeUpdate();

                if (debitResult != 1) {
                    throw new SQLException("Sender balance deduction failed.");
                }

                String creditQuery =
                    "UPDATE accounts SET balance = balance + ? WHERE account_number=?";

                PreparedStatement credit = con.prepareStatement(creditQuery);
                credit.setBigDecimal(1, amount);
                credit.setString(2, receiver);

                int creditResult = credit.executeUpdate();

                if (creditResult != 1) {
                    throw new SQLException("Receiver balance addition failed.");
                }

                con.commit();

                System.out.println("Money transferred successfully!");
                System.out.println("Transferred Amount: " + amount);

                debit.close();
                credit.close();
                rs1.close();
                rs2.close();
                ps.close();

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Transaction failed: " + e.getMessage());
                System.out.println("Transaction rolled back.");
            }

            con.setAutoCommit(true);
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
