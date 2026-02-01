public class Bai4 {
    static class Employee {
        String maNV;
        String tenNV;
        double luong;

        public Employee() {
            this.maNV = "Chua co";
            this.tenNV = "Chua co";
            this.luong = 0;
        }

        public Employee(String maNV, String tenNV) {
            this.maNV = maNV;
            this.tenNV = tenNV;
            this.luong = 0;
        }

        public Employee(String maNV, String tenNV, double luong) {
            this.maNV = maNV;
            this.tenNV = tenNV;
            this.luong = luong;
        }

        public void hienThiThongTin() {
            System.out.println(maNV + " | " + tenNV + " | " + luong);
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("NV01", "Nguyen Van A");
        Employee e3 = new Employee("NV02", "Tran Thi B", 15000000);

        e1.hienThiThongTin();
        e2.hienThiThongTin();
        e3.hienThiThongTin();
    }
}
