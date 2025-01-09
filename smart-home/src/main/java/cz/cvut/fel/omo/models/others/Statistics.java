package cz.cvut.fel.omo.models.others;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Statistics {
    private double electricityConsumption;
    private double gasConsumption;
    private double waterConsumption;
    private int useCount;

}
