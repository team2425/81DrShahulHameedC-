import java.util.*;
import java.util.stream.Collectors;

public class StudentPerformanceReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("STUDENT PERFORMANCE REPORT");
        System.out.println("Prepared By : SHAHUL");
        System.out.println("=================================");

        System.out.print("Enter Number of Students : ");
        int n = sc.nextInt();
        sc.nextLine();

        List<Student> records = new ArrayList<>();

        for(int i=0;i<n;i++) {

            System.out.println("\nStudent " + (i+1));

            System.out.print("ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name : ");
            String name = sc.nextLine();

            System.out.print("Department : ");
            String dept = sc.nextLine();

            System.out.print("Marks : ");
            int marks = sc.nextInt();

            boolean qualified = marks >= 50;

            records.add(
                    new Student(
                            id,
                            name,
                            dept,
                            marks,
                            qualified
                    )
            );
            sc.nextLine();
        }

        Set<String> departments =
                records.stream()
                        .map(Student::getDepartment)
                        .collect(Collectors.toCollection(HashSet::new));

        System.out.println("\nDepartments Available");
        departments.forEach(System.out::println);

        Map<String, Long> deptCount =
                records.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment,
                                TreeMap::new,
                                Collectors.counting()));

        System.out.println("\nDepartment Wise Count");

        deptCount.forEach((k,v) ->
                System.out.println(k + " : " + v));

        List<Student> qualifiedStudents =
                records.stream()
                        .filter(Student::isQualified)
                        .collect(Collectors.toList());

        int total =
                qualifiedStudents.stream()
                        .mapToInt(Student::getScore)
                        .sum();

        double avg =
                qualifiedStudents.stream()
                        .mapToInt(Student::getScore)
                        .average()
                        .orElse(0);

        Student topper =
                qualifiedStudents.stream()
                        .max(Comparator.comparing(Student::getScore))
                        .orElse(null);

        System.out.println("\nQualified Students : "
                + qualifiedStudents.size());

        System.out.println("Total Marks : " + total);

        System.out.printf("Average Marks : %.2f%n", avg);

        if(topper != null) {
            System.out.println("Top Performer : "
                    + topper.getName()
                    + " ("
                    + topper.getScore()
                    + ")");
        }

        StudentFilter distinction =
                s -> s.getScore() >= 75;

        System.out.println("\nDistinction Students");

        records.stream()
                .filter(distinction::test)
                .forEach(System.out::println);

        System.out.println("\nRanking");

        records.stream()
                .sorted(
                        Comparator.comparing(
                                Student::getScore)
                                .reversed()
                )
                .forEach(System.out::println);

        sc.close();
    }
}