package Entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 50)
    private String name; // Username ( non user )

    @Column(nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "lockTime")
    private LocalDateTime lockTime;

    private boolean enabled = false; // (true si suppressions)

    private LocalDateTime createdAt;

    private int failedLoginAttempts = 0; // incrémentation pour le nombre de tentatives
    @Override
    public String getUsername() {return this.name;}
    @Override
    public boolean isAccountNonExpired() {
        return this.enabled;
    }
    @Override
    public boolean isAccountNonLocked() {
        if(this.lockTime == null) {
            return true;
        }
        return this.lockTime.plusMinutes(2).isBefore(LocalDateTime.now());
    }
    @Override
    public boolean isCredentialsNonExpired() {
        return this.enabled;
    }
    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Evenement> evenements;
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.roles;
    }
}
