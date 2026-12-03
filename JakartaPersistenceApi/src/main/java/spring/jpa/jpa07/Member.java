package spring.jpa.jpa07;

import jakarta.persistence.*;

@Entity (name = "member07")
public class Member {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

    public Member() {
    }

    public Member(String name) {
        this.name = name;
    }

    public void setTeam(Team team) {
        this.team =team;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("id : %s \t name : %s \t team : %s",id, name, team.getName());
    }

    // hashcode, equals : delete member 시 객체 간 비교할 때 사용
    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Member member = (Member) obj;
        return id != null && id.equals(member.id);
    }
}
