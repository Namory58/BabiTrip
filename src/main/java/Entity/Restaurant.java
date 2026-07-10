package Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Data
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String restaurantName;

    private String  imageUrl;

    private String  address;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "restaurant_communes",
            joinColumns = @JoinColumn(name = "restaurant_id"),
            inverseJoinColumns = @JoinColumn(name = "commune_id")
    )
    private List<Municipality> municipalities;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "restaurant_specialists",
            joinColumns = @JoinColumn(name = "restaurant_id"),
            inverseJoinColumns = @JoinColumn(name = "specialists_id")
    )
    private List<Speciality> specialists;
}
