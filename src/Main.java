import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static double calculateMaturityValue(double investmentAmount, int yearsInForce) {
        double rate = 1 + 0.08;   // (1 + 0.08) = 8% return
        return investmentAmount * Math.pow(rate, yearsInForce);
    }



    // Method 2: Find high-value policies (> 100000)
    public static void findHighValuePolicies(List<PolicyHolder> listPolicyHolders) {
        System.out.println("\n--- High Value Policies (Investment > 100000) ---");
        for (PolicyHolder ph : listPolicyHolders) {
            if (ph.getInvestmentAmount() > 100000) {
                System.out.println("Policy ID: " + ph.getPolicyId());
                System.out.println("Name: " + ph.getName());
                System.out.println("Amount: " + ph.getInvestmentAmount());
                System.out.println("Years: " + ph.getYearsInForce());
                System.out.println("-----------------------------------");
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<PolicyHolder> policyList = new ArrayList<>();

        int choice = 0;

        while (choice != 4) {
            System.out.println("\n===== POLICY MANAGEMENT MENU =====");
            System.out.println("1. Add Policy Holder");
            System.out.println("2. Calculate Maturity Value");
            System.out.println("3. Find High Value Policies (>100000)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Policy ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Investment Amount: ");
                    double amount = sc.nextDouble();

                    System.out.print("Enter Years in Force: ");
                    int years = sc.nextInt();

                    policyList.add(new PolicyHolder(id, name, amount, years));
                    System.out.println("Policy Holder added successfully!");
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Policy ID for maturity calculation: ");
                    String searchId = sc.nextLine();

                    boolean found = false;
                    for (PolicyHolder ph : policyList) {
                        if (ph.getPolicyId().equalsIgnoreCase(searchId)) {
                            found = true;
                            double mv = calculateMaturityValue(ph.getInvestmentAmount(), ph.getYearsInForce());
                            System.out.println("Maturity Value: " + mv);
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Policy ID not found!");
                    }
                    break;

                case 3:
                    findHighValuePolicies(policyList);
                    break;

                case 4:
                    System.out.println("Exiting the program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }

    }
