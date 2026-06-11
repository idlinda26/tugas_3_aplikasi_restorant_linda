public class Diskon extends MenuItem {
    private double potongan;

    public Diskon(String nama, double potongan) {
        super(nama, 0, "Diskon"); // Harga 0 karena ini item diskon
        this.potongan = potongan;
    }

    public double getPotongan() { return potongan; }

    @Override
    public String tampilkanItem() {
        return String.format("[Diskon]  %-20s | Potongan: Rp %10.2f", getNama(), potongan);
    }

    @Override
    public String toFileString() {
        return String.format("Diskon;%s;%.2f;%.2f", getNama(), 0.0, potongan);
    }
}
