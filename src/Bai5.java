public class Bai5 {
    static class Book {
        String maSach;
        String tenSach;
        String tacGia;
        double gia;

        public Book(String maSach, String tenSach, String tacGia, double gia) {
            this.maSach = maSach;
            this.tenSach = tenSach;
            this.tacGia = tacGia;
            this.gia = gia;
        }

        public void hienThiThongTin() {
            System.out.println(maSach + " | " + tenSach + " | " + tacGia + " | " + gia);
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book("S01", "Lap trinh Java", "Nguyen Van A", 120000);
        Book b2 = new Book("S02", "OOP Can Ban", "Tran Thi B", 95000);

        b1.hienThiThongTin();
        b2.hienThiThongTin();
    }
}
