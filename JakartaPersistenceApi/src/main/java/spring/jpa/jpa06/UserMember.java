package spring.jpa.jpa06;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name = "user060")
@DiscriminatorValue("USER")
public class UserMember extends Member {
    private int score;

    public UserMember() {
    }

    public UserMember(String name, Address address, Team team, int score) {
        super(name, address, team);
        this.score = score;
    }

    @Override
    public String toString() {
        return super.toString() + " \t score : " + score;
    }
}
