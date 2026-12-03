package spring.jpa.jpa06;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "team06")
public class Team {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @OneToMany(mappedBy = "team")
    private List<Member> memberList;

    public Team() {
        this(null);
    }
    public Team(String name) {
        this.name =name;
        this.memberList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Member> getMemberList() {
        return memberList;
    }


}
