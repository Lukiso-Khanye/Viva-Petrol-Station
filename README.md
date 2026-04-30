# Fuel Administration Application

## Overview
The **Fuel Administration Application** is a Java-based backend system designed to manage fuel purchase transactions at reduced rates. The application tracks customer purchase history, applies dynamic discounting logic, validates user information against external systems (simulated via file I/O), and integrates with payment APIs.

The core business goal is to reward consistent customers with progressive discounts—eventually allowing them to pay as little as **25%** of their full tank price—while still offering benefits to non-consistent users at a slower rate.

---

## Purpose
To provide a digital platform where customers can register, purchase fuel on credit, and receive personalized discounts based on their purchase consistency. The system validates South African ID numbers, car registrations, and roadworthiness using simulated government agency checks.

---

## Key Features

### 1. User Registration & Validation
- Collects: Name, Surname, ID number, Home address, Car registration number.
- **ID Validation** – Simulated integration with "Home Affairs" to verify South African citizenship.
- **Car Registration Validation** – Simulated checks with "Traffic Department" (roadworthy) and "SAPS" (stolen vehicle check) using **Java File I/O**.
- **Province Format Validation** – Ensures registration numbers comply with the 9 South African provinces using custom exception handling.
- **Image Capture** – System captures car images (front/back) with visible registration plates.

### 2. Car & Fuel Management
- Dropdown list of car models (sourced from simulated Automobile Association of South Africa data).
- Automatic fuel tank capacity generation.
- Real-time full-tank price calculation based on current fuel prices (simulated PetroleumSA integration).
- Quotation generation with user acceptance/decline flow.

### 3. Payment Terms
- Repayment date must be within **30 days** of purchase.
- Payment methods: **Debit order**, **Card purchase**, or **Google Pay** (API integration ready).
- Payment API placeholder for group leader to implement.

### 4. Discount Logic – Consistent Customers
| Purchase # | Discount / Rule |
|------------|------------------|
| 1st | Full tank + 25% (125% total repayment) |
| 2nd (after on-time payment) | 6.25% discount |
| 3rd–12th | 6.25% discount continues |
| After 4 purchases | Reduced amount becomes visible |
| After 12 months | Reset to 5% discount, then 5% annually until lifetime 25% |

> Lifetime goal: Customer pays only **25%** of full tank price.

### 5. Discount Logic – Non-Consistent Customers
| Usage per year | Year 2 discount | Year 2 first repayment |
|----------------|----------------|------------------------|
| 4–11 times | 2.5% | 122.5% |
| Less than 3 times | 1% | 124% |

Discounts can be upgraded if customer becomes consistent.

### 6. Technical Architecture
- **Frontend** – User interface (colors/themes customizable).
- **Backend** – Java with:
  - Object-Oriented Programming (OOP)
  - Control structures & arrays
  - Exception handling (province registration validation)
  - File I/O (simulated government agency checks)
- **UML** – Used for design and requirements gathering.
- **API Layer** – Page 5 of the application handles payment gateway integration.

---

## Application Structure (Screens)
1. **Page 1** – Registration, username & password interface.
2. **Page 2** – Personal details registration.
3. **Page 3** – Car details & model selection.
4. **Page 4** – Payment summary.
5. **Page 5** – API integration (payment).

---

## Technologies Used
- **Language:** Java
- **File Handling:** Java I/O (for validation databases)
- **Exception Handling:** Custom exceptions for provincial registration formats
- **Integration Ready:** PetroleumSA (fuel prices), AA South Africa (car models), Payment API (debit order/Google Pay)

---

## How to Run (Example)
```bash
javac FuelAdministrationApp.java
java FuelAdministrationApp
