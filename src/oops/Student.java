package oops;

public class Student {

    int StudentId;
    String StudentName;
    String StudentDetails;

    public Student(){
        this(96,"Yes","ghjhjk");
        System.out.println("Creating object");

    }
    public void Study(){
        System.out.println("StudentId is "+StudentId);
        System.out.println(this.StudentDetails);
    }
    public void StudentInformation(){
        System.out.println("StudentId is "+StudentId);
        System.out.println("StudentName is "+StudentName);
        System.out.println("StudentDetails is "+StudentDetails);
    }
    public Student(int st){
        System.out.println("Parameterized Constructor :(int)");

    }
    public  Student(int i, String n, String c){
         StudentId= i;
         StudentName= n;
         StudentDetails= c;
    }
    public void Study(float f){

    }
}
