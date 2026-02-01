public class Bai1 {
    static class Student {
        String maSV;
        String hoTen;
        int namSinh;
        double diemTrungBinh;

        public Student(String maSV, String hoTen, int namSinh, double diemTrungBinh) {
            this.maSV = maSV;
            this.hoTen = hoTen;
            this.namSinh = namSinh;
            this.diemTrungBinh = diemTrungBinh;
        }

        public void hienThiThongTin() {
            System.out.println(maSV + " | " + hoTen + " | " + namSinh + " | " + diemTrungBinh);
        }
    }

    public static void main(String[] args) {
        Student sv1 = new Student("SV001", "Nguyen Van A", 2002, 8.5);
        Student sv2 = new Student("SV002", "Tran Thi B", 2003, 7.8);
        Student sv3 = new Student("SV003", "Le Van C", 2001, 9.0);

        Student[] ds = {sv1, sv2, sv3};

        for (int i = 0; i < ds.length - 1; i++) {
            for (int j = i + 1; j < ds.length; j++) {
                if (ds[i].diemTrungBinh > ds[j].diemTrungBinh) {
                    Student temp = ds[i];
                    ds[i] = ds[j];
                    ds[j] = temp;
                }
            }
        }

        for (Student sv : ds) {
            sv.hienThiThongTin();
        }
    }
}
