package spring.jpa.jpa07;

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

            manager.getTransaction().begin();

            Team team = new Team("developer");
            Member hong = new Member("hong-gd");
            Member kim = new Member("kim-sd");

            team.addMember(hong);
            team.addMember(kim);

            // 부모(team) 만 persist 해도 자식 (member)에게 전파
            manager.persist(team);

            manager.flush();
            manager.clear();

            Team findTeam = manager.find(Team.class, team.getId());
            findTeam.removeMember(hong);

            manager.getTransaction().commit();
            IO.println(findTeam);
        } catch (Exception e) {
            log.error("jpa error", e);
            e.printStackTrace();
        }
    }
}
