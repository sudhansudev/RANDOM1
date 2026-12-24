interface Photo
{
    void takePhoto();
}

interface gps
{
    void showLocation();

}

class Random1 implements Photo,gps 
{
    public void takePhoto()
    {
        System.out.println("picture initializing  ...");
    }
    public void showLocation()
    {
        System.out.println("X - 129.0 , Y - 200.13 , Z - 12.44 ...");
    }
}

public class m1 
{
    public static void main(String [] agrs)
    {
        int k;
        Random1 r = new Random1();
        r.takePhoto();
        r.showLocation();
    }
}