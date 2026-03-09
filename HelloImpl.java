import java.rmi.*;
import java.rmi.server.*;

public class HelloImpl extends UnicastRemoteObject implements Hello
{

    public HelloImpl() throws RemoteException
    {
        super();
    }

    public String printMsg() throws RemoteException
    {
        return "Hello Client, message from Server";
    }

}
