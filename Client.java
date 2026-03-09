import java.rmi.*;

public class Client
{
    public static void main(String args[])
    {
        try
        {
            Hello obj = (Hello) Naming.lookup("rmi://localhost/HelloService");
            System.out.println(obj.printMsg());
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}