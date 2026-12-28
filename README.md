NAME: TERKPETEY ISHMAEL TEYE
ID:22466192

https://github.com/terkpeteyishmael-jpg/dcit201-assignment1-java-22466192-.git

HOW TO RUN EACH QUESTION

1.  Open the main project folder using this command in terminal:cd C:\Users\Dell\Desktop\dcit201-assignment1-java-22466192

2. For question 1
Enter this command;
cd q1-encapsulation
javac *.java
java WalletTest

For question 2
Enter this command;
cd ..
cd q2-inheritance
javac *.java
java VehicleTest

For question 3
Enter this command;
cd ..
cd q3-polymorphism
javac *.java
java PayrollTest

For question 4 
Enter this command;
cd ..
cd q4-abstraction
javac *.java
java NotificationTest

        OUTPUT FOR QUESTION 1
===== FINAL WALLET DETAILS =====
Ama Mensah (024****567): GHS 4500.00
John Mensah (055****543): GHS 500.00

===== TRANSACTION COUNTS =====
Ama: 3
John: 1
QUESTION 1
Why is there no setBalance() and no getPin()?
         
         OUTPUT FOR QUESTION 2
===== TRANSPORT FARE REPORT =====
Reg: GR-1234-24 | Capacity: 15 | Route: Accra to Madina
Fare for 20 km: GHS 21.00
--------------------------------
Reg: GR-5678-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 48.00
--------------------------------
Reg: GR-9012-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
--------------------------------
Reg: GR-3456-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 90.00
--------------------------------

        OUTPUT FOR QESTION 3
===== STAFF PAYROLL REPORT =====
Staff ID: S001 | Name: John | Role: Salaried | Pay: GHS 3000.00
--------------------------------
Staff ID: S002 | Name: Mary | Role: Hourly | Pay: GHS 3500.00
--------------------------------
Staff ID: S003 | Name: Peter | Role: Commission | Pay: GHS 2500.00
--------------------------------
Staff ID: S004 | Name: Sarah | Role: Intern | Pay: GHS 1200.00
--------------------------------
Total Payroll: GHS 10200.00

===== BONUS REPORT =====
10% Bonus for John: GHS 300.00
15% Bonus for John: GHS 450.00

===== EMPLOYEE DESCRIPTIONS =====
John is on a fixed amount.
Mary worked 170.0 hours.
Peter made sales of GHS 10000.0
Sarah is on a fixed amount.

            OUTPUT FOR QUESTION 4
 Total Notification Cost: GHS 0.15

========== SCHEDULE REPORT ==========
SMS to 0241234567 scheduled for 2027-01-05 09:00 AM
SMS to 0249876543 scheduled for 2027-01-05 09:00 AM
Email to student@gmail.com scheduled for 2027-01-05 09:00 AM           


QUESTION 1
There is no setBalance() method because the balance should only change through controlled methods such as deposit(), withdraw() and transfer(). These methods perform validation before modifying the balance.

There is no getPin() method because the PIN is confidential and should not be exposed to other parts of the program. Keeping it private helps protect the user's account.

What could go wrong if the balance were public?

If the balance were public, other classes could change it directly without following the wallet's validation rules. This could lead to incorrect balances, unauthorized changes, invalid transactions and financial losses. Keeping the balance private protects the wallet's data and ensures that changes happen through approved methods.







QUESTION 2
 HIERARCHY
              Vehicle
                 |
------------------------------------
|                |                  |
Trotro          Taxi             IntercityBus
                                    |
                                   VipBus

Why can't getRegistrationNumber() be overridden in Taxi?
The getRegistrationNumber() method in the Vehicle class is declared as final. In Java, a final method cannot be overridden by a subclass.
This means that Taxi inherits the original method from Vehicle and cannot provide its own implementation. The final keyword protects the method from being changed by subclasses, ensuring that all vehicle types use the same registration number retrieval method.


COMPILER ERROR
Taxi.java:32: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public final String getRegistrationNumber() {
                    ^
  overridden method is final
1 error









QUESTION 3

Compile-Time Polymorphism

Compile-time polymorphism is demonstrated in the `Payroll` class through method overloading.

The program contains two `calculateBonus()` methods:

- `calculateBonus(Employee e)` calculates a 10% bonus.
- `calculateBonus(Employee e, double percent)` calculates a bonus using a percentage supplied as an argument.

Both methods have the same name but different parameter lists. Java determines which method to call based on the arguments provided.


Runtime polymorphism is demonstrated through method overriding in the employee subclasses.

The following methods are overridden:

1. `HourlyEmployee` overrides `calculatePay()` and `getRole()`.
2. `CommissionEmployee` overrides `calculatePay()` and `getRole()`.
3. `Intern` overrides `getRole()`.

Each subclass provides its own implementation of these inherited methods.

Why Does Each Employee Print the Correct Role Even Though the Array Type Is Employee[]?

The `staff` array in `PayrollTest.java` is declared as an `Employee[]` array, but it stores different types of employee objects, including `Employee`, `HourlyEmployee`, `CommissionEmployee` and `Intern`.

Java uses runtime polymorphism to determine the actual class of each object when an overridden method is called.

The `toString()` method in the parent `Employee` class calls `getRole()`. Since the subclasses override this method, Java executes the version belonging to the actual object.

Therefore, each employee displays the correct role:

- John – Salaried
- Mary – Hourly
- Peter – Commission
- Sarah – Intern

This is possible because Java uses the actual object's type at runtime rather than relying only on the declared array type.



OUTPUT

```text
===== STAFF PAYROLL REPORT =====
Staff ID: S001 | Name: John | Role: Salaried | Pay: GHS 3000.00
--------------------------------
Staff ID: S002 | Name: Mary | Role: Hourly | Pay: GHS 3500.00
--------------------------------
Staff ID: S003 | Name: Peter | Role: Commission | Pay: GHS 2500.00
--------------------------------
Staff ID: S004 | Name: Sarah | Role: Intern | Pay: GHS 1200.00
--------------------------------
Total Payroll: GHS 10200.00

===== BONUS REPORT =====
10% Bonus for John: GHS 300.00
15% Bonus for John: GHS 450.00

===== EMPLOYEE DESCRIPTIONS =====
John is on a fixed amount.
Mary worked 170.0 hours.
Peter made sales of GHS 10000.0
Sarah is on a fixed amount.
```


QUESTION 4

 Abstraction – Notification System


Compiler Error: Trying to Instantiate Notification

When I attempted to create an object directly from the abstract `Notification` class in `NotificationTest.java`, the compiler produced this error:

```text
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification notification = new Notification("0241234567", "Test message");
                                    ^
1 error
```

Explanation

The error occurs because `Notification` is declared as an abstract class. Java does not allow objects to be created directly from abstract classes.

Abstract classes are designed to serve as parent classes for other classes. Therefore, objects must be created from concrete subclasses such as `SmsNotification`, `EmailNotification` and `PushNotification`.

Why is Notification an Abstract Class?

`Notification` is an abstract class because it contains shared properties such as `recipient` and `message`, a constructor and common methods such as `send()`.

It also declares abstract methods such as `getChannel()`, `isValidRecipient()` and `getCost()`, which must be implemented by its subclasses.




Why is Schedulable an Interface?

`Schedulable` is an interface because it defines a behaviour that different notification classes can implement.

SMS and Email notifications support scheduling, while Push Notifications do not. Using an interface makes scheduling optional and allows only the appropriate notification classes to implement that behaviour.

Program Output

```text
========== NOTIFICATION REPORT ==========
Channel: SMS | Recipient: 0241234567 | Message: Your examination results are n... | Cost: GHS 0.05
Channel: SMS | Recipient: 0249876543 | Message: This is a very long SMS messag... | Cost: GHS 0.10
Channel: Email | Recipient: student@gmail.com | Message: The faculty meeting will take ... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have received a new announ... | Cost: GHS 0.00
FAILED: Invalid recipient - 12345

Total Notification Cost: GHS 0.15

========== SCHEDULE REPORT ==========
SMS to 0241234567 scheduled for 2027-01-05 09:00 AM
SMS to 0249876543 scheduled for 2027-01-05 09:00 AM
Email to student@gmail.com scheduled for 2027-01-05 09:00 AM
```


AI Usage Statement

I used ChatGPT to help me understand some Java concepts and explain errors I encountered while working on the assignment. I also used it for guidance when preparing my README file. I wrote and tested the programs myself.