# OOP Lab Assignment: Cinema Hall

## Instructions

Write the `User`, `Ticket` and `Hall` classes. The instructor provides the `Main` class, which uses your classes as shown in the UML and must work without any change.

- Use the class, field and method names in the UML **exactly** as they appear.
- Use arrays to store objects. Collection classes such as `ArrayList` are **not** allowed.
- `if` / `else` statements and loops are enough. Do not use inheritance, interfaces or exceptions.
- Fields must be `private`. `static final` constants must be `public`.
- Print the messages exactly as written in this document.

## UML Class Diagram

The program has four classes: `Hall`, `Ticket`, `User` and `Main`. `+` means public and `-` means private. Fields marked `{static, final}` are constants.

![UML Class Diagram](uml.png)

### Main

```
+ main(args : String[]) : void
```

### Hall

```
+ SEAT_COUNT : int = 10 {static, final}
- hallNo : int
- movieName : String
- seats : Ticket[]

+ Hall(hallNo : int, movieName : String)
+ getHallNo() : int
+ setHallNo(hallNo : int) : void
+ getMovieName() : String
+ setMovieName(movieName : String) : void
+ getSeats() : Ticket[]
+ isSeatEmpty(seatNo : int) : boolean
+ buyTicket(u : User, seatNo : int, option : int) : boolean
+ cancelTicket(seatNo : int) : boolean
+ printSeats() : void
+ findByUserName(name : String) : Ticket
+ getEmptySeatCount() : int
+ getTotalIncome() : double
+ getAveragePrice() : double
+ getSeniorTicketCount() : int
```

### Ticket

```
+ PRICE_PLAIN : double = 100.0 {static, final}
+ PRICE_POPCORN : double = 150.0 {static, final}
+ PRICE_POPCORN_DRINK : double = 190.0 {static, final}
+ SENIOR_DISCOUNT : double = 0.5 {static, final}
- user : User
- seatNo : int
- option : int
- price : double

+ Ticket(user : User, seatNo : int, option : int)
+ getUser() : User
+ getSeatNo() : int
+ getOption() : int
+ getPrice() : double
- calculatePrice() : double
+ getOptionName() : String
+ getInfo() : String
```

### User

```
- name : String
- surname : String
- age : int

+ User(name : String, surname : String, age : int)
+ getName() : String
+ setName(name : String) : void
+ getSurname() : String
+ setSurname(surname : String) : void
+ getAge() : int
+ setAge(age : int) : void
```

### Relationships

- **Hall ◇— Ticket (aggregation, 1 to 0..SEAT_COUNT, role: seats):** A hall holds up to `SEAT_COUNT` (10) tickets in a `Ticket[]` array.
- **Ticket → User (association, 0..\* to 1, role: user):** Each ticket holds the user who bought it.
- **Hall ⇢ User (dependency, «uses»):** The `buyTicket` method takes a `User` as a parameter.
- **Main ⇢ Hall, User (dependency, «uses»):** `Main` creates and uses objects of these classes.

## Ticket Options and Rules

A user chooses one of four options when buying a ticket. Only option 4 has a discount.

| Option | Name | Price (TL) | Condition |
|---|---|---|---|
| 1 | Without Popcorn | 100 | None |
| 2 | With Popcorn | 150 | None |
| 3 | With Popcorn + Drink | 190 | None |
| 4 | 65 and Over | 50 (50% off the 100 TL price) | The user's age must be 65 or more |

**Rules:**

- Each hall has 10 seats, numbered 1 to 10.
- A seat that is already taken cannot be sold again.
- A user younger than 65 cannot choose option 4.
- Options 1, 2 and 3 never get a discount, whatever the age of the user.

## User Class

Stores the name, surname and age of a person who buys a ticket. It only needs the constructor and the getters and setters shown in the UML.

## Ticket Class

Represents one sold ticket: the user, the seat, the chosen option and the price.

The price depends only on the option (see the table above). Option 4 costs 50% of the option 1 price. Keep the prices and the discount rate in the constants shown in the UML.

The price is set when the ticket is created. There is no `setPrice`.

| Method | What it must do |
|---|---|
| `Ticket(user, seatNo, option)` | Creates the ticket and sets its price. |
| `getUser()`, `getSeatNo()`, `getOption()`, `getPrice()` | Return the stored values. |
| `calculatePrice()` | Private. Returns the price of the chosen option. |
| `getOptionName()` | Returns the name of the option as in the table above. For option 4 it returns `65 and Over (50% off)`. |
| `getInfo()` | Returns the ticket information as one line of text, in the format below. |

Format of the text returned by `getInfo()`:

```
Ali Yilmaz (age 30) | With Popcorn | 150.0 TL
```

## Hall Class

Holds the seats of one hall. A seat is empty until a ticket is sold for it. Seats are numbered 1 to 10 (`SEAT_COUNT`). A new hall has all seats empty.

| Method | What it must do |
|---|---|
| `Hall(hallNo, movieName)` | Creates a hall with all seats empty. |
| Getters and setters | Standard, as in the UML. |
| `isSeatEmpty(seatNo)` | Returns `true` if no ticket is sold for the seat. Returns `false` if the seat is taken or the number is not between 1 and 10. |
| `buyTicket(u, seatNo, option)` | Sells a ticket and returns `true`. If a check below fails, it prints the error message and returns `false`. |
| `cancelTicket(seatNo)` | Makes the seat empty and returns `true`. Returns `false` if the number is invalid or the seat is already empty. |
| `printSeats()` | Prints the hall title and every seat, in the format below. |
| `findByUserName(name)` | Returns the first ticket whose user has the first name `name` (upper and lower case do not matter). Returns `null` if there is none. |
| `getEmptySeatCount()` | Returns the number of empty seats. |
| `getTotalIncome()` | Returns the sum of the prices of the sold tickets. |
| `getAveragePrice()` | Returns the average price of the sold tickets. Returns 0 if no ticket is sold. |
| `getSeniorTicketCount()` | Returns the number of tickets sold with option 4. |

### `buyTicket` checks

`buyTicket` makes these checks **in this order**:

1. The seat number is not between 1 and 10: `Error: Seat number must be between 1 and 10.`
2. The option is not between 1 and 4: `Error: Option must be between 1 and 4.`
3. The seat is taken: `Error: Seat 1 is already taken.`
4. The option is 4 and the user is under 65: `Error: Mehmet is under 65 and cannot choose option 4.`

The seat number and the user's name in these messages change according to the call. If all checks pass, it sells the ticket and prints `Ticket purchased -> Seat 1: ` followed by the text returned by `getInfo()`.

### `printSeats` format

```
=== Hall 1 - Interstellar ===
Seat 1: Ali Yilmaz (age 30) | With Popcorn | 150.0 TL
Seat 2: EMPTY
```

The title has the hall number and the movie name. Every seat from 1 to `SEAT_COUNT` gets one line: the ticket information, or `EMPTY`.

## Examples

### Test 1

```java
Hall hall = new Hall(2, "Inception");
User elif = new User("Elif", "Sahin", 40);
User omer = new User("Omer", "Koc", 72);

System.out.println(hall.buyTicket(elif, 3, 1));
System.out.println(hall.buyTicket(omer, 7, 3));
System.out.println(hall.buyTicket(elif, 0, 1));
System.out.println(hall.buyTicket(elif, 11, 9));
System.out.println(hall.buyTicket(elif, 4, 0));
System.out.println(hall.buyTicket(omer, 3, 4));
System.out.println(hall.buyTicket(elif, 3, 4));
System.out.println(hall.buyTicket(elif, 8, 4));
System.out.println(hall.getEmptySeatCount());
```

**Result:**

```
Ticket purchased -> Seat 3: Elif Sahin (age 40) | Without Popcorn | 100.0 TL
true
Ticket purchased -> Seat 7: Omer Koc (age 72) | With Popcorn + Drink | 190.0 TL
true
Error: Seat number must be between 1 and 10.
false
Error: Seat number must be between 1 and 10.
false
Error: Option must be between 1 and 4.
false
Error: Seat 3 is already taken.
false
Error: Seat 3 is already taken.
false
Error: Elif is under 65 and cannot choose option 4.
false
8
```

### Test 2

```java
// 1) Hall and user objects
Hall hall = new Hall(1, "Interstellar");

User ali = new User("Ali", "Yilmaz", 30);
User ayse = new User("Ayse", "Demir", 70);
User mehmet = new User("Mehmet", "Kaya", 25);
User zeynep = new User("Zeynep", "Celik", 68);
User can = new User("Can", "Aksoy", 65);

// 2) Successful purchases
hall.buyTicket(ali, 1, 2); // with popcorn
hall.buyTicket(ayse, 2, 4); // 65 and over, 50% off
hall.buyTicket(mehmet, 3, 3); // popcorn + drink
hall.buyTicket(zeynep, 4, 4); // age 68, may choose option 4
hall.buyTicket(can, 5, 4); // age 65, may choose option 4

// 3) Failed attempts
System.out.println();
hall.buyTicket(mehmet, 6, 4); // age 25, cannot choose option 4
hall.buyTicket(zeynep, 1, 1); // seat 1 is taken
hall.buyTicket(ali, 11, 1); // seat 11 does not exist
hall.buyTicket(ali, 6, 5); // option 5 does not exist

// 4) Seat status
System.out.println();
hall.printSeats();

// 5) Search
System.out.println();
Ticket found = hall.findByUserName("Ayse");
if (found != null) {
    System.out.println("Ticket found: Seat " + found.getSeatNo() + ": " + found.getInfo());
} else {
    System.out.println("Ticket not found");
}

// 6) Statistics
System.out.println("\nEmpty seats: " + hall.getEmptySeatCount());
System.out.println("Total income: " + hall.getTotalIncome() + " TL");
System.out.println("Average ticket price: " + hall.getAveragePrice() + " TL");
System.out.println("Option 4 ticket count: " + hall.getSeniorTicketCount());

// 7) Cancellation
System.out.println("\nCancel seat 1: " + hall.cancelTicket(1));
System.out.println("Cancel seat 1 again: " + hall.cancelTicket(1));
System.out.println("Empty seats after cancellation: " + hall.getEmptySeatCount());
```

**Result:**

```
Ticket purchased -> Seat 1: Ali Yilmaz (age 30) | With Popcorn | 150.0 TL
Ticket purchased -> Seat 2: Ayse Demir (age 70) | 65 and Over (50% off) | 50.0 TL
Ticket purchased -> Seat 3: Mehmet Kaya (age 25) | With Popcorn + Drink | 190.0 TL
Ticket purchased -> Seat 4: Zeynep Celik (age 68) | 65 and Over (50% off) | 50.0 TL
Ticket purchased -> Seat 5: Can Aksoy (age 65) | 65 and Over (50% off) | 50.0 TL

Error: Mehmet is under 65 and cannot choose option 4.
Error: Seat 1 is already taken.
Error: Seat number must be between 1 and 10.
Error: Option must be between 1 and 4.

=== Hall 1 - Interstellar ===
Seat 1: Ali Yilmaz (age 30) | With Popcorn | 150.0 TL
Seat 2: Ayse Demir (age 70) | 65 and Over (50% off) | 50.0 TL
Seat 3: Mehmet Kaya (age 25) | With Popcorn + Drink | 190.0 TL
Seat 4: Zeynep Celik (age 68) | 65 and Over (50% off) | 50.0 TL
Seat 5: Can Aksoy (age 65) | 65 and Over (50% off) | 50.0 TL
Seat 6: EMPTY
Seat 7: EMPTY
Seat 8: EMPTY
Seat 9: EMPTY
Seat 10: EMPTY

Ticket found: Seat 2: Ayse Demir (age 70) | 65 and Over (50% off) | 50.0 TL

Empty seats: 5
Total income: 490.0 TL
Average ticket price: 98.0 TL
Option 4 ticket count: 3

Cancel seat 1: true
Cancel seat 1 again: false
Empty seats after cancellation: 6
```