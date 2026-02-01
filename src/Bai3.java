public class Bai3 {
    static class Product {
        private String maSP;
        private String tenSP;
        private double giaBan;

        public Product(String maSP, String tenSP, double giaBan) {
            this.maSP = maSP;
            this.tenSP = tenSP;
            setGiaBan(giaBan);
        }

        public String getMaSP() {
            return maSP;
        }

        public String getTenSP() {
            return tenSP;
        }

        public double getGiaBan() {
            return giaBan;
        }

        public void setGiaBan(double giaBan) {
            if (giaBan > 0) {
                this.giaBan = giaBan;
            } else {
                System.out.println("Gia ban khong hop le");
            }
        }

        public void hienThiThongTin() {
            System.out.println(maSP + " | " + tenSP + " | " + giaBan);
        }
    }

    public static void main(String[] args) {
        Product p = new Product("SP01", "Laptop", 20000000);

        p.hienThiThongTin();

        p.setGiaBan(-1000000);

        p.hienThiThongTin();
    }
}
