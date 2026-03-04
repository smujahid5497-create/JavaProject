package oops;

public interface Shape {

    public static final int i=34;

    public abstract  void caculateArea(int r);

}

class Circle implements Shape{
    public void caculateArea(int r){
        System.out.println("Area of Circle is "+(Math.PI*r*r));
    }

    public static void main(String[] args) {
        Shape s1=new Circle();
        s1.caculateArea(2);
    }
}
