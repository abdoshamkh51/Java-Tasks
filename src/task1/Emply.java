package task1;

public class Emply {
    private static  int number = 0;

    public void counter(String name){
        System.out.println(name + " counter");
        number++;
    }


    public void  showCounter(){
        System.out.println(" counter"+ number);

    }
}
