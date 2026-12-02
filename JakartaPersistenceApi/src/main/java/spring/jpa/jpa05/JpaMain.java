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

        } catch (Exception e) {
            log.error("jpa error", e);
        }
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
