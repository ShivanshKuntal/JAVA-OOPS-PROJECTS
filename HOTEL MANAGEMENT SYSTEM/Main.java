import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Food implements Serializable {
    private static final long serialVersionUID = 1L;
    int itemno;
    int quantity;
    float price;

    Food(int itemno, int quantity) {
        if (itemno < 1 || itemno > 4) {
            throw new IllegalArgumentException("Invalid item number: " + itemno);
        }
        this.itemno = itemno;
        this.quantity = quantity;
        switch (itemno) {
            case 1: price = quantity * 50f; break;
            case 2: price = quantity * 60f; break;
            case 3: price = quantity * 70f; break;
            case 4: price = quantity * 30f; break;
        }
    }

    public int getItemno() { return itemno; }
    public int getQuantity() { return quantity; }
    public float getPrice() { return price; }
}

class Singleroom implements Serializable {
    private static final long serialVersionUID = 1L;
    String name;
    String contact;
    String gender;
    ArrayList<Food> food = new ArrayList<>();

    Singleroom() { this.name = ""; }
    Singleroom(String name, String contact, String gender) {
        this.name = name;
        this.contact = contact;
        this.gender = gender;
    }
}

class Doubleroom extends Singleroom implements Serializable {
    private static final long serialVersionUID = 1L;
    String name2;
    String contact2;
    String gender2;

    Doubleroom() {
        this.name = "";
        this.name2 = "";
    }

    Doubleroom(String name, String contact, String gender,
               String name2, String contact2, String gender2) {
        this.name = name;
        this.contact = contact;
        this.gender = gender;
        this.name2 = name2;
        this.contact2 = contact2;
        this.gender2 = gender2;
    }
}

class NotAvailable extends Exception {
    @Override
    public String toString() { return "Not Available !"; }
}

class Holder implements Serializable {
    private static final long serialVersionUID = 1L;
    Doubleroom luxuryDouble[] = new Doubleroom[10]; // rooms 1..10
    Doubleroom deluxeDouble[] = new Doubleroom[20]; // rooms 11..30
    Singleroom luxurySingle[] = new Singleroom[10]; // rooms 31..40
    Singleroom deluxeSingle[] = new Singleroom[20]; // rooms 41..60
}

class Hotel {
    static Holder hotel = new Holder();
    static Scanner sc = new Scanner(System.in);

    // Helpers to map displayed room numbers to internal arrays and indices.
    static boolean isDoubleLuxuryRoomNum(int displayed) { return displayed >= 1 && displayed <= 10; }
    static boolean isDoubleDeluxeRoomNum(int displayed) { return displayed >= 11 && displayed <= 30; }
    static boolean isSingleLuxuryRoomNum(int displayed) { return displayed >= 31 && displayed <= 40; }
    static boolean isSingleDeluxeRoomNum(int displayed) { return displayed >= 41 && displayed <= 60; }

    static void custDetails(int rtype, int index) {
        System.out.print("\nEnter customer name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter contact number: ");
        String contact = sc.nextLine().trim();
        System.out.print("Enter gender: ");
        String gender = sc.nextLine().trim();

        String name2 = null, contact2 = null, gender2 = null;
        if (rtype == 1 || rtype == 2) {
            System.out.print("Enter second customer name: ");
            name2 = sc.nextLine().trim();
            System.out.print("Enter second contact number: ");
            contact2 = sc.nextLine().trim();
            System.out.print("Enter second gender: ");
            gender2 = sc.nextLine().trim();
        }

        switch (rtype) {
            case 1:
                hotel.luxuryDouble[index] = new Doubleroom(name, contact, gender, name2, contact2, gender2);
                break;
            case 2:
                hotel.deluxeDouble[index] = new Doubleroom(name, contact, gender, name2, contact2, gender2);
                break;
            case 3:
                hotel.luxurySingle[index] = new Singleroom(name, contact, gender);
                break;
            case 4:
                hotel.deluxeSingle[index] = new Singleroom(name, contact, gender);
                break;
            default:
                System.out.println("Wrong option");
        }
    }

    static void bookRoom(int rtype) {
        try {
            switch (rtype) {
                case 1:
                    listAvailable("Luxury Double Room", hotel.luxuryDouble, 1);
                    System.out.print("\nEnter room number (1-10): ");
                    int rn1 = Integer.parseInt(sc.nextLine().trim());
                    if (!isDoubleLuxuryRoomNum(rn1)) { System.out.println("Invalid room number"); return; }
                    int idx1 = rn1 - 1;
                    if (hotel.luxuryDouble[idx1] != null) throw new NotAvailable();
                    custDetails(1, idx1);
                    break;
                case 2:
                    listAvailable("Deluxe Double Room", hotel.deluxeDouble, 11);
                    System.out.print("\nEnter room number (11-30): ");
                    int rn2 = Integer.parseInt(sc.nextLine().trim());
                    if (!isDoubleDeluxeRoomNum(rn2)) { System.out.println("Invalid room number"); return; }
                    int idx2 = rn2 - 11;
                    if (hotel.deluxeDouble[idx2] != null) throw new NotAvailable();
                    custDetails(2, idx2);
                    break;
                case 3:
                    listAvailable("Luxury Single Room", hotel.luxurySingle, 31);
                    System.out.print("\nEnter room number (31-40): ");
                    int rn3 = Integer.parseInt(sc.nextLine().trim());
                    if (!isSingleLuxuryRoomNum(rn3)) { System.out.println("Invalid room number"); return; }
                    int idx3 = rn3 - 31;
                    if (hotel.luxurySingle[idx3] != null) throw new NotAvailable();
                    custDetails(3, idx3);
                    break;
                case 4:
                    listAvailable("Deluxe Single Room", hotel.deluxeSingle, 41);
                    System.out.print("\nEnter room number (41-60): ");
                    int rn4 = Integer.parseInt(sc.nextLine().trim());
                    if (!isSingleDeluxeRoomNum(rn4)) { System.out.println("Invalid room number"); return; }
                    int idx4 = rn4 - 41;
                    if (hotel.deluxeSingle[idx4] != null) throw new NotAvailable();
                    custDetails(4, idx4);
                    break;
                default:
                    System.out.println("Enter valid option");
            }
            System.out.println("Room Booked");
        } catch (NotAvailable e) {
            System.out.println(e);
        } catch (NumberFormatException nfe) {
            System.out.println("Invalid input (not a number).");
        } catch (ArrayIndexOutOfBoundsException aob) {
            System.out.println("Invalid room index.");
        } catch (Exception e) {
            System.out.println("Error while booking: " + e.getMessage());
        }
    }

    static <T> void listAvailable(String title, T[] arr, int displayedStart) {
        System.out.println("\nAvailable " + title + " :");
        boolean any = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null) {
                System.out.print((displayedStart + i) + ", ");
                any = true;
            }
        }
        if (!any) System.out.println("None");
        else System.out.println();
    }

    static void features(int i) {
        switch (i) {
            case 1: System.out.println("Number of double beds : 1\nAC : Yes\nFree breakfast : Yes\nCharge per day:4000 "); break;
            case 2: System.out.println("Number of double beds : 1\nAC : No\nFree breakfast : Yes\nCharge per day:3000  "); break;
            case 3: System.out.println("Number of single beds : 1\nAC : Yes\nFree breakfast : Yes\nCharge per day:2200  "); break;
            case 4: System.out.println("Number of single beds : 1\nAC : No\nFree breakfast : Yes\nCharge per day:1200 "); break;
            default: System.out.println("Enter valid option"); break;
        }
    }

    static void availability(int i) {
        int count = 0;
        switch (i) {
            case 1: for (Doubleroom d : hotel.luxuryDouble) if (d == null) count++; break;
            case 2: for (Doubleroom d : hotel.deluxeDouble) if (d == null) count++; break;
            case 3: for (Singleroom s : hotel.luxurySingle) if (s == null) count++; break;
            case 4: for (Singleroom s : hotel.deluxeSingle) if (s == null) count++; break;
            default: System.out.println("Enter valid option"); return;
        }
        System.out.println("Number of rooms available : " + count);
    }

    static void bill(int rnIndex, int rtype) {
        double amount = 0;
        String list[] = {"Sandwich", "Pasta", "Noodles", "Coke"};
        System.out.println("\n*******\n Bill:-\n*******\n");

        try {
            switch (rtype) {
                case 1:
                    amount += 4000;
                    System.out.println("Room Charge - " + 4000);
                    System.out.println("\nFood Charges:- ");
                    printFoodList(hotel.luxuryDouble[rnIndex].food, list);
                    for (Food f : hotel.luxuryDouble[rnIndex].food) amount += f.getPrice();
                    break;
                case 2:
                    amount += 3000;
                    System.out.println("Room Charge - " + 3000);
                    System.out.println("\nFood Charges:- ");
                    printFoodList(hotel.deluxeDouble[rnIndex].food, list);
                    for (Food f : hotel.deluxeDouble[rnIndex].food) amount += f.getPrice();
                    break;
                case 3:
                    amount += 2200;
                    System.out.println("Room Charge - " + 2200);
                    System.out.println("\nFood Charges:- ");
                    printFoodList(hotel.luxurySingle[rnIndex].food, list);
                    for (Food f : hotel.luxurySingle[rnIndex].food) amount += f.getPrice();
                    break;
                case 4:
                    amount += 1200;
                    System.out.println("Room Charge - " + 1200);
                    System.out.println("\nFood Charges:- ");
                    printFoodList(hotel.deluxeSingle[rnIndex].food, list);
                    for (Food f : hotel.deluxeSingle[rnIndex].food) amount += f.getPrice();
                    break;
                default:
                    System.out.println("Not valid");
                    return;
            }
        } catch (NullPointerException npe) {
            System.out.println("No food records or room not booked.");
        }

        System.out.println("\nTotal Amount- " + amount);
    }

    static void printFoodList(ArrayList<Food> foods, String[] list) {
        if (foods == null || foods.isEmpty()) {
            System.out.println("No orders.");
            return;
        }
        System.out.println("Item   Quantity    Price");
        System.out.println("-------------------------");
        String format = "%-10s%-10s%-10s%n";
        for (Food obb : foods) {
            int idx = obb.getItemno() - 1;
            String name = (idx >= 0 && idx < list.length) ? list[idx] : "Unknown";
            System.out.printf(format, name, obb.getQuantity(), obb.getPrice());
        }
    }

    static void deallocate(int rnIndex, int rtype) {
        char w;
        switch (rtype) {
            case 1:
                if (hotel.luxuryDouble[rnIndex] == null) { System.out.println("Empty Already"); return; }
                System.out.println("Room used by " + hotel.luxuryDouble[rnIndex].name);
                break;
            case 2:
                if (hotel.deluxeDouble[rnIndex] == null) { System.out.println("Empty Already"); return; }
                System.out.println("Room used by " + hotel.deluxeDouble[rnIndex].name);
                break;
            case 3:
                if (hotel.luxurySingle[rnIndex] == null) { System.out.println("Empty Already"); return; }
                System.out.println("Room used by " + hotel.luxurySingle[rnIndex].name);
                break;
            case 4:
                if (hotel.deluxeSingle[rnIndex] == null) { System.out.println("Empty Already"); return; }
                System.out.println("Room used by " + hotel.deluxeSingle[rnIndex].name);
                break;
            default:
                System.out.println("\nEnter valid option : ");
                return;
        }

        System.out.println("Do you want to checkout ?(y/n)");
        w = sc.nextLine().trim().isEmpty() ? 'n' : sc.nextLine().trim().charAt(0);
        if (w == 'y' || w == 'Y') {
            bill(rnIndex, rtype);
            switch (rtype) {
                case 1: hotel.luxuryDouble[rnIndex] = null; break;
                case 2: hotel.deluxeDouble[rnIndex] = null; break;
                case 3: hotel.luxurySingle[rnIndex] = null; break;
                case 4: hotel.deluxeSingle[rnIndex] = null; break;
            }
            System.out.println("Deallocated successfully");
        }
    }

    static void order(int rnIndex, int rtype) {
        try {
            System.out.println("\n==========\n   Menu:  \n==========\n\n1.Sandwich\tRs.50\n2.Pasta\t\tRs.60\n3.Noodles\tRs.70\n4.Coke\t\tRs.30\n");
            while (true) {
                System.out.print("Enter item number (or 0 to finish): ");
                int i = Integer.parseInt(sc.nextLine().trim());
                if (i == 0) break;
                System.out.print("Quantity- ");
                int q = Integer.parseInt(sc.nextLine().trim());
                Food f = new Food(i, q);
                switch (rtype) {
                    case 1: hotel.luxuryDouble[rnIndex].food.add(f); break;
                    case 2: hotel.deluxeDouble[rnIndex].food.add(f); break;
                    case 3: hotel.luxurySingle[rnIndex].food.add(f); break;
                    case 4: hotel.deluxeSingle[rnIndex].food.add(f); break;
                    default: System.out.println("Invalid room type"); return;
                }
                System.out.print("Do you want to order anything else ? (y/n): ");
                String wish = sc.nextLine().trim();
                if (!(wish.equalsIgnoreCase("y"))) break;
            }
        } catch (NullPointerException e) {
            System.out.println("\nRoom not booked");
        } catch (NumberFormatException nfe) {
            System.out.println("Bad input, order cancelled.");
        } catch (IllegalArgumentException iae) {
            System.out.println("Invalid item: " + iae.getMessage());
        }
    }

    // Save and load helpers
    static final String BACKUP_FILE = "backup.dat";

    static void saveState() {
        try (FileOutputStream fout = new FileOutputStream(BACKUP_FILE);
             ObjectOutputStream oos = new ObjectOutputStream(fout)) {
            oos.writeObject(hotel);
            oos.flush();
            System.out.println("State saved to " + BACKUP_FILE);
        } catch (IOException e) {
            System.out.println("Error saving state: " + e.getMessage());
        }
    }

    static void loadState() {
        File f = new File(BACKUP_FILE);
        if (!f.exists()) return;
        try (FileInputStream fin = new FileInputStream(f);
             ObjectInputStream ois = new ObjectInputStream(fin)) {
            Object obj = ois.readObject();
            if (obj instanceof Holder) hotel = (Holder) obj;
            System.out.println("State loaded from " + BACKUP_FILE);
        } catch (Exception e) {
            System.out.println("Could not load state: " + e.getMessage());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Hotel.loadState();
        Scanner sc = Hotel.sc;
        char wish = 'y';
        try {
            mainLoop:
            do {
                System.out.println("\nEnter your choice :\n1.Display room details\n2.Display room availability \n3.Book\n4.Order food\n5.Checkout\n6.Exit\n");
                String raw = sc.nextLine().trim();
                if (raw.isEmpty()) continue;
                int ch;
                try {
                    ch = Integer.parseInt(raw);
                } catch (NumberFormatException nfe) {
                    System.out.println("Invalid choice");
                    continue;
                }
                switch (ch) {
                    case 1:
                        System.out.println("\nChoose room type :\n1.Luxury Double Room \n2.Deluxe Double Room \n3.Luxury Single Room \n4.Deluxe Single Room\n");
                        Hotel.features(Integer.parseInt(sc.nextLine().trim()));
                        break;
                    case 2:
                        System.out.println("\nChoose room type :\n1.Luxury Double Room \n2.Deluxe Double Room \n3.Luxury Single Room\n4.Deluxe Single Room\n");
                        Hotel.availability(Integer.parseInt(sc.nextLine().trim()));
                        break;
                    case 3:
                        System.out.println("\nChoose room type :\n1.Luxury Double Room \n2.Deluxe Double Room \n3.Luxury Single Room\n4.Deluxe Single Room\n");
                        Hotel.bookRoom(Integer.parseInt(sc.nextLine().trim()));
                        break;
                    case 4:
                        System.out.print("Room Number - ");
                        int ch2 = Integer.parseInt(sc.nextLine().trim());
                        if (ch2 > 60 || ch2 <= 0) System.out.println("Room doesn't exist");
                        else if (Hotel.isSingleDeluxeRoomNum(ch2)) Hotel.order(ch2 - 41, 4);
                        else if (Hotel.isSingleLuxuryRoomNum(ch2)) Hotel.order(ch2 - 31, 3);
                        else if (Hotel.isDoubleDeluxeRoomNum(ch2)) Hotel.order(ch2 - 11, 2);
                        else if (Hotel.isDoubleLuxuryRoomNum(ch2)) Hotel.order(ch2 - 1, 1);
                        else System.out.println("Room doesn't exist");
                        break;
                    case 5:
                        System.out.print("Room Number - ");
                        int ch3 = Integer.parseInt(sc.nextLine().trim());
                        if (ch3 > 60 || ch3 <= 0) System.out.println("Room doesn't exist");
                        else if (Hotel.isSingleDeluxeRoomNum(ch3)) Hotel.deallocate(ch3 - 41, 4);
                        else if (Hotel.isSingleLuxuryRoomNum(ch3)) Hotel.deallocate(ch3 - 31, 3);
                        else if (Hotel.isDoubleDeluxeRoomNum(ch3)) Hotel.deallocate(ch3 - 11, 2);
                        else if (Hotel.isDoubleLuxuryRoomNum(ch3)) Hotel.deallocate(ch3 - 1, 1);
                        else System.out.println("Room doesn't exist");
                        break;
                    case 6:
                        break mainLoop;
                    default:
                        System.out.println("Invalid option");
                }

                System.out.println("\nContinue : (y/n)");
                String cont = sc.nextLine().trim();
                if (!cont.isEmpty()) wish = cont.charAt(0);
                else wish = 'n';
            } while (wish == 'y' || wish == 'Y');

        } finally {
            // Always save and close scanner
            Hotel.saveState();
            sc.close();
        }
    }
}
