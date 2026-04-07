import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class waterstata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LocalDateTime today = LocalDateTime.now();
        DateTimeFormatter date = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter time = DateTimeFormatter.ofPattern("hh:mm:ss");

        String user_admin = "admin";
        String user_adminpass = "admin123";
        String user_staff = "staff";
        String user_staffpass = "staff123";

        int total_queue = 0;
        int total_money = 0;
        int total_registered = 0;
        int stock = 100;
        String regex = "^[a-zA-Z0-9]{5,}$";

        ArrayList<String> customers = new ArrayList<>();
        ArrayList<Integer> ids = new ArrayList<>();

        while (true) {
            System.out.println("\n============================");
            System.out.println("  WATER REFILLING STATION");
            System.out.println("============================");
            System.out.println("LOG IN AS: ");
            System.out.println("1. Admin");
            System.out.println("2. Staff");
            System.out.println("3. Exit");
            System.out.print("Choice (1-3): ");
            int decision = input.nextInt();
            input.nextLine();

            boolean Admin = false;
            boolean Staff = false;
            String username = "";
            String password = "";

            if (decision == 1 || decision == 2) {
                System.out.print("Enter username: ");
                username = input.nextLine();
                System.out.print("Enter password: ");
                password = input.nextLine();

                if (!username.matches(regex) || !password.matches(regex)) {
                    System.out.println("Invalid username or password");
                    System.out.println("Requirements: a-z, 0-9 and at least 5 characters");
                    continue;
                } else {
                    if (username.equals(user_admin) && password.equals(user_adminpass)) {
                        Admin = true;
                    } else if (username.equals(user_staff) && password.equals(user_staffpass)) {
                        Staff = true;
                    } else {
                        System.out.println("Wrong username or password");
                        continue;
                    }
                }
            } else if (decision == 3) {
                System.out.println(">>> Exiting..");
                System.exit(0);
            } else {
                System.out.println("Invalid Choice, Try Again.");
                continue;
            }

            while (Admin) {
                System.out.println("=================");
                System.out.println("      ADMIN ");
                System.out.println("=================");

                System.out.println("1. Manage Inventory");
                System.out.println("2. View Reports");
                System.out.println("3. View User");
                System.out.println("4. Log out");
                System.out.print("Choice (1-4): ");
                int choice = input.nextInt();
                input.nextLine();

                if (choice == 1) {
                    System.out.println(">>>>>> Current stock: " + stock);
                } else if (choice == 2) {
                    System.out.println(">>>>> Reports");
                    System.out.println("Queue: " + total_queue);
                    System.out.println("Money: " + total_money);
                    System.out.println("Total Registerd: " + total_registered);
                    System.out.println("\nCustomer Records:");
                    for (int i = 0; i < ids.size(); i++) {
                        System.out.println("Customer: " + customers.get(i) + " | Container ID: " + ids.get(i));
                    }
                } else if (choice == 3) {
                    System.out.println(">>>>>> 1 admin and 1 staff active");
                } else if (choice == 4) {
                    System.out.println(">>>>>> Logged out..");
                    Admin = false;
                } else {
                    System.out.println("Invalid Choice, Try Again! ");
                }
            }


            while (Staff) {
                int subtotal = 15;
                int deliv_fee = 10;
                int total;
                int final_id;

                System.out.println("=================");
                System.out.println("      STAFF ");
                System.out.println("=================");

                while (Staff) {
                    total = subtotal;
                    final_id = 0;

                String customer = "";
                while (true) {
                    System.out.print("Customer name: ");
                    customer = input.nextLine();

                    if (customer.matches("[a-zA-Z\\s]+") && !customer.trim().isEmpty()) {
                        break; 
                    } else {
                        System.out.println("Invalid name, try again.");

                    }
                }
                        while(true) {
                            System.out.print("Does the customer have container? (yes/no): ");
                            String container = input.nextLine().trim();

                            if (container.equalsIgnoreCase("yes") || container.equalsIgnoreCase("no")) {
                                String idInput = "";
                                while (true) {
                                    System.out.print((container.equalsIgnoreCase("yes") ? "Enter" : "Add new") + " Number Container ID: ");
                                    idInput = input.nextLine().trim();

                                    if (idInput.matches("[0-9]+")) { 
                                    final_id = Integer.parseInt(idInput); 
                                    break; 
                                    } else {
                                        System.out.println("Invalid input, please enter a number.");
                                    }
                                }

                                if (container.equalsIgnoreCase("yes")) {
                                    if (!ids.contains(final_id)) {
                                        System.out.println("Container ID not found! You must add a new container.");
                                    } else {
                                        int index = ids.indexOf(final_id);
                                        customer = customers.get(index);
                                        System.out.println("Existing customer: " + customer);
                                        break;
                                    }
                                } else { 
                                    if (ids.contains(final_id)) {
                                        System.out.println("Container ID already exists! Try again.");
                                    } else {
                                        ids.add(final_id);
                                        customers.add(customer);
                                        total_registered++;
                                        System.out.println("New container ID successfully added!");
                                        break;
                                    }
                                }
                            } else {
                                System.out.println("Invalid choice, try again.");
                            }
                        }
                        while(true) {
                            System.out.print("Add Service? (yes/no): ");
                            String service = input.nextLine().trim(); 

                            if (service.equalsIgnoreCase("yes")) {
                                System.out.println(">>> Total cost: " + (subtotal + deliv_fee));
                                total += deliv_fee; 
                                break; // 
                            } 
                            else if (service.equalsIgnoreCase("no")) {
                            System.out.println(">>> Total cost: " + subtotal);
                            break;
                            } 
                            else {
                            System.out.println("Invalid input, try again.");
                            }
                        }

                    while (true) {
                        System.out.print("Enter payment: ");
                        int payment = input.nextInt();
                        input.nextLine();

                        if (payment >= total) {
                            System.out.println("Transaction Successfully!");

                            System.out.println("=================");
                            System.out.println("      RECEIPT ");
                            System.out.println("=================");
                            System.out.println("Total: " + total);
                            System.out.println("Amount Payment: " + payment);
                            System.out.println("Change: " + (payment - total));
                            System.out.println("Container ID: " + final_id);
                            System.out.println("Date: " + today.format(date));
                            System.out.println("Time: " + today.format(time));
                            System.out.println("=================");
                            System.out.println(">>>> COMPLETE TRANSACTION");

                            total_queue++;
                            total_money += total;
                            stock -= 1;
                            break;
                        } else {
                            System.out.println("Insufficient funds, try again.");
                        }
                    }
                    while (true) {
                        System.out.println("1. New Customer");
                        System.out.println("2. Log out");
                        System.out.print("Choice (1-2): ");
                        int choices = input.nextInt();
                        input.nextLine();

                        if (choices == 1) {
                            break; 
                        } else if (choices == 2) {
                            Staff = false; 
                            break;
                        } else {
                            System.out.println("Invalid choice! Try again.");
                        }
                        
                    }
            
                    
                }
                
            }
            
        }
    
        
    }
}