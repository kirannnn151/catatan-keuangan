package ctt.keuangan.controller;

import ctt.keuangan.model.TransaksiLaporan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ControllerLaporanKeuangan {

    private final Connection connection;

    public ControllerLaporanKeuangan(Connection connection) {
        this.connection = connection;
    }

    public List<TransaksiLaporan> getLaporanKeuangan() throws SQLException {
        List<TransaksiLaporan> laporan = new ArrayList<>();

        String query = """
            SELECT tanggal_transaksi, 
                   SUM(jumlah_pemasukan) AS total_pemasukan, 
                   SUM(jumlah_pengeluaran) AS total_pengeluaran 
            FROM (
                SELECT tanggal_transaksi, jumlah_pemasukan, 0 AS jumlah_pengeluaran 
                FROM transaksi_pemasukan
                UNION ALL
                SELECT tanggal_transaksi, 0 AS jumlah_pemasukan, jumlah_pengeluaran 
                FROM transaksi_pengeluaran
            ) AS transaksi
            GROUP BY tanggal_transaksi
            ORDER BY tanggal_transaksi ASC
        """;

        try (PreparedStatement statement = connection.prepareStatement(query); ResultSet resultSet = statement.executeQuery()) {

            double saldo = 0.0;

            while (resultSet.next()) {
                String tanggal = resultSet.getString("tanggal_transaksi");
                double pemasukan = resultSet.getDouble("total_pemasukan");
                double pengeluaran = resultSet.getDouble("total_pengeluaran");
                saldo += (pemasukan - pengeluaran);

                TransaksiLaporan transaksi = new TransaksiLaporan(tanggal, pemasukan, pengeluaran, saldo);
                laporan.add(transaksi);
            }
        }

        return laporan;
    }
}
