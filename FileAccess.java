/* Write a Java program that reads sales data from a text file. The program should display the following menu: 
Region
Product
Sales Representative
After the user selects an option, the program should ask for the corresponding value (e.g., region name, product name,
or sales representative name).
The program must then calculate and display the total sales amount for the selected category. */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileAccess {
    public static void main(String[] args) {
        String filePath = "SalesData.txt";
        File file = new File(filePath);
        Scanner menuInput = new Scanner(System.in);
        boolean found = false;

        System.out.println("1. Region");
        System.out.println("2. Product");
        System.out.println("3. Sales Rep");
        System.out.print("Enter your choice: ");
        int choice = menuInput.nextInt();
        menuInput.nextLine();

        String searchValue = "";
        switch (choice) {
            case 1:
                System.out.print("Enter Region name: ");
                searchValue = menuInput.nextLine().trim();
                break;
            case 2:
                System.out.print("Enter Product name: ");
                searchValue = menuInput.nextLine().trim();
                break;
            case 3:
                System.out.print("Enter Sales Representative name: ");
                searchValue = menuInput.nextLine().trim();
                break;
            default:
                System.out.println("Invalid choice.");
                menuInput.close();
                return;
        }

        if (searchValue.isEmpty()) {
            System.out.println("Search value cannot be empty.");
            menuInput.close();
            return;
        }

        Scanner input;
        int grandTotal = 0;

        try {
            input = new Scanner(file);
            String line = input.nextLine(); // skip header line
            while (input.hasNextLine()) {
                line = input.nextLine();
                String[] parts = line.split("\\t");

                String columnValue = "";
                switch (choice) {
                    case 1:
                        columnValue = parts[5].trim();
                        break; // Region
                    case 2:
                        columnValue = parts[1].trim();
                        break; // Product
                    case 3:
                        columnValue = parts[6].trim();
                        break; // SalesRep
                }

                if (columnValue.equalsIgnoreCase(searchValue)) {
                    found = true;
                    int quantity = Integer.parseInt(parts[3].trim());
                    int uPrice = Integer.parseInt(parts[4].trim());
                    int total = quantity * uPrice;
                    grandTotal += total;
                }
            }

            if (found) {
                System.out.println("Total Sales for \"" + searchValue + "\": " + grandTotal);
            } else {
                System.out.println("\"" + searchValue + "\" not found in the records.");
            }

            input.close();
            menuInput.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (NumberFormatException e) {
            System.out.println("Error reading numeric data from file.");
        } finally {
            menuInput.close();
        }
    }
}