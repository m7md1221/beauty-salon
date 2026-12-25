# Beauty Salon

A desktop app for a beauty salon, written in Java with Swing. It keeps customers, services and appointments, and shows which hours are free over the next five days.

This is a small coursework project.

![Main window with invented bookings: green hours are free, red hours are booked](docs/schedule.png)

## Features

- Add, edit and delete customers and services
- Book an appointment by clicking a free hour
- View, edit and delete appointments
- Discount by membership: silver 10%, gold 20%, platinum 40%
- Data stays after the app closes, using Java object files

## Run it

You need a JDK. It was tested with Java 22.

```bash
cd "eclipse-workspace/beauty salon"
javac -encoding UTF-8 -d bin src/beauty/salon/*.java
java -cp bin beauty.salon.beautySalonGUI
```

The first start prints "Error opening file" because nothing is saved yet. The app still opens, and creates its files in the current folder when you save something.

## Structure

```text
src/beauty/salon/
  beautySalonGUI.java  The window, the dialogs, and saving and loading
  customer.java        Name, phone number, membership
  service.java         Name, duration, price
  Appointment.java     Customer, service, date and total price
```

## Not finished yet

- Phone numbers and prices are not checked before saving.
- Everything is in one large class.
- There are no automated tests.
