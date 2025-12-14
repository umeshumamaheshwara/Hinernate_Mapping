package OneToOne.OneToOneUnidirectional;

import jakarta.persistence.*;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("myPersistenceUnit");

        Scanner sc = new Scanner(System.in);
        boolean flag = true;

        while (flag) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Fetch All Employees");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ===============================
                // CASE 1: INSERT
                // ===============================
                case 1: {
                    EntityManager em = emf.createEntityManager();
                    EntityTransaction tx = em.getTransaction();
                    tx.begin();

                    Employee emp = new Employee();
                    Adhar adhar = new Adhar();

                    System.out.print("Enter Employee Name: ");
                    emp.setEmpName(sc.next());

                    System.out.print("Enter Adhar Number: ");
                    adhar.setAdharNo(sc.nextLong());

                    // Link entities
                    emp.setAdhar(adhar);

                    // Persist employee (cascade saves adhar)
                    em.persist(emp);

                    tx.commit();
                    em.close();

                    System.out.println("Employee inserted successfully!");
                    break;
                }

                // ===============================
                // CASE 2: FETCH ALL
                // ===============================
                case 2: {
                    EntityManager em = emf.createEntityManager();

                    List<Employee> employees =
                            em.createQuery("SELECT e FROM Employee e", Employee.class)
                                    .getResultList();

                    System.out.println("\n===== EMPLOYEE LIST =====");

                    for (Employee e : employees) {
                        System.out.print(
                                "Emp ID   : " + e.getEmpId() +
                                        " | Name : " + e.getEmpName() + "\n"
                        );

                        if (e.getAdhar() != null) {
                            System.out.print(
                                    "   Adhar ID : " + e.getAdhar().getId() +
                                            " | Adhar No : " + e.getAdhar().getAdharNo() + "\n"
                            );
                        } else {
                            System.out.print("   No Adhar linked\n");
                        }

                        System.out.print("----------------------\n");
                    }

                    em.close();
                    break;
                }

                // ===============================
                // CASE 3: EXIT
                // ===============================
                case 3:
                    flag = false;
                    emf.close();
                    System.out.println("Application closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
