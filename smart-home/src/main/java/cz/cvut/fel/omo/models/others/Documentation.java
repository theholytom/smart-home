package cz.cvut.fel.omo.models.others;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class Documentation {
    private String manual;
    private LocalDateTime warranty;
}
