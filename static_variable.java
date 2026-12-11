
class Mobile
{
    static String name;

}
public class static_variable 
{
    public static void main(String [] args)
    {
        Mobile obj1 = new Mobile();
        obj1.name = "tyson";
        
        Mobile obj2 = new Mobile();
        obj2.name = "sonu";
       
        obj1.name = "monu";
        System.out.println(obj1.name);
        System.out.println(obj2.name);
    }   
}
