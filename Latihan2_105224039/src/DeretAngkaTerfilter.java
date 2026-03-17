public class DeretAngkaTerfilter {
    public static void main(String[] args) throws Exception {
       
        System.out.println("Masukkan deret angka terfilter  : ");
        
        for (int i = 1; i <= 50; i++) {
            
           
            if (i % 3 == 0 || i % 5 == 0) {
                continue;
            }
            
            System.out.print(i + " ");
            
            if (i % 10 == 0) {
                System.out.println();
            }
        }
       
    }
}