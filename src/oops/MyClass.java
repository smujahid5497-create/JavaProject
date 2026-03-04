package oops;

abstract public class MyClass {

    public void cal(){
        System.out.println("calculating results");
    }
    abstract public void launchRocket();



    }
  class Start{
    public static void main(String[] args) {
        MyClass obj=new MyChild();
        obj.launchRocket();
        obj.cal();
    }


}
