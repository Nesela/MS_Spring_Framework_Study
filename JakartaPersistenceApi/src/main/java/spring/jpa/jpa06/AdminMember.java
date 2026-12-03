package spring.jpa.jpa06;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity(name = "admin06")
@DiscriminatorValue("ADMIN")
public class AdminMember extends Member{
    private String grade;


    public AdminMember() {}
    public AdminMember(String name, Address address, Team team, String grade){
        super(name, address, team);
        this.grade =grade;
    }

    @Override
    public String toString() {
        return super.toString() + "\t grade : " + grade;
    }
}
