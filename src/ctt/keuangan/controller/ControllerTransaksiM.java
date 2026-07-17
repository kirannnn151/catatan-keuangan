
package ctt.keuangan.controller;


import ctt.keuangan.model.TransaksiPemasukan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

public class ControllerTransaksiM {

    private final Connection connection;
    
    public ControllerTransaksiM(Connection connection) {
        this.connection = connection;
    }
    
        public Map<String, Integer> getDailyIncome() throws SQLException {
            Map<String, Integer> dailyIncome = new LinkedHashMap<>();
            String query = "SELECT tanggal_transaksi, SUM(jumlah_pemasukan) AS total_pemasukan FROM transaksi_pemasukan GROUP BY tanggal_transaksi ORDER BY tanggal_transaksi";

            try (PreparedStatement stmt = connection.prepareStatement(query)) {
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    dailyIncome.put(rs.getString("tanggal_transaksi"), rs.getInt("total_pemasukan"));
                }
            }
            return dailyIncome;
    }
    
    public List<TransaksiPemasukan> getAllTransactions() {
        List<TransaksiPemasukan> transactions = new ArrayList<>();
        
        try {
            String query = "SELECT * FROM transaksi_pemasukan";
            
            try (
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
            ) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id_transaksi");
                    String tanggal = resultSet.getString("tanggal_transaksi");
                    Double jumlah = resultSet.getDouble("jumlah_pemasukan");
                    String deskripsi = resultSet.getString("deskripsi_transaksi");
                    
                    TransaksiPemasukan transaction = new TransaksiPemasukan(id, tanggal, jumlah, deskripsi);
                    transactions.add(transaction);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return transactions;
    }
    
    public void addTransaction(TransaksiPemasukan transaction) {
        try {
            String query = "INSERT INTO transaksi_pemasukan (tanggal_transaksi, jumlah_pemasukan, deskripsi_transaksi) VALUES (?, ?, ?)";
            
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, transaction.getTanggal_transaksi());
                statement.setDouble(2, transaction.getJumlah_pemasukan());
                statement.setString(3, transaction.getDeskripsi_transaksi());
                
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteTransaction(int transactionId) {
        try {
            String query = "DELETE FROM transaksi_pemasukan WHERE id_transaksi = ?";
            
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, transactionId);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public TransaksiPemasukan getTransactionById(int transactionId) throws SQLException {
        String query = "SELECT * FROM transaksi_pemasukan WHERE id_transaksi = ?";
        
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, transactionId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int id = resultSet.getInt("id_transaksi");
                    String tanggal = resultSet.getString("tanggal_transaksi");
                    Double jumlah = resultSet.getDouble("jumlah_pemasukan");
                    String deskripsi = resultSet.getString("deskripsi_transaksi");

                    return new TransaksiPemasukan(id, tanggal, jumlah, deskripsi);
                }
            }
        }
        
        return null;
    }
    
    public List<String> getUniqueTransactionDates() throws SQLException {
        List<String> uniqueDates = new ArrayList<>();

        String query = "SELECT DISTINCT tanggal_transaksi FROM transaksi_pemasukan";

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String date = resultSet.getString("tanggal_transaksi");
                uniqueDates.add(date);
            }
        }

        return uniqueDates;
    }
    
    public List<TransaksiPemasukan> getTransactionsByDate(String date) throws SQLException {
        List<TransaksiPemasukan> transactions = new ArrayList<>();

        String query = "SELECT * FROM transaksi_pemasukan WHERE tanggal_transaksi = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, date);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int id = resultSet.getInt("id_transaksi");
                    String tanggal = resultSet.getString("tanggal_transaksi");
                    Double jumlah = resultSet.getDouble("jumlah_pemasukan");
                    String deskripsi = resultSet.getString("deskripsi_transaksi");

                    TransaksiPemasukan transaction = new TransaksiPemasukan(id, tanggal, jumlah, deskripsi);
                    transactions.add(transaction);
                }
            }
        }

        return transactions;
    }
}