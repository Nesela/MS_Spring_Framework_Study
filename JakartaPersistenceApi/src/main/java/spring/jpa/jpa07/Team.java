package spring.jpa.jpa07;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "tema07")
public class Team {
    @Id
    @GeneratedValue
    private Long id;
    public  String name;

    /*
    mappedBy : 상대 엔티티의 이 필드가 외래 키(FK)를 관리한다
    CascadeType.ALL : 부모 (team) 의 영속성 상태 변화를 자식 (member) 에게 전파
    orphanRemoval = true : 부모 컬렌셕에서 삭제된 자식은 db 에서도 삭제
     */

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Member> memberList;

    public Team() {
        this(null);
    }
    public Team(String name) {
        this.name = name;
        this.memberList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // 연관관계 편의 메서드 (객체 간 관계 설정 누락 방지)
    public void addMember (Member member) {
        memberList.add(member);
        member.setTeam(this);
    }

    // 부모에게서 삭제됨 = 삭제 된 자식객체는 고아
    // commit 시 delete query 실행
    public void removeMember(Member member) {
        memberList.remove(member);
        member.setTeam(null);
    }

    public List<Member> getMemberList() {
        return memberList;
    }
    public Long getId() {
        return id;
    }


    @Override
    public String toString() {
        return String.format("id : %s \t name : %s \t memberList : %s", id, name, memberList);
    }
}
