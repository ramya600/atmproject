package atm2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    private static final String URL = "jdbc:mysql://localhost:3306/atm_db";
    private static final String USER = "root";        // Your DB username
    private static final String PASSWORD = "pass123"; // Your DB password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static boolean validateUser(int atmNumber, int pin) {
        String sql = "SELECT * FROM accounts WHERE atm_number=? AND pin=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, atmNumber);
            stmt.setInt(2, pin);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static double getBalance(int atmNumber) {
        String sql = "SELECT balance FROM accounts WHERE atm_number=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, atmNumber);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static void updateBalance(int atmNumber, double newBalance) {
        String sql = "UPDATE accounts SET balance=? WHERE atm_number=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, newBalance);
            stmt.setInt(2, atmNumber);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void addTransaction(int atmNumber, String type, double amount) {
        String sql = "INSERT INTO transactions (atm_number, type, amount) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, atmNumber);
            stmt.setString(2, type);
            stmt.setDouble(3, amount);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<String> getTransactions(int atmNumber) {
        List<String> transactions = new ArrayList<>();
        String sql = "SELECT type, amount, transaction_date FROM transactions WHERE atm_number=? ORDER BY transaction_date DESC";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, atmNumber);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");
                Timestamp date = rs.getTimestamp("transaction_date");
                transactions.add(date + " - " + type + ": " + amount);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}
