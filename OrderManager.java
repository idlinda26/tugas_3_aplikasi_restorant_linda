import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private List<MenuItem> pesanan;
    private final String STRUK_FILE = "struk.txt";

    public OrderManager() {
        pesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        pesanan.add(item);
    }

    public void cetakStruk() {
        if (pesanan.isEmpty()) return;

        double total = 0;
        double totalDiskon = 0;
        
        StringBuilder struk = new StringBuilder();
        struk.append("\n========================================\n");
        struk.append("           STRUK PEMBAYARAN             \n");
        struk.append("========================================\n");

        for (MenuItem item : pesanan) {
            struk.append(item.tampilkanItem()).append("\n");
            if (item instanceof Diskon) {
                totalDiskon += ((Diskon) item).getPotongan();
            } else {
                total += item.getHarga();
            }
        }

        double totalAkhir = total - totalDiskon;
        if (totalAkhir < 0) totalAkhir = 0;

        struk.append("----------------------------------------\n");
        struk.append(String.format("Subtotal     : Rp %10.2f\n", total));
        struk.append(String.format("Total Diskon : Rp %10.2f\n", totalDiskon));
        struk.append(String.format("TOTAL AKHIR  : Rp %10.2f\n", totalAkhir));
        struk.append("========================================\n");

        System.out.print(struk.toString());
        simpanStrukKeFile(struk.toString());
    }

    private void simpanStrukKeFile(String kontenStruk) {
        try (PrintWriter out = new PrintWriter(new FileWriter(STRUK_FILE))) {
            out.print(kontenStruk);
            System.out.println("Struk telah disimpan ke " + STRUK_FILE);
        } catch (IOException e) {
            System.err.println("Gagal menyimpan struk: " + e.getMessage());
        }
    }
}
