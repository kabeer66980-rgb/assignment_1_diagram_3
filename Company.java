import java.util.List;

class Company {
    public void start(List<Employee> employees) {
        for (Employee e : employees) {
            e.doWork();
        }
    }
}
