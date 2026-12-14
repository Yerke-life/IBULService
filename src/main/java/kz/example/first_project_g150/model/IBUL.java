package kz.example.first_project_g150.model;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ibuls")
public class IBUL {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String bin;
    private String name;
    private String address;
    private String ceo;
    private String businessType;
    private LocalDate yearOfFoundation;

}
