package cz.cvut.fel.omo.models.appliance;

import cz.cvut.fel.omo.models.events.Event;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

// japonska toaleta
@Getter
@Setter
@NoArgsConstructor
public class Toilet extends Appliance {
    private boolean isHeatedSeat;
    private boolean hasContent;

    // v případě, že je nespláchnuto příliš dlouho, zvedne se pachová úroveň
    // pokud je smellLevel příliš vysoký, je potřeba toaletu spláchnout
    // po spláchnutí se smellLevel bude lineárně snižovat
    // pokud je smellLevel 0, tak je toaleta čistá a člověk může jít na toaletu
    private int smellLevel;

    @Override
    public void generateEvents() {
        return;
    }

    @Override
    public void handleEvent(Event event) {
        if (event.getType() == Event.EventType.SMELL_DETECTED && hasContent) {
            flush();
            System.out.println("Toilet automatically flushed due to smell detection");
        }
    }

    public void use() {
        setHasContent(true);
    }

    public void flush() {
        setHasContent(false);
    }
}
