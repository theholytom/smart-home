package cz.cvut.fel.omo.models.appliance.state;

public class OffState extends ApplianceState {

    public OffState() {
        this.setWearing(0);
        this.setConsumptionRatio(0.1);
    }
}
