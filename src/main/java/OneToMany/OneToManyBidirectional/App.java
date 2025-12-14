package OneToMany.OneToManyBidirectional;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("myPersistenceUnit");

        Scanner sc = new Scanner(System.in);
        boolean flag = true;

        while (flag) {

            System.out.println("\n===== USER MANAGEMENT =====");
            System.out.println("1. Dynamic Insert");
            System.out.println("2. Fetch All Users");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ===============================
                // CASE 1: DYNAMIC INSERT
                // ===============================
                case 1: {
                    EntityManager em = emf.createEntityManager();
                    EntityTransaction tx = em.getTransaction();
                    tx.begin();


                   Emp  emp  = new Emp();

                   Department department  = new Department();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.next();
                    emp.setEmpName(name);


                    System.out.print("Enter the Department Name: ");
                    String dname = sc.next();
                    department.setDeptName(dname);




                 department.addEmp(emp);


                    em.persist(department); // cascade saves profile also

                    tx.commit();
                    em.close();
                    System.out.println("Employee inserted successfully!");
                    break;
                }

                // ===============================
                // CASE 2: FETCH ALL USERS
                // ===============================
                case 2: {
                    EntityManager em = emf.createEntityManager();

                    List<Emp> employees =
                            em.createQuery("SELECT u FROM Emp u", Emp.class)
                                    .getResultList();

                    System.out.println("\n===== USER LIST =====");
                    for (Emp u : employees) {
                        System.out.println("Emp ID   : " + u.getEmpId());
                        System.out.println("Emp Name : " + u.getEmpName());

                        if (u.getDepartment() != null) {
                            System.out.println("Dept Id   : " + u.getDepartment().getDeptId());
                            System.out.println("Dname    : " + u.getDepartment().getDeptName());
                        }

                        System.out.println("----------------------");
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
