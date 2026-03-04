package oops;

public class Master {
    public static void main(String[] args) {
        Student std = new Student();
        std.StudentId = 434;
        std.StudentName = "Mujahid";
        std.StudentDetails = "Pune";
        std.Study();
        std.StudentInformation();

        Student stde = new Student(712, "Mijj", "Mumbai") ;
            stde.Study();
            stde.StudentInformation();


//        std.StudentId=434;
//        std.StudentName="Mujahid";
//        std.StudentDetails="Pune";


//        Student std3=new Student(12);
//        std.StudentId=434;
//        std.StudentName="Mujahid";
//        std.StudentDetails="Pune";
//        std.Study();
//        std.StudentInformation();
    }
}

