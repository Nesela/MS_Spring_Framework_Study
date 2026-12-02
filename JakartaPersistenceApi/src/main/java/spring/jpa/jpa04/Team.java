package spring.jpa.jpa04;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "team04")
public class Team {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    // team <-> member 양항뱡 (순환 참조)
    @OneToMany(mappedBy = "team")
    private List<Member> memberList;

    public Team() {
        this(null);
    }
    public Team(String name) {
        this.name = name;
        this.memberList = new ArrayList<>();
    }

    public Long getId() {
        return  id;
    }

    public String  getName() {
        return name;
    }

    public List<Member> getMemberList() {
        return memberList;
    }


    @Override
    public String toString() {
        return String.format("id : %s \t name : %s \t memberList : %s", id, name, memberList);
    }
}
