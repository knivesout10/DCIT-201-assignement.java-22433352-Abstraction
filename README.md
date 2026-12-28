# Student Notification Service

## How to run (Java 16 or later)

    javac *.java
    java NotificationTest

## Trying new Notification(...)

I added this line to main:

    Notification n = new Notification("0241234567", "Hello");

The compiler reported:

    NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
            Notification n = new Notification("0241234567", "Hello");
                             ^
    1 error

`Notification` is abstract. Its methods `getChannel()`, `isValidRecipient()` and
`getCost()` have no bodies, so Java would not know what to run for a plain
Notification. Only a concrete subclass such as `SmsNotification` can be created.
I removed the line after testing.

## Why Notification is an abstract class

All channels are kinds of notification and share data and code: the recipient,
the message, the getters and `send()`. An abstract class can hold these fields
and that code, while leaving the channel-specific methods for subclasses.
`send()` is `final`, so every channel follows the same steps.

## Why Schedulable is an interface

Being schedulable is an ability that only some channels have. SMS and email
have it, but push does not. An interface adds the ability to chosen classes
without forcing it on every notification. A class can also implement several
interfaces but can extend only one class.