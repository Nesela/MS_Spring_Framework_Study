package spring.jpa.query;

import com.querydsl.core.Tuple;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class QueryDSLMain {
    /*
    QClass (Q-Type) : Entity 를 통해 자동 생성되는 meta class
    JPAQueryFactory : QueryDSL에서 사용할 JPAQuery 객체 생성 (팩토리)
    JPAQuery        : query builder 객체 (query 작성 및 실행)
    .fetch()        : select 결과를 List<T> 로 리턴
    .fetchOne()     : select 결과를 T 로 리턴
    .fetchFirst()   : select 결과 중 첫 번째 row (T) 리턴
    .execute()      : update, delete 실행 결과를 long 으로 리턴
                      -> insert는 EntityManager.persist
*/
    private static final Logger log = LoggerFactory.getLogger(QueryDSLMain.class);

    void main() {
        try (EntityManagerFactory factory = Persistence.createEntityManagerFactory("jpa");
             EntityManager manager = factory.createEntityManager()) {

            insertExam(manager);
            selectExam(manager);
            updateExam(manager);
            deleteExam(manager);

//            saveData(manager);

            whereExam(manager);
            orderExam(manager);
            aggrExam(manager);
            joinExam(manager);
            subQueryExam(manager);
            groupByExam(manager);

        } catch (Exception e) {
            log.error("query dsl error", e);
        }
    }

    private static void groupByExam(EntityManager manager) {
        manager.getTransaction().begin();

        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);
        QMember member = QMember.member;
        QTeam team = QTeam.team;

        // SELECT t.name, COUNT(m.id) FROM member m INNER JOIN team ON m.team_id = t.id
        // GROUP BY t.name HAVING COUNT(m.id) >= 2;
        List<Tuple> result = queryFactory
                .select(team.name, member.count())
                .from(member)
                .join(member.team, team)
                .groupBy(team.name)
                .having(member.count().goe(2))
                .fetch();

        for (Tuple tuple : result) {
            IO.println(tuple.get(team.name) + " : " + tuple.get(member.count()));
        }
    }

    private static void subQueryExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);
        QMember member = QMember.member;
        QMember memberSub = new QMember("memberSub");

        // SELECT * FROM member WHERE id =
        //          SELECT MAX(id) FROM member);
        Member res01 = queryFactory
                .selectFrom(member)
                .where(member.id.eq(JPAExpressions
                        .select(memberSub.id.max())
                        .from(memberSub)))
                .fetchOne();
        IO.println(res01);

        // SELECT * FROM member WHERE team_id IN
        //          SELECT MAX(id) FROM member WHERE name = 'hong-gd');

        List<Member> res02 = queryFactory
                .selectFrom(member)
                .where(member.team.id.in(
                        JPAExpressions
                                .select(memberSub.team.id)
                                .from(memberSub)
                                .where(memberSub.name.eq("hong-gd"))
                ))
                .fetch();
        res02.forEach(IO::println);

        manager.getTransaction().commit();
    }

    private static void joinExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory factory = new JPAQueryFactory(manager);
        QMember member = QMember.member;
        QTeam team = QTeam.team;

        // SELECT m.* FROM member m INNER JOIN team t ON m.team_id = t.id;
        List<Member> res01 = factory
                .selectFrom(member)
                .join(member.team, team)
                .fetch();

        res01.forEach(IO::println);


        // SELECT m.* t.* FROM member m INNER JOIN team t ON m.team_id = t.id;
        List<Tuple> res02 = factory
                .select(member, team)
                .from(member)
                .join(member.team, team)
                .fetch();
        res02.forEach(IO::println);


        // SELECT m.* t.* FROM member m LEFT OUTER JOIN team t ON m.team_id = t.id;
        List<Tuple> res03 = factory
                .select(member, team)
                .from(member)
                .leftJoin(member.team, team)
                .fetch();
        res03.forEach(IO::println);

        // SELECT m.* t.* FROM member m RIGHT OUTER JOIN team t ON m.team_id = t.id;
        List<Tuple> res04 = factory
                .select(member, team)
                .from(member)
                .rightJoin(member.team, team)
                .fetch();
        res04.forEach(IO::println);

        // SELECT m.* t.* FROM member m INNER JOIN team t ON m.team_id = t.id;
        // fetchJoin : n+1 문제 해결
        List<Tuple> res05 = factory
                .select(member, team)
                .from(member)
                .join(member.team, team)
                .fetchJoin()
                .fetch();
        res05.forEach(IO::println);

        manager.getTransaction().commit();

    }

    private static void aggrExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);
        QMember member = QMember.member;

        // SELECT COUNT(*) FROM member;
        Long count = queryFactory
                .select(member.count())
                .from(member)
                .fetchOne();
        IO.println("count : + " + count);

        // SELECT MAX(*) FROM member;
        Long max = queryFactory
                .select(member.id.max())
                .from(member)
                .fetchOne();
        IO.println("max id : " + max);

        // SELECT MAX(*) FROM member;
        Long min = queryFactory
                .select(member.id.min())
                .from(member)
                .fetchOne();
        IO.println("min id : " + min);

        manager.getTransaction().commit();
    }

    private static void orderExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);
        QMember member = QMember.member;

        // SELECT * FROM member ORDER BY name ASC;
        List<Member> res01 = queryFactory
                .selectFrom(member)
                .orderBy(member.name.asc())
                .fetch();

        res01.forEach(IO::println);


        // SELECT * FROM member ORDER BY id DESC;
        List<Member> res02 = queryFactory
                .selectFrom(member)
                .orderBy(member.id.desc())
                .fetch();

        res02.forEach(IO::println);

        // SELECT * FROM member ORDER BY id DESC LIMIT 3 OFFSET 1;
        List<Member> res03 = queryFactory
                .selectFrom(member)
                .orderBy(member.id.desc())
                .limit(3)
                .offset(1)
                .fetch();

        res03.forEach(IO::println);

        manager.getTransaction().commit();
    }

    private static void whereExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);
        QMember member = QMember.member;

        // SELECT * FROM member WHERE name = "hong-gd";
        List<Member> res01 = queryFactory
                .selectFrom(member)
                .where(member.name.eq("hong-gd"))
                .fetch();

        res01.forEach(IO::println);

        // SELECT * FROM member WHERE name<> = "hong-gd";
        List<Member> res02 = queryFactory
                .selectFrom(member)
                .where(member.name.ne("hong-gd"))
                .fetch();

        res01.forEach(IO::println);

        // SELECT * FROM member WHERE name LIKE = "%hong%";
        List<Member> res03 = queryFactory
                .selectFrom(member)
                .where(member.name.contains("hong"))
                .fetch();

        res01.forEach(IO::println);

        // SELECT * FROM member WHERE name LIKE = "hong%";
        List<Member> res04 = queryFactory
                .selectFrom(member)
                .where(member.name.startsWith("hong"))
                .fetch();


        // SELECT * FROM member WHERE name = 'hong-gd' AND name = 'kim-sd'
        List<Member> res05 = queryFactory
                .selectFrom(member)
                .where(
                        member.name.eq("hong-gd"),
                        member.name.eq("kim-sd")
                )
                .fetch();

        res05.forEach(IO::println);

        // SELECT * FROM member WHERE name = 'hong-gd' AND name = 'kim-sd'
        List<Member> res06 = queryFactory
                .selectFrom(member)
                .where(
                        member.name.eq("hong-gd").or(member.name.eq("kim-sd"))
                )
                .fetch();

        res06.forEach(IO::println);

        // SELECT * FROM member WHERE name IN ('hong-gd' 'kim-sd' 'lee-ss'
        List<Member> res07 = queryFactory
                .selectFrom(member)
                .where(member.name.in("hong-gd", "kim-sd", "lee-ss"))
                .fetch();

        res07.forEach(IO::println);

        // SELECT * FROM member WHERE team_id IS NOT NULL
        List<Member> res08 = queryFactory
                .selectFrom(member)
                .where(member.team.isNotNull())
                .fetch();

        res08.forEach(IO::println);

        manager.getTransaction().commit();
    }

    private static void saveData(EntityManager manager) {
        manager.getTransaction().begin();

        Team developer = new Team("developer");
        Team engineer = new Team("engineer");
        Team student = new Team("student");

        developer.addMember(new Member("hong-gd"));
        developer.addMember(new Member("kim-sd"));
        developer.addMember(new Member("lee-ss"));

        engineer.addMember(new Member("spiderman"));
        engineer.addMember(new Member("deadpool"));

        Member member = new Member("cho-sh");

        manager.persist(developer);
        manager.persist(engineer);
        manager.persist(student);
        manager.persist(member);

        manager.getTransaction().commit();
    }

    //DELETE FROM member WHERE name="홍길동";
    private static void deleteExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);
        QMember member = QMember.member;

        long count = queryFactory
                .delete(member)
                .where(member.name.eq("홍길동"))
                .execute();

        IO.println("삭제된 row 갯수 : " + count);

        manager.flush();
        manager.getTransaction().commit();
        manager.clear();
    }

    private static void updateExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);
        QMember member = QMember.member;

        // UPDATE member SET name = "홍길동" WHERE name = "hong-gd"
        long count = queryFactory
                .update(member)
                .set(member.name, "홍길동")
                .where(member.name.eq("hong-gd"))
                .execute();

        IO.println("수정된 row의 갯수 : " + count);

        manager.flush();
        manager.getTransaction().commit();
        manager.clear();
    }

    private static void selectExam(EntityManager manager) {
        manager.getTransaction().begin();
        JPAQueryFactory queryFactory = new JPAQueryFactory(manager);

        QMember member = QMember.member;

        // SELECT * FROM member ;
        List<Member> members = queryFactory
                .selectFrom(member)
                .fetch();

        // SELECT member.name FROM member;
        List<String> memberNames = queryFactory
                .select(member.name)
                .from(member)
                .fetch();
        members.forEach(IO::println);

        Member find = queryFactory
                .selectFrom(member)
//                .where(member.name.eq("hong-gd"))
                .where(member.id.eq(1L))
                .fetchOne();
        IO.println(find);

        // SELECT * FROM member ORDER BY id DESC;
        Member first = queryFactory
                .selectFrom(member)
                .orderBy(member.id.desc())
                .fetchFirst();
        IO.println(first);

        manager.getTransaction().commit();
    }

    private static void insertExam(EntityManager manager) {
        manager.getTransaction().begin();

        Member member01 = new Member("hong-gd");
        Member member02 = new Member("kim-sd");

        manager.persist(member01);
        manager.persist(member02);

        manager.getTransaction().commit();
    }


}
