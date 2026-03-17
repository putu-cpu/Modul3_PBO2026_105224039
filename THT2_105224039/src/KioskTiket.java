import java.util.Scanner;

public class KioskTiket {
    
    int stokVIP = 5;
    int stokFestival = 25;
    int stokTribune = 35;
    
    int hargaVIP = 1500000;
    int hargaFestival = 800000;
    int hargaTribune = 500000;
    
    Scanner input = new Scanner(System.in);
    
    // jalankan program
    void jalankan() {
    boolean mesinHidup = true;
        
    while (mesinHidup) {
    tampilkanMenu();
            
    System.out.print("Pilih menu (1-4): ");
    int pilihan = input.nextInt();
            
    if (pilihan == 1) {
    beliVIP(); 
    } else if (pilihan == 2) {
    beliFestival();
    } else if (pilihan == 3) {
    beliTribune();
    } else if (pilihan == 4) {
    System.out.println("\nMesin dimatikan, Terima kasih!");
    mesinHidup = false;
    } else {
    System.out.println("\nPilihan tidak valid! Silakan pilih 1-4.");
            }
        }
    }
    
    // menampilkan menu
    void tampilkanMenu() {
        System.out.println("   UNIVERSITAS PERTAMINA SOUNDFEST");
        System.out.println("===================================");
        System.out.println("Sisa Stok Tiket:");
        System.out.println("1. VIP     = " + stokVIP + " tiket (Min 18 tahun) - Rp " + hargaVIP);
        System.out.println("2. Festival = " + stokFestival + " tiket (Min 15 tahun) - Rp " + hargaFestival);
        System.out.println("3. Tribune  = " + stokTribune + " tiket (Semua usia) - Rp " + hargaTribune);
        System.out.println("4. Matikan Mesin");
        System.out.println("===================================");
    }
    
    // VIP
    void beliVIP() {
        System.out.println("\n=== VIP ===");
        
        //stock
        if (stokVIP == 0) {
        System.out.println("Maaf, stok VIP sudah habis!");
        return;
        }
        
        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();
        
        // Validasi jumlah
        if (jumlah <= 0) {
        System.out.println("Jumlah tiket harus lebih dari 0");
        return;
        }
        
        // Cek stock cukup
        if (jumlah > stokVIP) {
        System.out.println("Stok tidak cukup, Stok VIP hanya " + stokVIP + " tiket.");
        return;
        }
        
        // Proses pembelian
        prosesPembelian("VIP", hargaVIP, 18, jumlah);
    }
    
    // tiket Festival
    void beliFestival() {
    System.out.println("\n=== Festival ===");
        
        if (stokFestival == 0) {
        System.out.println("Maaf, stok Festival sudah habis!");
        return;
        }
        
        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();
        
        if (jumlah <= 0) {
        System.out.println("Jumlah tiket harus lebih dari 0!");
        return;
        }
        
        if (jumlah > stokFestival) {
        System.out.println("Stok tidak cukup! Stok Festival hanya " + stokFestival + " tiket.");
        return;
        }
        
        prosesPembelian("Festival", hargaFestival, 15, jumlah);
    }
    
    // tiket Tribune
    void beliTribune() {
        System.out.println("\n=== Tribune ===");
        
        if (stokTribune == 0) {
        System.out.println("Maaf, stok Tribune sudah habis!");
        return;
        }
        
        System.out.print("Masukkan jumlah tiket: ");
        int jumlah = input.nextInt();
        
        if (jumlah <= 0) {
        System.out.println("Jumlah tiket harus lebih dari 0!");
        return;
        }
        
        if (jumlah > stokTribune) {
        System.out.println("Stok tidak cukup! Stok Tribune hanya " + stokTribune + " tiket.");
        return;
        }
        
        prosesPembelian("Tribune", hargaTribune, 0, jumlah);
    }
    

    void prosesPembelian(String namaTiket, int harga, int batasUsia, int jumlah) {
        int tiketBerhasil = 0;
        int totalHarga = 0;
        
    for (int i = 1; i <= jumlah; i++) {
    System.out.println("\n--- Tiket ke-" + i + " ---");
    System.out.print("Masukkan usia (atau -1 untuk batal): ");
    int usia = input.nextInt();
            
    // Cek batal darurat
    if (usia == -1) {
    System.out.println("Transaksi DIBATALKAN!");
    return;
    }
            
    // Validasi usia logis (loop sampai benar)
    while (usia < 1 || usia > 120) {
    System.out.println("Usia tidak logis! Usia harus antara 1-120 tahun.");
    System.out.print("Masukkan usia yang benar: ");
    usia = input.nextInt();
                
    if (usia == -1) {
    System.out.println("Transaksi DIBATALKAN!");
    return;
     }
 }
            
    // Cek syarat usia (kecuali Tribune yang batasUsia = 0)
    if (batasUsia > 0 && usia < batasUsia) {
     System.out.println("Tiket ke-" + i + " gagal Usia " + usia + " tahun belum mencukupi");
    System.out.println("Syarat minimal " + batasUsia + " tahun.");
    System.out.println("Lanjut ke tiket berikutnya...");
     } else {
     System.out.println("Tiket ke-" + i + " berhasil");
    tiketBerhasil++;
    totalHarga = totalHarga + harga;
            }
        }
        
    // Kurangi stok sesuai tiket yang berhasil
    if (namaTiket.equals("VIP")) {
    stokVIP = stokVIP - tiketBerhasil;
    } else if (namaTiket.equals("Festival")) {
    stokFestival = stokFestival - tiketBerhasil;
    } else if (namaTiket.equals("Tribune")) {
    stokTribune = stokTribune - tiketBerhasil;
    }
        
    // Tampilkan nota
    tampilkanNota(namaTiket, tiketBerhasil, totalHarga);
    }
    
    // Method untuk tampilkan nota
    void tampilkanNota(String namaTiket, int jumlahBerhasil, int total) {

        System.out.println("            NOTA PEMBELIAN");
        System.out.println("===================================");
        System.out.println("Kategori Tiket : " + namaTiket);
        System.out.println("Tiket Berhasil : " + jumlahBerhasil + " tiket");
        System.out.println("Total Harga    : Rp " + total);
        System.out.println("===================================");
        
    // Tampilkan sisa stok
    if (namaTiket.equals("VIP")) {
    System.out.println("Sisa stok VIP: " + stokVIP);
    } else if (namaTiket.equals("Festival")) {
     System.out.println("Sisa stok Festival: " + stokFestival);
    } else if (namaTiket.equals("Tribune")) {
    System.out.println("Sisa stok Tribune: " + stokTribune);
    }
    System.out.println("===================================");
    }
    
    // Method main
    public static void main(String[] args) {
    
    KioskTiket kiosk = new KioskTiket();
    
    kiosk.jalankan();
    }
}