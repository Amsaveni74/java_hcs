import java.rmi.*;

public class Server
{
    public static void main(String args[])
    {
        try
        {
            HelloImpl obj = new HelloImpl();
            Naming.rebind("HelloService", obj);
            System.out.println("Server Ready");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}