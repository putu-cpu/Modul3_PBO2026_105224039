import java.util.Scanner;

public class Kelulusan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
        System.out.print("Masukkan nilai ujian akhir: ");
        double nilai = input.nextDouble();
        
    
        System.out.print("Masukkan persentase absensi : ");
        double absensi = input.nextDouble();
        
        String status = (nilai >= 75 && absensi > 80) ? "Lulus" : "Tidak Lulus";
        
        System.out.println("Nilai Ujian: " + nilai);
        System.out.println("Absensi: " + absensi + "%");
        System.out.println("Status: " + status);
        
        input.close();
    }
} 