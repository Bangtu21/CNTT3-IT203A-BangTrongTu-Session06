package BTVN;

class Student{
    String studentId;
    String studentName;
    int yearBirth;
    double score;

    public Student(String studentId, String studentName, int yearBirth, double score) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.yearBirth = yearBirth;
        this.score = score;
    }

    public void displayInfor() {
        System.out.println("Mã SV: " + studentId);
        System.out.println("Họ tên: " + studentName);
        System.out.println("Năm sinh: " + yearBirth);
        System.out.println("Điểm TB: " + score);
        System.out.println("--------------------");
    }
}

public class Ex01 {

    public static void main(String[] args) {
        Student sv1 = new Student("SV001", "Bàng Trọng Tú", 2005, 8.5);
        Student sv2 = new Student("SV002", "Hoàng Anh Văn", 2004, 7.8);

        sv1.displayInfor();
        sv2.displayInfor();
    }
}
