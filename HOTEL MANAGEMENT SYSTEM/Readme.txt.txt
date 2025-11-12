

# 🏨 Hotel Management System (Java Console App)

## 📋 Overview

This **Hotel Management System** is a **Java console-based application** that helps manage room bookings, food orders, checkouts, and room availability in a hotel.
It supports four types of rooms (Luxury/Deluxe, Single/Double) and saves hotel data between runs using **object serialization**.

---

## ⚙️ Features

✅ **Room Booking**

* Supports 4 types of rooms:

  * Luxury Double Room (AC, Breakfast)
  * Deluxe Double Room (Non-AC)
  * Luxury Single Room (AC, Breakfast)
  * Deluxe Single Room (Non-AC)

✅ **Room Availability**

* Check how many rooms of each type are available.

✅ **Food Ordering**

* Menu includes:

  * Sandwich (₹50)
  * Pasta (₹60)
  * Noodles (₹70)
  * Coke (₹30)
* Multiple items per room supported.

✅ **Checkout and Billing**

* Calculates total room + food charges.
* Deallocates room on checkout.

✅ **Data Persistence**

* Automatically saves all bookings and orders in a file named `backup.dat` using Java serialization.
* Loads data on next startup.


---

## 🧭 Menu Options

When you start the program, you’ll see a menu like this:

```
1. Display room details
2. Display room availability
3. Book
4. Order food
5. Checkout
6. Exit
```

### 📖 Menu Flow

| Option | Description                            |
| ------ | -------------------------------------- |
| 1      | View features and prices of room types |
| 2      | Check room availability                |
| 3      | Book a room                            |
| 4      | Order food for a room                  |
| 5      | Checkout (generate bill and free room) |
| 6      | Save data and exit                     |

---

## 💾 Data Storage

* All hotel data (rooms, customers, food orders) is serialized and stored in **`backup.dat`**.
* When the application starts, it automatically loads saved data (if available).
* On exit, it overwrites `backup.dat` with updated data.

---

## ⚠️ Error Handling

* Handles invalid room numbers and booking conflicts (via custom `NotAvailable` exception).
* Validates user input and provides friendly error messages.

---

## 📚 Concepts Used

* **OOP (Inheritance, Encapsulation)**
* **Exception Handling**
* **Serialization (Object I/O)**
* **File Handling**
* **Array & Collection (ArrayList)**
* **Multithreading (in older version’s write thread)**

---

## ✨ Example Output

```
Enter your choice :
1.Display room details
2.Display room availability
3.Book
4.Order food
5.Checkout
6.Exit

> 3
Choose room type :
1.Luxury Double Room
2.Deluxe Double Room
3.Luxury Single Room
4.Deluxe Single Room

> 1
Choose room number from :
1,2,3,4,5,6,7,8,9,10,
Enter room number: 2

Enter customer name: John
Enter contact number: 9876543210
Enter gender: M
Enter second customer name: Jane
Enter contact number: 9876500000
Enter gender: F

Room Booked ✅
```

