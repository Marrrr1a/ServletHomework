package pharmacy.servlet.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class Pill {
    private int articleNumber;
    private String name;
    private String type;
}
