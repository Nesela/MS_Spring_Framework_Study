package spring.jpa.jpa08;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.LockModeType;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JpaMain {

    private static final Logger log = LoggerFactory.getLogger(spring.jpa.jpa07.JpaMain.class);
    private Member member01;

    void main() {

        try (EntityManagerFactory factory = Persistence.createEntityManagerFactory("jpa")) {

            Long memberId = saveData(factory);

//            optimisticLockExam(factory, memberId);
            pessimisticLockExam(factory, memberId);

        } catch (Exception e) {
            log.error("jpa error", e);
            e.printStackTrace();
        }

    }

    private void pessimisticLockExam(EntityManagerFactory factory, Long memberID) {
        Thread thread01 = new Thread(() -> {
            try (EntityManager manager = factory.createEntityManager()) {
                manager.getTransaction().begin();

                Member member = manager.find(Member.class, memberID, LockModeType.PESSIMISTIC_WRITE);
                member.changeName("hong-gd");

                Thread.sleep(2000);

                manager.getTransaction().commit();

            } catch (Exception e) {
                log.error("thread01 error", e);
                e.printStackTrace();
            }
        });

        Thread thread02 = new Thread(() -> {

            try {
                // thread01 이 먼저 resource 사용할 수 있도록
                Thread.sleep(500);
            } catch (InterruptedException e){
                e.printStackTrace();
            }

            try (EntityManager manager = factory.createEntityManager()) {
                manager.getTransaction().begin();

                Member member = manager.find(Member.class, memberID, LockModeType.PESSIMISTIC_WRITE);
                member.changeName("hong-gs");

                manager.getTransaction().commit();

            } catch (Exception e) {
                log.error("thread01 error", e);
                e.printStackTrace();
            }
        });

        thread01.start();
        thread02.start();

        try {
            thread01.join();
            thread02.join();
        } catch (InterruptedException e) {
            log.error("비관적 락 error", e);
            e.printStackTrace();
        }


    }

    private void optimisticLockExam(EntityManagerFactory factory, Long memberId) {

        try (EntityManager manager01 = factory.createEntityManager();
             EntityManager manager02 = factory.createEntityManager()) {

            manager01.getTransaction().begin();
            manager02.getTransaction().begin();

            Member member01 = manager01.find(Member.class, memberId);
            Member member02 = manager02.find(Member.class, memberId);

            member01.changeName("홍길동");
            member02.changeName("홍길순");

            // version : 1->2
            manager01.getTransaction().commit();
            // version 1 기준으로 update query 가 생성 ->
            // query가 실행되는 시점엔 version이 이미 2로 변경되어있음 그래서 예외 발생

            manager02.getTransaction().commit();

        } catch (Exception e) {
            log.error("낙관전 락 에러 발생", e);
        }
    }

    private static Long saveData(EntityManagerFactory factory) {
        EntityManager manager = factory.createEntityManager();
        manager.getTransaction().begin();

        Member member = new Member("hong-gd");
        manager.persist(member);

        manager.getTransaction().commit();
        manager.close();

        return member.getId();
    }
}
