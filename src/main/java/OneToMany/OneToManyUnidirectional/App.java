package OneToMany.OneToManyUnidirectional;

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

            System.out.println("\n===== ORDER MANAGEMENT =====");
            System.out.println("1. Create Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ============================
                // CASE 1: CREATE ORDER
                // ============================
                case 1: {
                    EntityManager em = emf.createEntityManager();
                    EntityTransaction tx = em.getTransaction();
                    tx.begin();

                    System.out.print("Enter Customer Name: ");
                    String cname = sc.next();

                    Order order = new Order(cname);

                    System.out.print("How many items? ");
                    int n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Item Name: ");
                        String iname = sc.next();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        Item item = new Item(iname, price);
                        order.addItem(item);
                    }

                    em.persist(order); // cascade saves items
                    tx.commit();
                    em.close();

                    System.out.println("Order created successfully!");
                    break;
                }

                // ============================
                // CASE 2: VIEW ALL ORDERS
                // ============================
                case 2: {
                    EntityManager em = emf.createEntityManager();

                    List<Order> orders =
                            em.createQuery("SELECT o FROM Order o", Order.class)
                                    .getResultList();

                    System.out.println("\n===== ORDER LIST =====");
                    for (Order o : orders) {
                        System.out.println("Order ID: " + o.getOrderId());
                        System.out.println("Customer: " + o.getCustomerName());

                        for (Item i : o.getItems()) {
                            System.out.println("   Item: " + i.getItemName()
                                    + " | Price: " + i.getPrice());
                        }
                        System.out.println("-------------------------");
                    }

                    em.close();
                    break;
                }

                // ============================
                // CASE 3: EXIT
                // ============================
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
