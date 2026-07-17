package ctt.keuangan.model;


public class TransaksiPemasukan {
    private int id;
    private String tanggal_transaksi;
    private Double jumlah_pemasukan;
    private String deskripsi_transaksi;
    
    public TransaksiPemasukan(
        int id,
        String tanggal_transaksi,
        Double jumlah_pemasukan,
        String deskripsi_transaksi
    ) {
        this.id = id;
        this.tanggal_transaksi = tanggal_transaksi;
        this.jumlah_pemasukan = jumlah_pemasukan;
        this.deskripsi_transaksi = deskripsi_transaksi;
    }
    
    public int getId_transaksi() {
        return this.id;
    }

    public void setId_transaksi(int id_transaksi) {
        this.id = id_transaksi;
    }

    public String getTanggal_transaksi() {
        return tanggal_transaksi;
    }

    public void setTanggal_transaksi(String tanggal_transaksi) {
        this.tanggal_transaksi = tanggal_transaksi;
    }

    public Double getJumlah_pemasukan() {
        return jumlah_pemasukan;
    }

    public void setJumlah_pemasukan(Double jumlah_pengeluaran) {
        this.jumlah_pemasukan = jumlah_pengeluaran;
    }

    public String getDeskripsi_transaksi() {
        return deskripsi_transaksi;
    }

    public void setDeskripsi_transaksi(String deskripsi_transaksi) {
        this.deskripsi_transaksi = deskripsi_transaksi;
    }

    @Override
    public String toString() {
        return "TransaksiPengeluaran{" +
                "id=" + id +
                ", tanggal_transaksi=" + tanggal_transaksi +
                ", jumlah_pemasukan=" + jumlah_pemasukan +
                ", deskripsi_transaksi='" + deskripsi_transaksi + '\'' +
                '}';
    }
}