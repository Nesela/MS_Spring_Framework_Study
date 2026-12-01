package spring.jpa.jpa01;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class JpaMain {

    private static final Logger log = LoggerFactory.getLogger(JpaMain.class);

    void main() {
        try(EntityManagerFactory factory =
                    Persistence.createEntityManagerFactory("jpa");
            EntityManager manager = factory.createEntityManager() ) {

            persistExam(manager);

        } catch (Exception e){
            log.error("jpa error", e);
        }
    }
        private static void persistExam(EntityManager manager) {
            manager.getTransaction().begin();

            Member member = new Member("dongheon");
            manager.persist(member);

            manager.getTransaction().commit();
        }

}
