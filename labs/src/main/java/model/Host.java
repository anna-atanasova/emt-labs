package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

@Entity
@Table
@Setter
@Getter
@NoArgsConstructor
public class Host {
    @Id
    @GeneratedValue
    private String name;

    private String surname;

    @ManyToOne
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    public Host(String name, String surname, Country country) {
        this.name = name;
        this.surname = surname;
        this.country = country;
    }

    public Optional<ResponseEntity<Object>> map(Object o) {
    }
}
