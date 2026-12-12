package Latihan_Pewarisan_Java;

public class Soal5 {

    static class Produk {
        protected String judul;
        protected String penulis;

        public Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }

        public void getInfoProduk() {
            System.out.println("Judul   : " + judul);
            System.out.println("Penulis : " + penulis);
        }
    }

    static class Komik extends Produk {

        public Komik(String judul, String penulis) {
            super(judul, penulis);
        }
    }

    static class Games extends Produk {

        public Games(String judul, String penulis) {
            super(judul, penulis);
        }
    }

    public static void main(String[] args) {

        Komik komik = new Komik("Naruto", "Masashi Kishimoto");

        Games games = new Games("Mobile Legends", "Moonton");

        System.out.println("=== INFORMASI KOMIK ===");
        komik.getInfoProduk();

        System.out.println("\n=== INFORMASI GAMES ===");
        games.getInfoProduk();
    }
}