package cz.cvut.fel.omo.models.events;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SportEvent extends Event {
    private String sportType;
    private int duration;
}
