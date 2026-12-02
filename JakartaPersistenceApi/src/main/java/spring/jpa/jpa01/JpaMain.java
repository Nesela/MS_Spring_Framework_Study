package spring.jpa.jpa01;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class JpaMain {


    /*
     persistence context (영속성 컨텍스트) : 트랜잭션 단위로 객체를 관리 (managed) -> commit 시 db와 동기화
     commit : flush 를 통해 db에 적용 -> 트랜잭션 확정

     persist : insert 예약 (= 영속성 컨텍스트에 저장 = entity를 영속상태로 변경)
     find : db 조회 (1차 캐시를 먼저 확인 -> 1차 캐시에 있으면 db 조회 건너뜀, 없으면 db 조회)
     dirty checking : 영속 상태 entity의 변화를 jpa가 자동으로 확인해서 update 문 예약
     remove : entity 를 삭제 상태로 변경, delete 예약
     1차 cache (First-Level Cache) : 영속성 컨텍스트 내부 캐시. 트랜잭션 내 동일 객체 재사용
     flush : 영속성 컨텍스트의 변경 내용을 SQL로 변경하여 db에 반영
     clear : 영속성 컨텍스트 초기화, 모든 entity를 준영속 상태로 변경
     jpql : 객체 지향 쿼리 언어 (sql 문법처럼 객체를 crud)
     */


    private static final Logger log = LoggerFactory.getLogger(JpaMain.class);

    void main() {
        try (EntityManagerFactory factory =
                     Persistence.createEntityManagerFactory("jpa");
             EntityManager manager = factory.createEntityManager()) {

            persistExam(manager);

            Long memberId = 1L;
            finedExam(manager, memberId);
            updateExam(manager, memberId);
//            deleteExam(manager, memberId);
            jpqlExam(manager);
            cacheExam(manager);
            flushExam(manager);
            clearExam(manager, memberId);

        } catch (Exception e) {
            log.error("jpa error", e);
        }
    }

    private static void clearExam(EntityManager manager, Long memberID) {
        manager.getTransaction().begin();

        Member member01 = manager.find(Member.class, memberID);
        IO.println(member01);

        manager.clear();

        Member member02 = manager.find(Member.class, memberID);
        IO.println(member02);

        IO.println(member01 == member02);

        manager.getTransaction().commit();
    }

    private static void flushExam(EntityManager manager) {
        manager.getTransaction().begin();

        Member member = new Member("윈터");
        manager.persist(member);

        IO.println("persist (insert 안됨)");

        manager.flush();
        IO.println("flush (insert 됨)");

        manager.getTransaction().commit();
    }

    private static void cacheExam(EntityManager manager) {
        manager.getTransaction().begin();

        Member member01 = manager.find(Member.class, 1L);
        Member member02 = manager.find(Member.class, 1L);

        IO.println(member01 == member02);

        manager.getTransaction().commit();
    }

    private static void jpqlExam(EntityManager manager) {
        manager.getTransaction().begin();

        var result = manager.createQuery("SELECT m FROM Member m WHERE m.name = :name", Member.class)
                .setParameter("name", "박재범")
                .getResultList();
        result.forEach(IO::println);

        manager.getTransaction().commit();
    }

    private static void deleteExam(EntityManager manager, Long memberId) {
        manager.getTransaction().begin();

        Member member = manager.find(Member.class, memberId);
        manager.remove(member);

        manager.getTransaction().commit();
    }

    private static void updateExam(EntityManager manager, Long memberId) {
        manager.getTransaction().begin();

        Member member = manager.find(Member.class, memberId);
        member.setName("박재범");

        manager.getTransaction().commit();

        IO.println(member);
    }

    private static void finedExam(EntityManager manager, Long memberId) {
        manager.getTransaction().begin();

        Member member = manager.find(Member.class, memberId);
        IO.println(member);

        manager.getTransaction().commit();
    }

    private static void persistExam(EntityManager manager) {
        manager.getTransaction().begin();

        Member member = new Member("jaebeom");
        manager.persist(member);

        manager.getTransaction().commit();
    }

}
