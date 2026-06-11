public class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String jenisMinuman) {
        super(nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public String tampilkanItem() {
        return String.format("[Minuman] %-20s | Rp %10.2f | Jenis: %s", getNama(), getHarga(), jenisMinuman);
    }

    @Override
    public String toFileString() {
        return String.format("Minuman;%s;%.2f;%s", getNama(), getHarga(), jenisMinuman);
    }
}
