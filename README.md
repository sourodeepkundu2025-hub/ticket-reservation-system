# Ticket Reservation System

A modular Java and Maven object-oriented domain implementation modeling railway passenger workflows, train catalog lookup, seat reservation, ticket issuance, payment processing, and database persistence contracts.

## Domain Architecture (`src/main/java/com/reservation/`)

| Class | Responsibility |
| --- | --- |
| `Main.java` | End-to-end execution driver demonstrating passenger lookup, reservation, ticket creation, payment settlement, and persistence calls |
| `Passenger.java` | Passenger identity (`id`, `name`, `age`, `address`) and booking lifecycle operations |
| `Train.java` | Train entity metadata (`name`, `trainId`) and schedule display |
| `Ticket.java` | Issued ticket aggregate linking passenger, origin, destination, ticket number, and fare |
| `Payment.java` | Fare settlement workflow for passenger reservations |
| `TicketClerk.java` | Station clerk assisted seat-reservation interface |
| `RailwayDatabase.java` | Storage connection boundary for reservation records |

## Build & Run (Maven)

```bash
# Compile source tree (build outputs under target/ are gitignored)
mvn clean compile

# Run the demonstration entry point
mvn exec:java -Dexec.mainClass="com.reservation.Main"
```

> **Branch note:** Unit-test exercises are preserved on the `Junit_test` branch alongside the feature-branch workflow (`develop`, `feature-passenger`, `feature-ticket`, `feature-train`, `feature-payment`).

## License

Released under the [MIT License](LICENSE).
