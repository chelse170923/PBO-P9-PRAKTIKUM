package Latihan_Pewarisan_Java;

public class Soal2 {

    static class Segitiga {
        protected double alas;
        protected double tinggi;

        public Segitiga(double alas, double tinggi) {
            this.alas = alas;
            this.tinggi = tinggi;
        }
    }

    static class HitungLuas extends Segitiga {

        public HitungLuas(double alas, double tinggi) {
            super(alas, tinggi);
        }

        public double hitungLuas() {
            return 0.5 * alas * tinggi;
        }
    }

    public static void main(String[] args) {

        HitungLuas segitiga = new HitungLuas(10, 8);

        System.out.println("Menghitung Luas Segitiga");
        System.out.println("------------------------");
        System.out.println("Alas   : " + segitiga.alas);
        System.out.println("Tinggi : " + segitiga.tinggi);
        System.out.println("Luas   : " + segitiga.hitungLuas());
    }
}
