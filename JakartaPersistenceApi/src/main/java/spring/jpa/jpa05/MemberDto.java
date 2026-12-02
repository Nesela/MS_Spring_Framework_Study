package spring.jpa.jpa05;

public class MemberDto {
    private String name;
    private String teamName;

    public MemberDto(String name, String teamName) {
        this.name = name;
        this.teamName = teamName;
    }

    @Override
    public String toString() {
        return String.format("name : %s \t teamName : %s", name, teamName);
    }
}
