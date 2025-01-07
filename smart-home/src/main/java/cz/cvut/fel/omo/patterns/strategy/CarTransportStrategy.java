package cz.cvut.fel.omo.patterns.strategy;

// Concrete strategies
public class CarTransportStrategy implements ShoppingTransportStrategy {
    @Override
    public int getTicks() {
        return 3;
    }

    @Override
    public void transport() {
        System.out.println("Driving to store by car");
    }
}
