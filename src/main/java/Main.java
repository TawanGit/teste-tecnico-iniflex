import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.text.NumberFormat;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Employee> initialList = Arrays.asList(
                new Employee("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operator"),
                new Employee("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operator"),
                new Employee("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordinator"),
                new Employee("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Director"),
                new Employee("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Receptionist"),
                new Employee("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operator"),
                new Employee("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Accountant"),
                new Employee("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Manager"),
                new Employee("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Electrician"),
                new Employee("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Manager")
        );

        List<Employee> employees = new ArrayList<>(initialList);

        employees.removeIf(e -> e.getName().equalsIgnoreCase("João"));

        System.out.println("==== Employee List ====");
        employees.forEach(System.out::println);

        employees.forEach(e -> e.setSalary(e.getSalary().multiply(BigDecimal.valueOf(1.1))));

        Map<String, List<Employee>> byRole = employees.stream()
                .collect(Collectors.groupingBy(Employee::getRole));

        System.out.println("\n==== Employees Grouped by Role ====");
        byRole.forEach((role, group) -> {
            System.out.println(role + ":");
            group.forEach(System.out::println);
        });

        System.out.println("\n==== Employees with Birthdays in October and December ====");
        employees.stream()
                .filter(e -> {
                    int month = e.getBirthDate().getMonthValue();
                    return month == 10 || month == 12;
                })
                .forEach(System.out::println);

        Employee oldestEmployee = employees.stream()
                .min(Comparator.comparing(Employee::getBirthDate))
                .orElse(null);

        if (oldestEmployee != null) {
            int age = Period.between(oldestEmployee.getBirthDate(), LocalDate.now()).getYears();
            System.out.println("\nOldest Employee: " + oldestEmployee.getName() + " - " + age + " years old");
        }

        System.out.println("\n==== Alphabetical Order ====");
        employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::println);

        BigDecimal totalSalaries = employees.stream()
                .map(Employee::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        System.out.println("\nTotal Salaries: " + currencyFormat.format(totalSalaries));

        BigDecimal minimumWage = new BigDecimal("1212.00");
        System.out.println("\n==== Salary Minimum Wage Equivalents ====");
        employees.forEach(e -> {
            BigDecimal equivalent = e.getSalary().divide(minimumWage, 2, BigDecimal.ROUND_HALF_UP);
            System.out.println(e.getName() + " - " + equivalent + " minimum wages");
        });
    }
}
