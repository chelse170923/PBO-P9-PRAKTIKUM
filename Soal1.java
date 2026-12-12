package Latihan_Pewarisan_Java;
public class Soal1 {

    static class Hewan {
        protected String nama;

        public Hewan(String nama) {
            this.nama = nama;
        }

        public void tampilkan() {
            System.out.println(nama);
        }
    }

    static class HewanBerkakiDua extends Hewan {
        public HewanBerkakiDua(String nama) {
            super(nama);
        }
    }

    static class HewanBerkakiEnam extends Hewan {
        public HewanBerkakiEnam(String nama) {
            super(nama);
        }
    }

    static class HewanBerkakiEmpat extends Hewan {
        public HewanBerkakiEmpat(String nama) {
            super(nama);
        }
    }

    static class HewanBerkakiDelapan extends Hewan {
        public HewanBerkakiDelapan(String nama) {
            super(nama);
        }
    }

    public static void main(String[] args) {

        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");

        System.out.println("\nContoh hewan:");

        System.out.println("- hewan berkaki dua: kanguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
    }
}