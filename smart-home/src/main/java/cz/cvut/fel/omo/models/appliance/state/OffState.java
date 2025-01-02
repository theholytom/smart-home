package cz.cvut.fel.omo.models.appliance.state;

public class OffState extends ApplianceState {

    public OffState() {
        this.setWearing(1);
        this.setConsumptionRatio(0.1);
    }
}
