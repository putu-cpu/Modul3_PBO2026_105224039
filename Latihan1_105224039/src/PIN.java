import java.util.Scanner; 

public class PIN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
final int PIN_BENAR = 123456;
        
        int percobaan = 0;
        final int MAKS_PERC0BAAN = 3;
        boolean loginBerhasil = false;
        
        System.out.println("simulasi login");
        System.out.println("Masukkan PIN Anda (6 digit)");
        System.out.println("Kesempatan: " + MAKS_PERC0BAAN + " kali");
        
        while (percobaan < MAKS_PERC0BAAN) {
            System.out.print("Percobaan ke-" + (percobaan + 1) + ": Masukkan PIN: ");
            int pinInput = input.nextInt();
            
        
            if (pinInput == PIN_BENAR) {
                loginBerhasil = true;
                break;
            } else {
                System.out.println("PIN salah");
                percobaan++;
                
                
                if (percobaan < MAKS_PERC0BAAN) {
                    System.out.println("Sisa percobaan: " + (MAKS_PERC0BAAN - percobaan));
                }
            }
            
            System.out.println(); 
        }
        
        
        if (loginBerhasil) {
            System.out.println("Login berhasil.");
        } else {
            System.out.println("akun diblokir");
            
        }
        
        input.close();
    }
}