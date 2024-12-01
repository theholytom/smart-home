package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.events.Event;

import java.util.List;

/* idealne asi plynova trouba nebo elektricka trouba - mozna by se dalo nejak rozdelit
mohl by se taky po spaleni, prepeceni zmenit stav jidla na 0 a clovek by to nemusel snist
potom by mohl byt nejaky event, ze jidlo je spatne a vyvolat event koure - coz by si odchytil smoke sensor a napr. by dospely musel otevrit okno */
public class Oven extends Appliance
{

    @Override
    public void turnOn() {

    }

    @Override
    public void turnOff() {

    }

    @Override
    public double getElectricityConsumption() {
        return 0;
    }

    @Override
    public double getGasConsumption() {
        return 0;
    }

    @Override
    public double getWaterConsumption() {
        return 0;
    }

    @Override
    public double getFunctionality() {
        return 0;
    }

    @Override
    public List<Event> generateEvents() {
        return null;
    }

    public void bake() {
        // TODO
    }

    public void broil() {
        // TODO
    }

    public void roast() {
        // TODO
    }

    public void warmUp() {
        // TODO
    }
}
