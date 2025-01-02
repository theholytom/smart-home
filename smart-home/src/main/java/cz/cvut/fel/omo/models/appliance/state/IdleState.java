package cz.cvut.fel.omo.models.appliance.state;

public class IdleState extends ApplianceState {

    public IdleState() {
        this.setWearing(2);
        this.setConsumptionRatio(0.5);
    }
}
