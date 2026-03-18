import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args){
        String student[] = {"Thanh", "Trung", "Hòa", "Trí"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên sinh viên muốn tìm kiếm: ");
        String name = sc.nextLine();
        boolean isExit = false;
        for (int i = 0; i < student.length; i++){
            if (student[i].equals(name)){
                System.out.println("Vị trí của học sinh " +name+" trong danh sách là: " + (i+1));
                isExit = true;
                break;
            }
        }
        if (!isExit){
            System.out.println("Không tìm thấy học sinh " + name + " trong danh sách");
        }
    }
}
