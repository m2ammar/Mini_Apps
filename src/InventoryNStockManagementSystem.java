import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class InventoryNStockManagementSystem {
    static ArrayList<String> productName = new ArrayList<>();
    static ArrayList<Integer> productQuantity = new ArrayList<>();
    static ArrayList<Double> productPrice = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Stock Management and Inventory System!");
        System.out.println("By Muhammad Ammar Saleem");
        System.out.println("Created on 11/12/2025");

        System.out.println("\nAdd Product");
        System.out.println("Update Quantity");
        System.out.println("View Product");
        System.out.println("Delete Product");
        System.out.println("Search Product");
        System.out.println("Sort Product");
        System.out.println("Save to File");
        System.out.println("Load from File");
        System.out.println("Exit");


        String choice;
        while (true) {
            System.out.println("Enter what you want to do");
            choice = sc.nextLine().replaceAll("\\s+", "");//replaceAll = remove space
            if (choice.equalsIgnoreCase("AddProduct")) {
                addProduct(sc);
            } else if (choice.equalsIgnoreCase("UpdateQuantity")) {
                updateQuantity(sc);
            } else if (choice.equalsIgnoreCase("ViewProduct")) {
                viewProduct(sc);
            } else if (choice.equalsIgnoreCase("DeleteProduct")) {
                deleteProduct(sc);
            } else if (choice.equalsIgnoreCase("SearchProduct")) {
                searchProduct(sc);
            } else if (choice.equalsIgnoreCase("SortProduct")) {
                sortProduct();
            } else if (choice.equalsIgnoreCase("SaveToFile")) {
                try {
                    saveToFile();
                } catch (java.io.IOException e) {
                    System.out.println("Error saving file: " + e.getMessage());
                }
            } else if (choice.equalsIgnoreCase("LoadFromFile")) {
                loadFromFile();
            } else if (choice.equalsIgnoreCase("Exit")) {
                System.out.println("Thank you! for using Stock Management & Inventory System");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }




    public static void addProduct(Scanner sc){

        System.out.println("Name of Product");
        String product=sc.nextLine();

        System.out.println("Enter Quantity (Kg)");
        int quantity=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Price");
        Double price=sc.nextDouble();
        sc.nextLine();

        productName.add(product);
        productQuantity.add(quantity);
        productPrice.add(price);

        System.out.println("You have the "+product+" Successfully");
    }

    public static void updateQuantity(Scanner sc){

        System.out.println("Enter a Product you want to update the quantity of");
        String update=sc.nextLine();

        if(productName.contains(update)){
            int index=productName.indexOf(update);

            System.out.println("you wanna add Quantity or Subtract");
            String operation=sc.nextLine();

            if(operation.equalsIgnoreCase("add")){
                System.out.println("Enter the quantity you wanna add");
                int quantity=sc.nextInt();
                sc.nextLine();
                productQuantity.set(index, productQuantity.get(index) + quantity);

            }else if(operation.equalsIgnoreCase("Subtract")){
                System.out.println("Enter quantity you wanna subtract");
                int quantity2=sc.nextInt();
                sc.nextLine();
                productQuantity.set(index, productQuantity.get(index) - quantity2);

            }else{
                System.out.println("Invalid Operation");
            }
        }else {
            System.out.println("Product not found!");
        }

    }

    public static void viewProduct(Scanner sc){

        System.out.println("Enter the product you wanna view");
        String view=sc.nextLine();

        if(productName.isEmpty()){
            System.out.println("No Product is found");
        }else if(productName.contains(view)){
            int index=productName.indexOf(view);

            System.out.println("Product: "+productName.get(index)+
                    "\n Quantity: "+productQuantity.get(index)+
                    "\n Price: "+productPrice.get(index));
        }else{
            System.out.println("Product not found");
        }
    }

    public static void deleteProduct(Scanner sc){

        System.out.println("Enter the name of product you wanna delete");
        String name=sc.nextLine();

        if(productName.contains(name)){
            int index=productName.indexOf(name);
            productName.remove(index);
            productPrice.remove(index);
            productQuantity.remove(index);
        }else{
            System.out.println("Product not found!");
        }
    }

    public static void searchProduct(Scanner sc){
        viewProduct(sc);
    }

    public static void sortProduct(){

        for(int i = 0; i < productName.size() - 1; i++){
            for(int j = i + 1; j < productName.size(); j++){
                if(productName.get(i).compareToIgnoreCase(productName.get(j)) > 0){

                    // Swap names
                    String tempName = productName.get(i);
                    productName.set(i, productName.get(j));
                    productName.set(j, tempName);

                    //quantities
                    int tempQty = productQuantity.get(i);
                    productQuantity.set(i, productQuantity.get(j));
                    productQuantity.set(j, tempQty);

                    // Swap prices
                    double tempPrice = productPrice.get(i);
                    productPrice.set(i, productPrice.get(j));
                    productPrice.set(j, tempPrice);
                }
            }
        }

    }

    public static void saveToFile() throws java.io.IOException{

        FileWriter writer= new FileWriter("friends.txt");

        for(int i=0; i<productName.size(); i++){
            writer.write(productName.get(i)+", "+productQuantity.get(i)+", "+productPrice.get(i)+"\n");
        }writer.close();
        System.out.println("Inventory Saved Successfully");
    }

    public static void loadFromFile(){

        try {
            // Open the file for reading
            java.io.FileReader fr = new java.io.FileReader("friends.txt");
            java.io.BufferedReader reader = new java.io.BufferedReader(fr);

            // Clear old data
            productName.clear();
            productQuantity.clear();
            productPrice.clear();

            String line;

            // Read each line
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // split by comma
                productName.add(parts[0].trim()); // name
                productQuantity.add(Integer.parseInt(parts[1].trim())); // quantity
                productPrice.add(Double.parseDouble(parts[2].trim())); // price
            }

            reader.close(); // close file
            System.out.println("Inventory loaded successfully!");

        }catch (java.io.IOException e) {
            System.out.println("Error: File not found or cannot read");
        }
    }
}
