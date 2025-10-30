import java.util.*;
import java.util.stream.*;

class Student {
    String name;
        double marks;
            
                Student(String name, double marks) {
                        this.name = name;
                                this.marks = marks;
                                    }
                                        
                                            @Override
                                                public String toString() {
                                                        return name + " (" + marks + ")";
                                                            }
                                                            }

                                                            public class Main1 {
                                                                public static void main(String[] args) {
                                                                        List<Student> students = Arrays.asList(
                                                                                    new Student("Aman", 85),
                                                                                                new Student("Riya", 92),
                                                                                                            new Student("Karan", 78),
                                                                                                                        new Student("Simran", 90)
                                                                                                                                );

                                                                                                                                        // Filter students with marks >= 80 and sort by marks descending
                                                                                                                                                List<Student> filteredSorted = students.stream()
                                                                                                                                                            .filter(s -> s.marks >= 80)
                                                                                                                                                                        .sorted((s1, s2) -> Double.compare(s2.marks, s1.marks))
                                                                                                                                                                                    .collect(Collectors.toList());

                                                                                                                                                                                            System.out.println("Filtered & Sorted Students:");
                                                                                                                                                                                                    filteredSorted.forEach(System.out::println);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        }
