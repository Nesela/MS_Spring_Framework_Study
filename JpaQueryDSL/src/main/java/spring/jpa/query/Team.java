package spring.jpa.query;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Team {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Member> memberList;

    public Team() {
        this(null);
    }

    public Team(String name) {
        this.name = name;
        this.memberList = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Member> getMemberList() {
        return memberList;
    }

    public void addMember(Member member) {
        memberList.add(member);
        member.setTeam(this);
    }
    public void removeMember(Member member) {
        memberList.remove(member);
        member.setTeam(null);
    }

    @Override
    public String toString() {
        return String.format("id : %d \t name : %s",id ,name);
    }
}
