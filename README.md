# Smart Event Ticketing & Reservation System (SETS)

OOP course project - Badr University in Assiut.
A small Java ticket booking program for concerts, conferences and football matches. A customer books tickets, gets a discount, pays, can cancel and get money back, and receives messages.

The main idea (SOLID): when something new is needed (a new event, discount, payment method), we add a new class. We do not change the old ones.

## Team

| Name | Role |
|------|------|
| Yousef Mohsen Osman | |
| Yousef Mohamed Hatem| |
| Yousef Gamal Fouad  | |
| Yousef Nagaty Saad  | |

## Rules

- Java only, no external libraries.
- Only classes, abstract classes, interfaces and `ArrayList` (no enums, streams or lambdas).
- `double` for money.
- `Main` only creates objects and prints each step. No business logic in `Main`.

## Project Structure

```
Main/
├── events/          # Event (abstract), Concert, Conference, SportsMatch, EventCatalog
├── booking/         # Customer, BookingItem, Booking
├── discounts/       # DiscountStrategy, NoDiscount, PercentageDiscount, FixedAmountDiscount
├── payment/         # Payable, Refundable, CreditCardPayment, WalletPayment, CashPayment
├── refunds/         # RefundPolicy, FullRefundPolicy, HalfRefundPolicy
├── notifications/   # NotificationChannel, EmailNotification, SmsNotification
├── storage/         # BookingRepository, InMemoryBookingRepository
├── service/         # BookingService
├── errors/          # PaymentFailedException, BookingNotFoundException
├── program/         # Main (demo and the three tests)
└── README.md
```

## Packages

| Package | What it does |
|---------|--------------|
| `events` | Keeps the events and calculates each ticket price |
| `booking` | Keeps what the customer wants to buy |
| `discounts` | Reduces the total |
| `payment` | Takes money and gives it back |
| `refunds` | Decides how much money goes back |
| `notifications` | Sends messages |
| `storage` | Saves and finds bookings |
| `service` | Runs the whole workflow |
| `errors` | Says what went wrong |
| `program` | Creates the objects and runs the demo |

## Ticket Price

| Event | Extra data | `calculateTicketPrice()` |
|-------|------------|--------------------------|
| Concert | artist, stageFee | basePrice + stageFee |
| Conference | days, mealFeePerDay | basePrice + days x mealFeePerDay |
| SportsMatch | homeTeam, awayTeam, stadiumSurcharge | basePrice + stadiumSurcharge |

## Workflow (`BookingService`)

`BookingService` receives a `BookingRepository`, a `RefundPolicy` and a `NotificationChannel` in its constructor, and only knows interfaces.

| Method | What it does |
|--------|--------------|
| `createBooking(customer)` | Creates a booking with id `B1`, `B2`, ... and saves it |
| `addItem(bookingId, event, quantity)` | Adds tickets to the booking |
| `applyDiscount(bookingId, discount)` | Sets the booking's discount |
| `checkout(bookingId, payable)` | Calculates the total, pays, marks the booking paid, sends a message |
| `cancel(bookingId, refundable)` | Calculates the refund, refunds, marks the booking cancelled, sends a message |


## Tests (run by `Main`)

| Test | Setup | Expected |
|------|-------|----------|
| 1. Normal booking | Concert `CNC-01` (400 + 100), 2 tickets, 10% discount, credit card, full refund, email | Original total 1000.00, after discount 900.00, refund 900.00, cancelling again throws `IllegalStateException` |
| 2. Swap test | Same steps with `WalletPayment` (balance 2000), `HalfRefundPolicy`, `SmsNotification` | Refund 450.00, only the objects in `Main` change |
| 3. Failed payment | `WalletPayment` with balance 100 | `PaymentFailedException`, booking stays unpaid, no message sent |

## SOLID Checklist

| Concept | Where it shows |
|---------|----------------|
| Inheritance | `Concert`, `Conference`, `SportsMatch` extend `Event` |
| Encapsulation | Private fields, validation in constructors and setters |
| Abstract class | `Event` cannot be created directly |
| Polymorphism | `calculateTicketPrice()`, `apply()`, `pay()` and `send()` work on any implementation |
| SRP | Each class has one job |
| OCP | A new discount, payment, refund policy or channel is one new class |
| LSP | Any `Event` subclass can replace `Event` safely |
| ISP | `Payable` and `Refundable` are separate (cash cannot refund) |
| DIP | `BookingService` depends only on interfaces |
