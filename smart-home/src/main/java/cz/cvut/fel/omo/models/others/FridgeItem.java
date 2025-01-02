package cz.cvut.fel.omo.models.others;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@AllArgsConstructor
@Getter
@Setter
public class FridgeItem {
    private String name;
    private int quantity;
    private LocalDate expiry;


}
