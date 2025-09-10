public class Differences {
    //run once when class is loaded
    static{
        System.out.println("static block executed");
    }
    //init block runs every time object is created,before constructor
    {
        System.out.println("init block executed");
    }
    
    Differences(){
        System.out.println("constructor executed");
    }
    public static void main(String[] args) {
        System.out.println("main method started");
        
        //create fist object
        Differences obj1=new Differences();



    }
}
