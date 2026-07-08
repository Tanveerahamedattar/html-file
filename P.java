public abstract  class SmartDevice
{
 void deviceName ()
{
System.out.println("Samsung A31");
}
 void  powerStatus()
{
System.out.println("dead");
}
abstract void performAction();
}


public class SmartLight extends SmartDevice
{

@Override
public void performAction(String device)
{
System.out.println("Adjusting brightness for ");
}


}

public class SmartThermo extends SmartDevice
{

@Override
public void performAction(String device)
{
System.out.println("Setting brightness for "+device);
}
}

public class Papa
{
public static void main(String[]args)
{
SmartLight s=new Smartlight();
s.performAction("Samsung A31");
s.deviceName();
s.powerStatus();
SmartThermo t=new SmartThermo();
t.performAction("A+ A31");
t.deviceName();
t.powerStatus();
}
}
