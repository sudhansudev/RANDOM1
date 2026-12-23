class Std
{
    public Std()
    {
        System.out.println("object is created ...");
    }
    public void show()
    {
        System.out.println("in show method ...");
    }
}
public class objref1
{
    public static void main(String [] args)
    {
        new Std();
        Std obj; // reference creation (actual object is created here .)
        obj = new Std();

        
        
    }
}