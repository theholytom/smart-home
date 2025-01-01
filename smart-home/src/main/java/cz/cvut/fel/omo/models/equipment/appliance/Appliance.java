package cz.cvut.fel.omo.models.equipment.appliance;

import cz.cvut.fel.omo.models.Room;
import cz.cvut.fel.omo.models.creatures.Creature;
import cz.cvut.fel.omo.models.equipment.Equipment;
import cz.cvut.fel.omo.models.others.Documentation;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
@Setter
public abstract class Appliance extends Equipment {
    private Room room;
    private Documentation documentation;

    protected List<Creature> subscribedCreatures;

    public Appliance() {
        this.subscribedCreatures = new ArrayList<>();
    }

    public void subscribe(Creature creature) {
        if (!subscribedCreatures.contains(creature)) {
            subscribedCreatures.add(creature);
        }
    }

    public void unsubscribe(Creature creature) {
        subscribedCreatures.remove(creature);
    }
}
