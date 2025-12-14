package ManyToMany.ManyToManyBidirectional;


import OneToMany.OneToManyBidirectional.Department;
import OneToMany.OneToManyBidirectional.Emp;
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

            System.out.println("\n===== Student Management  =====");
            System.out.println("1. Student Insert");
            System.out.println("2. Fetch All Student");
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


                   Student student = new Student();

                   Course course =  new Course();


                    System.out.print("Enter The Student Name:");
                    String name = sc.next();
                    student.setStudentName(name);


                    System.out.print("Enter the Course: ");
                    String Cname = sc.next();
                    course.setCourseName(Cname);

                    student.addCourse(course);

                    em.persist(course);
                    em.persist(student);

                    tx.commit();
                    em.close();
                    System.out.println("Student inserted successfully!");
                    break;
                }

                // ===============================
                // CASE 2: FETCH ALL Student
                // ===============================
                case 2: {
                    EntityManager em = emf.createEntityManager();

                    List<Student> students =
                            em.createQuery("SELECT s FROM Student s", Student.class)
                                    .getResultList();

                    System.out.println("\n===== STUDENT LIST =====");
                    for (Student s : students) {
                        System.out.println("Student ID   : " + s.getStudentId());
                        System.out.println("Student Name : " + s.getStudentName());

                        for (Course c : s.getCourses()) {
                            System.out.println("   Course ID   : " + c.getCourseId());
                            System.out.println("   Course Name : " + c.getCourseName());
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
