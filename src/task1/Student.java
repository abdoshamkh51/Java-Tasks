package task1;

import java.util.Scanner;

class Student extends Basic  {
    public Student(){
        super("noor");
        System.out.println("Enter Student ID");
    }
    public Student(String name){
        super("abdo",4);
        System.out.println("Enter Student name "+name);
    }


//    @Override
//    void print(){
//        super.print1("noor");
//        System.out.println("jkerhlvfjkvr");
//
//
//    }
//
//@Override
//    public void print2(String name ,int id){
//        System.out.println( "  name is" + name);
//
//        System.out.println( "  id is" +  id);
//    }
}
