package Latihan_Pewarisan_Java;

public class Soal4 {

    static class Hewan {
        String nama;

        public void makan() {
            System.out.println(nama + " sedang makan");
        }
    }

    static class Kucing extends Hewan {

        public Kucing(String nama) {
            this.nama = nama;
        }

        public String display() {
            return nama;
        }
    }

    public static void main(String[] args) {

        Kucing kucing = new Kucing("Milo");

        System.out.println("Nama Hewan: " + kucing.display());

        kucing.makan();
    }
}
