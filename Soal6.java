package Latihan_Pewarisan_Java;

public class Soal6 {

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
        private int jumlahHalaman;

        public Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        @Override
        public void getInfoProduk() {
            super.getInfoProduk();
            System.out.println("Jumlah Halaman : " + jumlahHalaman);
        }
    }

    static class Games extends Produk {
        private double waktuMain;

        public Games(double waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        @Override
        public void getInfoProduk() {
            super.getInfoProduk();
            System.out.println("Waktu Main : " + waktuMain + " jam");
        }
    }

    public static void main(String[] args) {

        Komik komik = new Komik(120, "One Piece", "Eiichiro Oda");

        Games games = new Games(3.5, "Mobile Legends", "Moonton");

        System.out.println("=== INFORMASI KOMIK ===");
        komik.getInfoProduk();

        System.out.println("\n=== INFORMASI GAMES ===");
        games.getInfoProduk();
    }
}
