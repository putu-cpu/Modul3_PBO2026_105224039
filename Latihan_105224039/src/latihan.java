import java.util.Scanner; 

public class latihan {
    public static void main(String[] args) throws Exception {
        Scanner i = new Scanner (System.in); 

        System.out.print("Masukkan usia : ");
        int usia = i.nextInt(); 

        if (usia > 17 ) {
            System.out.println("Anda Layak ");
            System.out.print("Masukkan berat :");
            float bb = i.nextFloat (); 
            if (bb > 45) {
                System.out.println("boleh lanjut ");
                System.out.print("Masukkan Hemo :");
                float h = i.nextFloat ();

                if (h > 12.5) {
                    System.out.print("Mantap boleh");
                }
                } else {
                System.out.print("maaf kurang");
                }

            

        }

    i.close(); 

    }
}

