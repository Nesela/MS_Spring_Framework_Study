package spring.jpa.jpa08;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Version;

@Entity(name = "member08")
public class Member {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    /*
    낙관적 락 (Optimistic Lock) : 동시 수정 충돌 감지
    -> commit 한 내용만 db에 저장됨 (나중에 commit 하면 예외 발생) -> lost update 방지
    @Version : Entity 가 수정될 때 마다 version update -> version이 다르면 update 실패
     */

    @Version
    private Long verison;

    public Member() {

    }

    public Member(String name) {
        this.name = name;
    }

    public void changeName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }
}
