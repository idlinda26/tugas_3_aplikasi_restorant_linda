import java.util.Scanner;

public class Main {
    private static MenuManager menuManager = new MenuManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== SISTEM MANAJEMEN RESTORAN (TUGAS 3) =====");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Tambah Item Menu Baru");
            System.out.println("3. Buat Pesanan");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            
            try {
                int pilihan = Integer.parseInt(scanner.nextLine());
                switch (pilihan) {
                    case 1:
                        menuManager.tampilkanMenu();
                        break;
                    case 2:
                        tambahItemBaru();
                        break;
                    case 3:
                        buatPesanan();
                        break;
                    case 4:
                        running = false;
                        System.out.println("Terima kasih!");
                        break;
                    default:
                        System.out.println("Pilihan tidak tersedia.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Kesalahan: Masukkan harus berupa angka!");
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }
        }
    }

    private static void tambahItemBaru() {
        System.out.println("\n--- Tambah Item Baru ---");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.println("3. Diskon");
        System.out.print("Pilih tipe: ");
        
        try {
            int tipe = Integer.parseInt(scanner.nextLine());
            System.out.print("Nama Item: ");
            String nama = scanner.nextLine();
            
            if (tipe == 1) {
                System.out.print("Harga: ");
                double harga = Double.parseDouble(scanner.nextLine());
                System.out.print("Jenis Makanan: ");
                String jenis = scanner.nextLine();
                menuManager.tambahMenu(new Makanan(nama, harga, jenis));
            } else if (tipe == 2) {
                System.out.print("Harga: ");
                double harga = Double.parseDouble(scanner.nextLine());
                System.out.print("Jenis Minuman: ");
                String jenis = scanner.nextLine();
                menuManager.tambahMenu(new Minuman(nama, harga, jenis));
            } else if (tipe == 3) {
                System.out.print("Potongan Harga: ");
                double potongan = Double.parseDouble(scanner.nextLine());
                menuManager.tambahMenu(new Diskon(nama, potongan));
            } else {
                System.out.println("Tipe tidak valid.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Kesalahan: Input harga/potongan harus angka!");
        }
    }

    private static void buatPesanan() {
        OrderManager orderManager = new OrderManager();
        boolean ordering = true;
        
        while (ordering) {
            menuManager.tampilkanMenu();
            System.out.print("Pilih ID Menu (0 untuk selesai): ");
            try {
                int id = Integer.parseInt(scanner.nextLine());
                if (id == 0) {
                    ordering = false;
                } else {
                    MenuItem item = menuManager.getMenuItem(id - 1);
                    orderManager.tambahPesanan(item);
                    System.out.println(item.getNama() + " ditambahkan ke pesanan.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka ID yang valid!");
            } catch (IndexOutOfBoundsException e) {
                System.out.println("ID Menu tidak ditemukan!");
            }
        }
        orderManager.cetakStruk();
    }
}
