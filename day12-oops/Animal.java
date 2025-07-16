import java.util.*;

    class Animal1{
        void eat(){
            System.out.println("eats");
        }
        void breathe(){
            System.out.println("breathe");
        }
       
    }
    //derives class
    class Fish extends Animal1{
        int fins;
        void swim(){
            System.out.println("swims in water");
        }
    }
    public class Animal{
        public static void main(String args[]){
            Fish shark = new Fish();
            shark.eat();
        }
    
    
    }
    
   
    

