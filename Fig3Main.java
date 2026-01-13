import java.util.*;

public class Fig3Main {
    public static void main(String[] args) {
        List<Employee> team = new ArrayList<>();
        team.add(new Designer());
        team.add(new Programmer());
        team.add(new Tester());

        Company company = new Company();
        company.start(team);
    }
}
