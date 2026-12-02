package spring.jpa.jpa02;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JpaMain {

    private static final Logger log = LoggerFactory.getLogger(JpaMain.class);

    void main () {
        try (EntityManagerFactory factory = Persistence.createEntityManagerFactory("jpa");
             EntityManager manager = factory.createEntityManager();) {

            persistExam(manager);

        } catch (Exception e){
            log.error("jpa error", e);
        }
    }

    private static void persistExam(EntityManager manager) {
        manager.getTransaction().begin();

        Member hong = new Member("hong-gd", Role.ADMIN, new Address("seoul", "kangname", "12345"));
        // persist : 생성된 entity를 persistence context (1차 캐시) 저장
        // sequence 전략으로 인해 id값 생성 요청
        manager.persist(hong);
        IO.println(hong);

        manager.getTransaction().commit();
    }
}
