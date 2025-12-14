package OneToOne.OneToOneBidirectional;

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

                    User user = new User();
                    UserProfile profile = new UserProfile();

                    System.out.print("Enter User Name: ");
                    String name = sc.next();
                    user.setUserName(name);

                    System.out.print("Enter Address: ");
                    String address = sc.next();
                    profile.setAddress(address);

                    System.out.print("Enter Phone: ");
                    long phone = sc.nextLong();
                    profile.setPhone(phone);

                    // bidirectional linking
                    user.setUserProfile(profile);
                    profile.setUser(user);

                    em.persist(user); // cascade saves profile also

                    tx.commit();
                    em.close();

                    System.out.println("User inserted successfully!");
                    break;
                }

                // ===============================
                // CASE 2: FETCH ALL USERS
                // ===============================
                case 3: {
                    EntityManager em = emf.createEntityManager();

                    List<User> users =
                            em.createQuery("SELECT u FROM User u", User.class)
                                    .getResultList();

                    System.out.println("\n===== USER LIST =====");
                    for (User u : users) {
                        System.out.println("User ID   : " + u.getUserId());
                        System.out.println("User Name : " + u.getUserName());

                        if (u.getUserProfile() != null) {
                            System.out.println("Address   : " + u.getUserProfile().getAddress());
                            System.out.println("Phone     : " + u.getUserProfile().getPhone());
                        }

                        System.out.println("----------------------");
                    }

                    em.close();
                    break;
                }

                // ===============================
                // CASE 4: EXIT
                // ===============================
                case 4:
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
