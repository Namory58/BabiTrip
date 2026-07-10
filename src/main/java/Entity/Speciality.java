package Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@Table(name = "specialists")
public class Speciality {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String nameSpeciality;

    @Column(nullable = false)
    private String descriptionSpeciality;

    @ManyToMany(mappedBy = "specialists", fetch = FetchType.LAZY)
    private List<Restaurant> restaurants;

}
