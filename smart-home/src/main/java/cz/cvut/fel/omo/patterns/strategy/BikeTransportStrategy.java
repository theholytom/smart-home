package cz.cvut.fel.omo.patterns.strategy;

public class BikeTransportStrategy implements ShoppingTransportStrategy {
    @Override
    public int getTicks() {
        return 5;
    }

    @Override
    public void transport() {
        System.out.println("Riding to store by bike");
    }
}
