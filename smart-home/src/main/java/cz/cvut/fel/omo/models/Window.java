package cz.cvut.fel.omo.models;

import cz.cvut.fel.omo.models.appliance.Blinders;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Window {

    private Blinders blinders;

    private boolean isOpen;
    public void open() {
        isOpen = true;
    }
    public void close() {
        isOpen = false;
    }
}
