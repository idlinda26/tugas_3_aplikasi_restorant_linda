import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MenuManager {
    private List<MenuItem> daftarMenu;
    private final String FILE_NAME = "menu.txt";

    public MenuManager() {
        daftarMenu = new ArrayList<>();
        muatMenuDariFile();
        if (daftarMenu.isEmpty()) {
            initMenuAwal();
            simpanMenuKeFile();
        }
    }

    private void initMenuAwal() {
        daftarMenu.add(new Makanan("Nasi Goreng", 25000, "Berat"));
        daftarMenu.add(new Makanan("Mie Ayam", 20000, "Berat"));
        daftarMenu.add(new Minuman("Es Teh", 5000, "Dingin"));
        daftarMenu.add(new Minuman("Kopi Hitam", 10000, "Panas"));
        daftarMenu.add(new Diskon("Promo Hemat", 5000));
    }

    public void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN (TUGAS 3) ===");
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.printf("%d. %s\n", (i + 1), daftarMenu.get(i).tampilkanItem());
        }
    }

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
        simpanMenuKeFile();
    }

    public MenuItem getMenuItem(int index) throws IndexOutOfBoundsException {
        return daftarMenu.get(index);
    }

    public int getJumlahMenu() { return daftarMenu.size(); }

    public void simpanMenuKeFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (MenuItem item : daftarMenu) {
                out.println(item.toFileString());
            }
        } catch (IOException e) {
            System.err.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    private void muatMenuDariFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 4) continue;
                
                String tipe = parts[0];
                String nama = parts[1];
                double harga = Double.parseDouble(parts[2]);
                String extra = parts[3];

                switch (tipe) {
                    case "Makanan":
                        daftarMenu.add(new Makanan(nama, harga, extra));
                        break;
                    case "Minuman":
                        daftarMenu.add(new Minuman(nama, harga, extra));
                        break;
                    case "Diskon":
                        daftarMenu.add(new Diskon(nama, Double.parseDouble(extra)));
                        break;
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Gagal memuat menu: " + e.getMessage());
        }
    }
}
