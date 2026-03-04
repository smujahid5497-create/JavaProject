package practiceprograms;

public class Sixth {
    //.WAP to print product of all even numbers from 1 to 10
    public static void main(String[] args) {
        int i=1;
        int product=1;
        for(i=1;i<=10;i++) {
            if (i % 2== 0) {
                product = product * i;


            }
        }
        System.out.println(product);
    }
}
