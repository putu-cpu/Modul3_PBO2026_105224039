import java.util.Scanner;

public class SimulasiATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;
        double saldo = 500000; 
        double jumlah;

        do {
            
            System.out.println("\nmenu atm");
            System.out.println("1. cek saldo");
            System.out.println("2. setor tunai");
            System.out.println("3. tarik tunai");
            System.out.println("4. keluar");
            System.out.print("Pilih menu (1-4): ");
            
            pilihan = input.nextInt();

 switch (pilihan) {
      case 1: 
      System.out.println("Saldo Anda: Rp " + saldo);
      break;

      case 2: 
      System.out.print("Masukkan jumlah setor tunai: Rp ");
      jumlah = input.nextDouble();
                    
      if (jumlah > 0) {
      saldo += jumlah;
      System.out.println("Setor tunai berhasil!");
      System.out.println("Saldo sekarang: Rp " + saldo);
      } else {
      System.out.println("Jumlah setor tidak valid!");
      }
      break;

     case 3:
     System.out.print("Masukkan jumlah tarik tunai: Rp ");
     jumlah = input.nextDouble();
                    
        
     if (jumlah < 50000) {
    System.out.println("Penarikan minimal Rp 50,000!");
    } else if (jumlah > saldo) {
     System.out.println("Saldo tidak mencukupi!");
     System.out.println("Saldo Anda: Rp " + saldo);
   } else {
   saldo -= jumlah;
   System.out.println("Penarikan berhasil!");
   System.out.println("Sisa saldo: Rp " +  saldo);
   }
   break;

   case 4: 
   System.out.println("terimakasih");
 break;
   
 default:
 System.out.println("gk valid, Silakan pilih 1-4.");
            }
            
 } while (pilihan != 4); 
        
 input.close();
    }
}

