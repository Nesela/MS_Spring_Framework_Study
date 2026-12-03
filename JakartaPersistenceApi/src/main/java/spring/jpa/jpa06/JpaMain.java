package spring.jpa.jpa06;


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

            manager.getTransaction().begin();

            Team team =new Team("developer");
            UserMember hong = new UserMember("hong-gd", new Address("seoul", "kangam", "12345"), team, 100);
            AdminMember kim = new AdminMember("kim-sd", new Address("suwon", "yeongtong", "23456"), team, "A");

            team.getMemberList().add(hong);
            team.getMemberList().add(kim);

            manager.persist(team);
            manager.persist(hong);
            manager.persist(kim);

            List<Member> memberList = manager.createQuery("SELECT m FROM member06 m", Member.class)
                            .getResultList();

            memberList.forEach(IO::println);

            manager.getTransaction().commit();

        } catch (Exception e) {
            log.error("jpa error", e);
            e.printStackTrace();
        }
    }
}
