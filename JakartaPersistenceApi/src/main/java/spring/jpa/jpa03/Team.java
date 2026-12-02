package spring.jpa.jpa03;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity(name = "team03")
public class Team {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    public Team(){}
    public Team(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return  name;
    }

    @Override
    public String toString() {
        return String.format("team id :%d \t team name : %s", id, name);
    }
}
