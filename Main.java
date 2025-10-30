import java.util.*;

class Employee {
    String name;
        int age;
            
                Employee(String name, int age) {
                        this.name = name;
                                this.age = age;
                                    }
                                        
                                            @Override
                                                public String toString() {
                                                        return name + " (" + age + ")";
                                                            }
                                                            }

                                                            public class Main {
                                                                public static void main(String[] args) {
                                                                        List<Employee> employees = new ArrayList<>();
                                                                                employees.add(new Employee("Arjun", 25));
                                                                                        employees.add(new Employee("Neha", 22));
                                                                                                employees.add(new Employee("Rahul", 28));
                                                                                                        
                                                                                                                // Sort by age using lambda
                                                                                                                        employees.sort((e1, e2) -> e1.age - e2.age);
                                                                                                                                
                                                                                                                                        System.out.println("Employees sorted by age:");
                                                                                                                                                employees.forEach(System.out::println);
                                                                                                                                                    }
                                                                                                                                                    }
