package ma.smileManager.entities.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.smileManager.entities.Enums.LibelleRole;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    private Long idRole;
    private LibelleRole libelle;
    private List<String> privileges;
}
