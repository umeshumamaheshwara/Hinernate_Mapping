package ManyToMany.ManyToManyUnidirectional;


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

            System.out.println("\n===== Role Management  =====");
            System.out.println("1.  Insert");
            System.out.println("2. Fetch All ");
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

                    Person person = new Person();

                    System.out.print("Enter The Name: ");
                    person.setPersonName(sc.next());

                    System.out.print("How many Roles? ");
                    int n = sc.nextInt();

                    for (int i = 1; i <= n; i++) {
                        Role role = new Role();

                        System.out.print("Enter Role " + i + ": ");
                        role.setRoleName(sc.next());

                        person.addRole(role);
                        em.persist(role);
                    }

                    em.persist(person);

                    tx.commit();
                    em.close();

                    System.out.println("Inserted successfully!");
                    break;
                }

                // ===============================
                // CASE 2: FETCH ALL
                // ===============================
                case 2: {
                    EntityManager em = emf.createEntityManager();

                    List<Person> persons =
                            em.createQuery(
                                    "SELECT DISTINCT p FROM Person p LEFT JOIN FETCH p.roles",
                                    Person.class
                            ).getResultList();

                    System.out.print("\n===== PERSON LIST =====\n");

                    for (Person p : persons) {

                        System.out.print("Person ID   : " + p.getPersonId() + " | Person Name : " + p.getPersonName() + "\n");

                        if (p.getRoles() != null && !p.getRoles().isEmpty()) {
                            for (Role r : p.getRoles()) {
                                System.out.print(
                                        "   Role ID   : " + r.getRoleId() +
                                                " | Role Name : " + r.getRoleName() + "\n"
                                );
                            }
                        } else {
                            System.out.print("   No roles assigned\n");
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
