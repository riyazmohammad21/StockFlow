# StockFlow - Software Requirements

## 1. Problem Statement

Retail businesses need a reliable system to track inventory
across multiple locations, manage customer orders, and
prevent inventory overselling.

## 2. User Roles

### Administrator
- Create products and locations
- Adjust inventory
- Create, cancel and fulfill orders
- View analytics and stock movement history

### Viewer
- View products and inventory
- View orders and dashboard analytics
- Cannot modify records

## 3. Functional Requirements

- FR01: User authentication and authorization.
- FR02: Product catalogue management.
- FR03: Multi-location inventory tracking.
- FR04: Stock adjustments and replenishment alerts.
- FR05: Customer order creation.
- FR06: Inventory reservation and overselling prevention.
- FR07: Order fulfillment and cancellation.
- FR08: Inventory and order analytics.
- FR09: Stock movement audit history.

## 4. Non-Functional Requirements

- NFR01: Secure authentication and role-based access.
- NFR02: Maintain data consistency during concurrent orders.
- NFR03: Responsive and user-friendly interface.
- NFR04: Maintainable and modular source code.
- NFR05: Automated testing and reproducible deployment.

## 5. Business Rules

- Inventory quantities cannot be negative.
- Reserved stock cannot exceed physical stock.
- Available stock = Physical stock - Reserved stock.
- Orders cannot exceed available stock.
- Cancelled orders release reserved stock.
- Fulfilled orders reduce physical and reserved stock.
- Failed multi-product orders must roll back completely.

## 6. Acceptance Example

Given 100 units in stock:
- Reserving 20 units leaves 80 available.
- An additional order for 90 units must be rejected.
- Fulfilling the first order leaves 80 physical units
  and zero reserved units.

## 7. Project Scope

The application uses synthetic retail data only.
Payment processing is outside the initial scope.