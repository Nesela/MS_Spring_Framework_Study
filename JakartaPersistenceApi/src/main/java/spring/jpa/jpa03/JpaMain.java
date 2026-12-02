package spring.jpa.jpa03;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JpaMain {

    private static final Logger log = LoggerFactory.getLogger(JpaMain.class);

    void main() {
        try (EntityManagerFactory factory = Persistence.createEntityManagerFactory("jpa");
             EntityManager manager = factory.createEntityManager()) {

            relationExam(manager);
        } catch (Exception e) {
            log.error("jpa error", e);
        }
    }

    private static void relationExam(EntityManager manager) {
        manager.getTransaction().begin();

        // 참조 대상 (Team) 이 먼저 영속 상태 (managed) 이어야 한다!
        Team team = new Team("developer");
        manager.persist(team);

        Member hong = new Member("hong-gd", team);
        manager.persist(hong);
        Member kim = new Member("kim-sd", team);
        manager.persist(kim);

        IO.println(team);
        IO.println(hong);
        IO.println(kim);

        manager.getTransaction().commit();
    }
}
