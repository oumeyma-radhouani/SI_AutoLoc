package tn.esprit.spring.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.spring.entity.RoleEmploye;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private String nomAgence;
}
