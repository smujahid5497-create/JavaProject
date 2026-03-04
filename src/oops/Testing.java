package oops;

public class Testing {
    public static void main(String[] args) {
//        int n=12;
//
//        if(n>0){
//            System.out.println("Yes it is");
//        }
//        else{
//            System.out.println("No ");
//        }
//        int marks=91;
//        if(marks>90){
//            System.out.println("Grade A");
//        } else if (marks>80 && marks<=90) {
//            System.out.println("Grade B");
//
//        }
//        else if(marks>70 && marks<=80){
//            System.out.println("Grade C");
//        }
//        else if(marks>50 && marks<=70){
//            System.out.println("Garde D");
//        }
//        else{
//            System.out.println("Fail");
//        }

//        int num=141;
//
//            if(num%2==0){
//                System.out.println("Number is odd");
//            }
//            else{
//                System.out.println("even");
//        }
        int day=1;
        String dayname;

        switch (day){
            case 0:
                dayname = "Monday";
                break;

            case 1:
                dayname=" Tuesday";
                break;

            case 2:
                dayname="Wednesday";
                break;
             default:
                 dayname="Invalid day";

        }
        System.out.println(dayname);


  }




}
