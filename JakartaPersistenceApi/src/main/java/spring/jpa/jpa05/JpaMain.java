package spring.jpa.jpa05;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class JpaMain {
    private static final Logger log = LoggerFactory.getLogger(JpaMain.class);

    void main() {
        try (EntityManagerFactory factory = Persistence.createEntityManagerFactory("jpa");
             EntityManager manager = factory.createEntityManager()) {

            saveData(manager);
            pagingExam(manager);
            dtoExam(manager);
            aggrExam(manager);
            bulkUpdateExam(manager);

        } catch (Exception e) {
            e.printStackTrace();
            log.error("jpa error", e);
        }
    }

    private static void bulkUpdateExam(EntityManager manager) {
        manager.getTransaction().begin();

        Member member = manager.find(Member.class, 1L);
        IO.println("bulk 전 : " + member.getAge());

        int result = manager.createQuery("UPDATE member05 m SET m.age = 40")
                        .executeUpdate();

        IO.println("exe ROWS : " + result);
        manager.getTransaction().commit();

        // jpql bulk update : 영속성 컨텍스트를 거치지 않고 db 에 update query 실행
        member = manager.find(Member.class, 1L);
        IO.println("bulk 후 : " + member.getAge());

        manager.clear();
        IO.println("clear 후 : " + member.getAge());

        member = manager.find(Member.class, 1L);
        IO.println("find 후 : " + member.getAge());
    }

    private static void aggrExam(EntityManager manager) {
        manager.getTransaction().begin();

        Double avg = manager.createQuery("SELECT AVG(m.age) FROM member05 m", Double.class)
                        .getSingleResult();
        IO.println("평균 나이 :" + avg);

        manager.getTransaction().commit();
    }

    private static void dtoExam(EntityManager manager) {
        manager.getTransaction().begin();

        // jpql 에서 dto 객체 만들어서 리턴
        List<MemberDto> memberDtoList = manager.createQuery("""
                SELECT new MemberDto(m.name, t.name)
                FROM member05  m JOIN m.team t
                """, MemberDto.class)
                .getResultList();

        manager.getTransaction().commit();
    }

    private static void pagingExam(EntityManager manager) {
        manager.getTransaction().begin();

        /*
        .setFirstResult(0) : 조회 시작 위치
        .setMaxResults(2) : 조회할 갯수
        -----
        .createQuery("select m from member05 m order by m.id desc", Member.class)
                .setFirstResult(0)
                .setMaxResults(2)
         = SELECT * FROM member05 ORDER BY age DESC LIMIT 2 OFFSET 0;
         = oracle 이든 , mysql 이든, 상관 없이 jpa 가 database 에 맞게 query를 생성 (Dialect)
         */

        List<Member> memberList = manager.createQuery("select m from member05 m order by m.id desc", Member.class)
                .setFirstResult(0)
                .setMaxResults(2)
                .getResultList();
        memberList.forEach(m -> IO.println(m.getName() + " " + m.getAge()));

        manager.getTransaction().commit();
        manager.clear();
    }

    private static void saveData(EntityManager manager) {
        manager.getTransaction().begin();

        Team developer = new Team("developer");
        Team engineer = new Team("engineer");

        manager.persist(developer);
        manager.persist(engineer);

        manager.persist(new Member("hong-gd", 10, developer));
        manager.persist(new Member("kim-sd", 20, developer));
        manager.persist(new Member("lee-ss", 30, engineer));


        IO.println(developer);
        IO.println(engineer);

        manager.getTransaction().commit();
        manager.clear();
    }
}
