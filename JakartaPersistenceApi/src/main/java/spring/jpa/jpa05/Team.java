package spring.jpa.jpa05;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Team {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    public Team() {}
    public Team(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
