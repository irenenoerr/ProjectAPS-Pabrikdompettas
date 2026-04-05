class Produk {
    private String idProduk;
    private String nama;
    private String deskripsi;
    private int stok;
    private int harga;
    private String kategori;

    public Produk(String idProduk, String nama, String deskripsi, int stok, int harga, String kategori) {
        this.idProduk = idProduk;
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.stok = stok;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public int getHarga() {
        return harga;
    }
    public String getId() {
        return idProduk;
    }
    public int getStok() {
        return stok;
    }
}