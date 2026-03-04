package practiceprograms;

public class Practice10 {
    public static void main(String[] args) {
        //WAP to count all numbers present between 1 to 30 which are divisible by 5
        int count=0;
        int num=5;
        for(int i=1;i<=30;i++){
            if(i%num==0){
                count++;

            }
        }
        System.out.println(count);
    }
}
