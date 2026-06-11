public class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String jenisMakanan) {
        super(nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public String tampilkanItem() {
        return String.format("[Makanan] %-20s | Rp %10.2f | Jenis: %s", getNama(), getHarga(), jenisMakanan);
    }

    @Override
    public String toFileString() {
        return String.format("Makanan;%s;%.2f;%s", getNama(), getHarga(), jenisMakanan);
    }
}
