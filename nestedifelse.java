public class nestedifelse 
{
    public static void main(String[] agrs)
    {
        int age = 20;
        if(age < 18)
        {
            if(age > 10)
                System.out.println("student is minor .");
            else
            {
                System.out.println("student is not minor .");
            }
        }
        else
        {
            if(age >= 24)
            {
                System.out.println("student is eligible for the vote .");
            }
            else
            {
                System.out.println("student is not eligible for the vote .");
            }
        }
    }   
}
