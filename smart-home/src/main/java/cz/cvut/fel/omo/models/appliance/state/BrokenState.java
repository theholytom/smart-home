package cz.cvut.fel.omo.models.appliance.state;

public class BrokenState extends ApplianceState {

    // broken muze byt pouze rozbity, nebo uplne na vyhozeni
    public BrokenState() {
        this.setWearing(1);
        this.setConsumptionRatio(0.2);
    }
}
