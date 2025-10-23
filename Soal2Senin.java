public class Soal2Senin {
    public static void main(String[] args) {
        String namaPelajaran[]={"Imla'"
        ,"Tadrib lughawi"
        ,"Fiqih"
        ,"Olahraga"
        ,"Tafsir"
        ,"Tauhid"};
        int jamPelajaran[]={1,2,3,4,5,6};

        System.out.println("");

        System.out.println("Daftar nama Pelajaran");
        for (int i = 0; i < namaPelajaran.length; i++) {
            System.out.println((i + 1)+". "+namaPelajaran[i]);
        }
    }
}
