package ma.smileManager.entities.DossierMedicale;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ma.smileManager.entities.BaseEntity.BaseEntity;
import ma.smileManager.entities.Patient.Patient;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class DossierMedicale extends BaseEntity {

    private Long idDM;
    private LocalDate dateDeCreation;
    private Patient patient;
}