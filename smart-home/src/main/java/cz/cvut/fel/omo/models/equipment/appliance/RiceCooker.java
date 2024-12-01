package cz.cvut.fel.omo.models.equipment.appliance;

public class RiceCooker extends Appliance
{
    public RiceCooker()
    {
        super();
    }
    public void turnOn()
    {
        System.out.println("Rice cooker is turned on");
    }
    public void turnOff()
    {
        System.out.println("Rice cooker is turned off");
    }
}
