package cz.cvut.fel.omo.models.devices;

import cz.cvut.fel.omo.models.Device;

public class RiceCooker extends Device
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
