package spring.jpa.jpa02;

import jakarta.persistence.Embeddable;

/*
재사용 가능한 값 타임 class -> 자기 자신이 table이 되는게 아니라, 다른 Entity의 column으로 적용
불변 객체 (setter X) 로 만드는게 좋다
 */
@Embeddable
public record Address(String city, String street, String zipcode) {
    public Address() {
        this(null, null, null);
    }

    @Override
    public String toString() {
        return String.format("city: %s \t Street : %s \t zipcode : %s", city, street, zipcode);
    }
}
