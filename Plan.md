# CommerceCore -- Complete Project Roadmap

**Project:** Business Operations and Financial Management Platform\
**Target effort:** Approximately 50 focused development hours\
**Architecture:** Modular monolith

## 1. Project Overview

CommerceCore is a business management platform for small and
medium-sized wholesale distributors.

### Main business workflow

1.  A customer places an order.
2.  The system checks available inventory.
3.  Stock is reserved and the order is confirmed.
4.  An invoice is generated.
5.  The customer makes a full or partial payment.
6.  The outstanding balance is calculated.
7.  Management views business analytics.

## 2. Technology Stack

Layer               Technology
  ------------------- -----------------------------------
Backend             Java 21, Spring Boot 4.2.0
Persistence         Spring Data JPA, Hibernate
Database            PostgreSQL 17
Build tool          Maven
Frontend            React + Vite
API testing         Postman
Formatting          Spotless + Google Java Format
Containerization    Docker
API documentation   Swagger / OpenAPI
Testing             JUnit, Mockito, integration tests
Version control     Git + GitHub

The application will be a **modular monolith**: one Spring Boot
application organized into business-focused modules. Microservices are
out of scope for this MVP.

## 3. Backend Implementation Plan

  ---------------------------------------------------------------------------
Phase            Scope                            Estimate Status
  ---------------- ------------------- --------------------- ----------------
1\. Foundation   Spring Boot setup,                    2 h Mostly complete
Maven dependencies,                       
Java 21,                                  
PostgreSQL, Docker,                       
configuration, Git                        
and formatting

2\. Customer     Entity, DTOs,             Included in 4 h Mostly complete
Management       repository,                               
service,                                  
controller, CRUD                          
and name search

3\. Product      Entity, DTOs,             Included in 4 h In progress
Management       repository,                               
service,                                  
controller, SKU                           
uniqueness, search                        
and CRUD testing

4\. Common API   Custom exceptions,  Included in remaining Pending
Infrastructure   global exception     backend/testing work
handling,                                 
validation                                
responses,                                
pagination, sorting                       
and filtering

5\. Warehouse    Warehouse CRUD,               Part of 5 h Pending
Management       multiple warehouses                       
and                                       
warehouse-product                         
association

6\. Inventory    Inventory records,            Part of 5 h Pending
Management       stock tracking,                           
adjustments,                              
reservation,                              
available stock and                       
low-stock                                 
thresholds

7\. Sales Order  Orders, order                         5 h Pending
Management       items, customer                           
relationship,                             
totals, lifecycle,                        
confirmation and                          
cancellation

8\. Invoice      Invoice generation,           Part of 5 h Pending
Management       numbering, due                            
dates, tax, totals                        
and status

9\. Payment      Full/partial                  Part of 5 h Pending
Management       payments,                                 
allocations,                              
outstanding                               
balance, history                          
and reversals

10\. Advanced    Transactions,                         8 h Pending
Backend          PostgreSQL row                            
Engineering      locking,                                  
overselling                               
prevention,                               
idempotency and                           
audit logging

11\. Scheduled   Overdue invoice                       2 h Pending
Jobs             detection and                             
low-stock alerts

12\. Analytics   Revenue, monthly                      3 h Pending
APIs             trends, top                               
products, inventory                       
valuation and                             
outstanding                               
payments
  ---------------------------------------------------------------------------

**Planning note:** The 50-hour estimate is an overall target. Some
common infrastructure and testing work is shared across phases; the
phase estimates above should not be added independently where the table
says they are included in another phase.

## 4. Frontend Implementation

Build the React frontend after the core backend APIs and business
workflows are ready.

### Dashboard views

Dashboard    Main functionality
  ------------ ---------------------------------------------
ADMIN        Overall business overview
MANAGER      Sales, revenue and performance
SALES        Customers, orders and invoices
INVENTORY    Products, warehouses and stock
ACCOUNTANT   Invoices, payments and outstanding balances

These are demonstration dashboard views selected through a simple role
selector. **JWT, Spring Security and actual role-based access control
are not part of this MVP.**

### Frontend tasks

-   React + Vite setup
-   API integration using Axios
-   Dashboard layouts and sidebar navigation
-   Data tables, search and pagination
-   Forms and validation
-   Charts
-   Loading and error states

**Estimated effort: 9 hours.**

## 5. Interview-Worthy Engineering Features

  -----------------------------------------------------------------------
Concept                             What CommerceCore will demonstrate
  ----------------------------------- -----------------------------------
Transactions                        Multiple database operations
succeed or fail together

Concurrency control                 Prevent simultaneous orders from
consuming the same stock

Idempotency                         Prevent duplicate order/payment
processing on retries

Audit logging                       Record important actions and when
they occurred

Pagination                          Retrieve large datasets efficiently

Database relationships              One-to-many and many-to-one
associations

Scheduled jobs                      Automatically identify overdue
invoices and low stock

State management                    Enforce valid order and invoice
transitions

Exception handling                  Return consistent API error
responses
  -----------------------------------------------------------------------

### Inventory concurrency example

If two customers try to purchase the last available unit simultaneously,
both orders must not succeed.

Planned approach:

-   Use `@Transactional`.
-   Lock the relevant inventory row using PostgreSQL row-level locking
    (`SELECT ... FOR UPDATE`).
-   Check available stock while holding the lock.
-   Reserve stock only when sufficient quantity is available.

## 6. Intended Package Structure

``` text
com.commercecore.commercecore
│
├── CommerceCoreApplication.java
│
├── common
│   ├── exception
│   ├── response
│   └── config
│
├── customer
│   ├── controller
│   ├── dto
│   ├── entity
│   ├── repository
│   └── service
│
├── product
│   ├── controller
│   ├── dto
│   ├── entity
│   ├── repository
│   └── service
│
├── warehouse
├── inventory
├── salesorder
├── invoice
├── payment
├── audit
├── analytics
└── scheduler
```

Each business module will have its own controller, DTO, entity,
repository and service layers where appropriate.

## 7. Overall Time Allocation

Phase                                      Hours
  --------------------------------------- --------
Foundation                                     2
Customer + Product                             4
Warehouse + Inventory                          5
Sales Orders                                   5
Invoices + Payments                            5
Transactions + concurrency                     4
Idempotency + audit                            4
Scheduled jobs                                 2
Analytics                                      3
React frontend                                 9
Testing, documentation and deployment          7
**Total**                                 **50**

## 8. Current Progress and Verification

Based on the work discussed so far:

### Completed or substantially covered

-   Spring Boot project setup
-   PostgreSQL configuration and Docker setup
-   GitHub repository and branch workflow
-   Spotless formatting setup
-   Customer entity, DTOs, repository, service and controller
-   Product entity, DTOs and repository
-   Product service and controller code prepared

### Still to verify in the actual repository

-   Product controller is saved and API-tested
-   Global exception handling is implemented
-   Customer and Product CRUD work against PostgreSQL
-   Pagination and sorting are implemented and tested
-   Integration tests pass

This status is based on the conversation, not a direct inspection of the
repository.

## 9. Exact Next Steps

Follow this order to avoid jumping between modules:

1.  Finish global exception handling.
2.  Test Customer and Product CRUD using Postman.
3.  Implement pagination and sorting for both modules.
4.  Add filtering where useful.
5.  Complete Warehouse Management.
6.  Complete Inventory Management.
7.  Build Sales Orders.
8.  Implement Invoices and Payments.
9.  Implement concurrency, idempotency and audit logging.
10. Add scheduled jobs and analytics.
11. Build the five React dashboard views.
12. Finish testing, Swagger documentation and Docker deployment.

**Immediate next task:** Complete Global Exception Handling, then verify
the Customer and Product APIs before starting Warehouse and Inventory.

## 10. MVP Scope Boundaries

To keep the project achievable within the target effort:

-   No microservices.
-   No JWT or Spring Security.
-   No real role-based authorization; dashboard roles are for
    demonstration only.
-   Focus on the core wholesale distribution workflow.
-   Prioritize correct transactions, inventory consistency and payment
    calculations over adding unrelated features.
