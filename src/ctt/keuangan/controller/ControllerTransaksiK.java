
package ctt.keuangan.controller;


import ctt.keuangan.model.TransaksiPengeluaran;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ControllerTransaksiK {

    private final Connection connection;
    
    
    public ControllerTransaksiK(Connection connection) {
        this.connection = connection;
    }
    
        public Map<String, Integer> getDailyIncome() throws SQLException {
            Map<String, Integer> dailyIncome = new LinkedHashMap<>();
            String query = "SELECT tanggal_transaksi, SUM(jumlah_pengeluaran) AS total_pengeluaran FROM transaksi_pengeluaran GROUP BY tanggal_transaksi ORDER BY tanggal_transaksi";

            try (PreparedStatement stmt = connection.prepareStatement(query)) {
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    dailyIncome.put(rs.getString("tanggal_transaksi"), rs.getInt("total_pengeluaran"));
                }
            }
            return dailyIncome;
    }
    
    public List<TransaksiPengeluaran> getAllTransactions() {
        List<TransaksiPengeluaran> transactions = new ArrayList<>();
        
        try {
            String query = "SELECT * FROM transaksi_pengeluaran";
            
            try (
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
            ) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id_transaksi");
                    String tanggal = resultSet.getString("tanggal_transaksi");
                    Double jumlah = resultSet.getDouble("jumlah_pengeluaran");
                    String deskripsi = resultSet.getString("deskripsi_transaksi");
                    
                    TransaksiPengeluaran transaction = new TransaksiPengeluaran(id, tanggal, jumlah, deskripsi);
                    transactions.add(transaction);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return transactions;
    }
    
    public void addTransaction(TransaksiPengeluaran transaction) {
        try {
            String query = "INSERT INTO transaksi_pengeluaran (tanggal_transaksi, jumlah_pengeluaran, deskripsi_transaksi) VALUES (?, ?, ?)";
            
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, transaction.getTanggal_transaksi());
                statement.setDouble(2, transaction.getJumlah_pengeluaran());
                statement.setString(3, transaction.getDeskripsi_transaksi());
                
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteTransaction(int transactionId) {
        try {
            String query = "DELETE FROM transaksi_pengeluaran WHERE id_transaksi = ?";
            
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, transactionId);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean updateTransaction(TransaksiPengeluaran transaction) {
    String query = "UPDATE transaksi_pengeluaran " +
                   "SET tanggal_transaksi = ?, jumlah_pengeluaran = ?, deskripsi_transaksi = ? " +
                   "WHERE id_transaksi = ?";
    
    try (PreparedStatement statement = connection.prepareStatement(query)) {
        // Set parameter values
        statement.setString(1, transaction.getTanggal_transaksi());
        statement.setDouble(2, transaction.getJumlah_pengeluaran());
        statement.setString(3, transaction.getDeskripsi_transaksi());
        statement.setInt(4, transaction.getId_transaksi());
        
        // Execute update
        int rowsUpdated = statement.executeUpdate();
        
        // Return true if at least one row was updated
        return rowsUpdated > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    
    public TransaksiPengeluaran getTransactionById(int transactionId) throws SQLException {
        String query = "SELECT * FROM transaksi_pengeluaran WHERE id_transaksi = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, transactionId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int id = resultSet.getInt("id_transaksi");
                    String tanggal = resultSet.getString("tanggal_transaksi");
                    Double jumlah = resultSet.getDouble("jumlah_pengeluaran");
                    String deskripsi = resultSet.getString("deskripsi_transaksi");

                    return new TransaksiPengeluaran(id, tanggal, jumlah, deskripsi);
                }
            }
        }
        
        return null;
    }
    
    public List<String> getUniqueTransactionDates() throws SQLException {
        List<String> uniqueDates = new ArrayList<>();

        String query = "SELECT DISTINCT tanggal_transaksi FROM transaksi_pengeluaran";

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String date = resultSet.getString("tanggal_transaksi");
                uniqueDates.add(date);
            }
        }

        return uniqueDates;
    }
    
    public List<TransaksiPengeluaran> getTransactionsByDate(String date) throws SQLException {
        List<TransaksiPengeluaran> transactions = new ArrayList<>();

        String query = "SELECT * FROM transaksi_pengeluaran WHERE tanggal_transaksi = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, date);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id_transaksi");
                    String tanggal = resultSet.getString("tanggal_transaksi");
                    Double jumlah = resultSet.getDouble("jumlah_pengeluaran");
                    String deskripsi = resultSet.getString("deskripsi_transaksi");

                    TransaksiPengeluaran transaction = new TransaksiPengeluaran(id, tanggal, jumlah, deskripsi);
                    transactions.add(transaction);
                }
            }
        }

        return transactions;
    }
}