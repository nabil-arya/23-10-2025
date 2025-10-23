public class Soal3Senin {
    public static void main(String[] args) {
        String namaHewan[] = {"Kuda","Kucing","Buaya","Ular","Capybara"};
        System.out.println("Hewan yang melebihi 4 kosa kata");

        for (int i = 0; i < namaHewan.length; i++) {
            if (namaHewan[i].length() > 4 ) {
                System.out.println(namaHewan[i]);
            }
                
            
        }

    }
}
