package cz.cvut.fel.omo.patterns.strategy;

public class FootTransportStrategy implements ShoppingTransportStrategy {
    @Override
    public int getTicks() {
        return 10;
    }

    @Override
    public void transport() {
        System.out.println("Walking to store");
    }
}
