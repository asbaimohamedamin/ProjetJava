package ma.smileManager.entities.Secretaire;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ma.smileManager.entities.Staff.Staff;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Secretaire extends Staff {

    private String numCNSS;
    private Double commission;
}
