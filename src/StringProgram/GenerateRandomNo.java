package StringProgram;

import java.util.Random;

public class GenerateRandomNo {
    public static void main(String[] args) {
        Random random=new Random();
        String OTP=" ";
        for(int i=1;i<=4;i++){
            int digit=random.nextInt(10);
            OTP+=digit;
        }
        System.out.println("Your OTP Is "+ OTP);
    }
}
