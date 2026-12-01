import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
//        Product p1 = new Product("Tea",10.5, 5);
//        Product p2 = new Product(p1);
//        p2.name = "Coffee";
//        Product p2 = new Product("Samosa",20, 15);

        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    // TODO: if the array is full (count is 10), print a message
                    // TODO: else if price <= 0 or quantity < 0, print an error message
                    // TODO: otherwise create the Product with the parameterized
                    //       constructor, store it at products[count] and increase count
                    if (count == 10){
                        System.out.println("Products are full. Cannot add a new Product");
                    } else if (price <=0 || quantity < 0) {
                        System.out.println("Invalid Price or Quantity. Please Retry!");
                    } else {
                        Product p = new Product(name,price,quantity);
                        products[count] = p;
                        count++;
                    }
                    break;
                case 2:
                    // TODO: if count is 0 print a message, otherwise loop from 0 to
                    //       count - 1 and call display() on each product
                    //       (print the number i + 1 before each one)
                    if (products.length == 0){
                        System.out.println("No Products Available at the moment!");
                    } else {
                        for (int i=0; i< products.length; i++){
                            if(products[i] == null) break;
                            System.out.println(i +1);
                            products[i].display();
                        }
                    }
                    break;
                case 3:
                    // TODO: loop over the stored products, add up stockValue()
                    //       and print the total (message if count is 0)
                    double stockValue = 0.0;
                    for (Product p: products){
                        if(p == null){
                            break;
                        }
                        stockValue += (p.price * p.quantity);
                    }
                    if(stockValue == 0.0){
                        System.out.println("Stock Value is 0");
                    } else {
                        System.out.println("Total Stock value : "+ stockValue);
                    }
                    break;
                case 4:
                    // TODO: calculate the average price as a double and print it
                    //       also print it rounded down using an explicit cast
                    double avg = 0.0;
                    double sumOfPrices = 0.0;
                    for (Product p: products){
                        if(p == null){
                            break;
                        }
                        sumOfPrices += p.price;
                    }
                    avg = sumOfPrices/count;
                    System.out.println("Average Price of products: "+ avg);
                    System.out.println("Rounded average: "+ (int)avg);
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
                    // TODO: check num is between 1 and count and extra is above 0,
                    //       otherwise print an error; then add extra to the quantity
                    //       of products[num - 1]
                    if (num >= 1 && num <= count && extra > 0){
                        Product p = products[num -1];
                        p.quantity += extra;
                    } else {
                        System.out.println("Invalid Product Number or qunatity to add Please retry!");
                    }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    // TODO: check n is between 1 and count (and the array is not full)
                    // TODO: create a copy of products[n - 1] with the copy constructor,
                    //       add " (copy)" to the copy's name, store it at
                    //       products[count] and increase count
                    if ( n >= 1 && n < count && count != 10){
                       Product copyProduct = new Product(products[n-1]);
                       copyProduct.name = copyProduct.name + " (copy) ";
                       products[count] = copyProduct;
                       count++;
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }
}