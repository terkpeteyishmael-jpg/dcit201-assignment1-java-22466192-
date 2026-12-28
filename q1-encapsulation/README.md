NAME: TERKPETEY ISHMAEL TEYE
ID:22466192



QUESTION 1
Why is there no setBalance() and no getPin()?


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