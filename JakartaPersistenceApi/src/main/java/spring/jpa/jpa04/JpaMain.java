package spring.jpa.jpa04;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class JpaMain {
    private static Logger log = LoggerFactory.getLogger(JpaMain.class);


    void main() {
        try (EntityManagerFactory factory = Persistence.createEntityManagerFactory("jpa");
            EntityManager manager = factory.createEntityManager();){

            saveDate(manager);
            lazyInitExceptionExam(manager);
            nPlusOneExam(manager);
            fetchJoinExam(manager);

        }    catch (Exception e) {
            log.error("jpa error", e);
        }
    }

    private static void fetchJoinExam(EntityManager manager) {
        manager.getTransaction().begin();

        List<Member> memberList = manager.createQuery("select  m from  member04  m join fetch m.team", Member.class)
                .getResultList();

        memberList.forEach(IO::println);

        manager.getTransaction().commit();
    }

    private static void nPlusOneExam(EntityManager manager) {
        manager.getTransaction().begin();

        List<Member> memberList = manager.createQuery("select m from member04 m", Member.class).getResultList();
        memberList.forEach(IO::println);

        manager.getTransaction().commit();
        manager.clear();

    }

    private static void lazyInitExceptionExam(EntityManager manager) {
        manager.getTransaction().begin();

        List<Member> memberList = manager.createQuery("select m from member04 m", Member.class).getResultList();

        manager.getTransaction().commit();
        manager.clear();

        IO.println(memberList);
    }

    private static void saveDate(EntityManager manager) {
        manager.getTransaction().begin();

        Team developer = new Team("developer");
        Team engineer = new Team("enginner");

        Member hong = new Member("hong-gd", developer);
        Member kim = new Member("kim-ss", developer);
        Member lee = new Member("lee-ss", engineer);

        developer.getMemberList().add(hong);
        developer.getMemberList().add(kim);

        engineer.getMemberList().add(lee);

        manager.persist(developer);
        manager.persist(engineer);
        manager.persist(hong);
        manager.persist(kim);
        manager.persist(lee);

        IO.println(developer);
        IO.println(engineer);

        manager.getTransaction().commit();
        manager.clear();
    }
}
