# Spring Boot Design Patterns Learning Guide

এই project-টা Java Spring Boot ব্যবহার করে popular design pattern শেখার জন্য বানানো হয়েছে।  
সব example একই `order-system` domain-এর মধ্যে রাখা হয়েছে যাতে pattern-গুলো real flow-এর মধ্যে দেখা যায়।

## Package Structure

Pattern-গুলো category অনুযায়ী আলাদা package-এ রাখা হয়েছে:

- `com.example.ordersystem.creational`
  - `factory`
  - `builder`
- `com.example.ordersystem.structural`
  - `adapter`
- `com.example.ordersystem.behavioral`
  - `strategy`
  - `observer`
  - `template`
  - `chain`

## Project Flow

এই project-এ main flow হলো:

1. Order checkout
2. Payment process
3. Order placed event publish
4. Invoice export
5. Order summary build
6. Shipping quote integration
7. Fulfillment flow

এই এক project-এর মধ্যে multiple pattern দেখানো হয়েছে।

## 1. Strategy Pattern

### Idea

একই কাজ করার একাধিক উপায় থাকলে, প্রতিটা উপায়কে আলাদা class-এ রাখা হয়।  
runtime-এ যেটা দরকার, সেটা choose করা হয়।

### Project Example

Payment processing:

- `CARD`
- `WALLET`
- `CASH_ON_DELIVERY`

### Files

- `src/main/java/com/example/ordersystem/behavioral/strategy/PaymentStrategy.java`
- `src/main/java/com/example/ordersystem/behavioral/strategy/CardPaymentStrategy.java`
- `src/main/java/com/example/ordersystem/behavioral/strategy/WalletPaymentStrategy.java`
- `src/main/java/com/example/ordersystem/behavioral/strategy/CashOnDeliveryPaymentStrategy.java`
- `src/main/java/com/example/ordersystem/service/CheckoutService.java`

### Flow

1. checkout request আসে
2. `paymentMethod` read করা হয়
3. matching strategy select করা হয়
4. selected strategy payment logic চালায়

### Remember

- Strategy = behavior select করা
- প্রশ্ন: `How to do this?`

## 2. Factory Method Pattern

### Idea

কোন object create বা return করা হবে, সেটা একটা factory decide করবে।

### Project Example

Invoice export format:

- `PDF`
- `CSV`
- `JSON`

### Files

- `src/main/java/com/example/ordersystem/creational/factory/InvoiceExporter.java`
- `src/main/java/com/example/ordersystem/creational/factory/PdfInvoiceExporter.java`
- `src/main/java/com/example/ordersystem/creational/factory/CsvInvoiceExporter.java`
- `src/main/java/com/example/ordersystem/creational/factory/JsonInvoiceExporter.java`
- `src/main/java/com/example/ordersystem/creational/factory/InvoiceExporterFactory.java`
- `src/main/java/com/example/ordersystem/service/InvoiceService.java`

### Flow

1. user format দেয়
2. factory সেই format অনুযায়ী exporter return করে
3. exporter invoice content generate করে

### Remember

- Factory = object select/create করা
- প্রশ্ন: `Which object should I use?`

## 3. Observer Pattern

### Idea

একটা event ঘটলে, অনেক listener সেটা শুনে আলাদা আলাদা কাজ করে।

### Project Example

Order placed হলে:

- inventory update
- notification
- audit log

### Files

- `src/main/java/com/example/ordersystem/behavioral/observer/OrderPlacedEvent.java`
- `src/main/java/com/example/ordersystem/behavioral/observer/InventoryListener.java`
- `src/main/java/com/example/ordersystem/behavioral/observer/NotificationListener.java`
- `src/main/java/com/example/ordersystem/behavioral/observer/AuditListener.java`
- `src/main/java/com/example/ordersystem/service/EventHistoryService.java`
- `src/main/java/com/example/ordersystem/service/OrderEventQueryService.java`

### Flow

1. checkout complete হয়
2. event publish হয়
3. সব listener সেই event observe করে
4. প্রত্যেকে নিজ নিজ কাজ করে

### Remember

- Publisher জানে না কে কে শুনছে
- Observer = event-driven decoupling

## 4. Template Method Pattern

### Idea

একটা process-এর overall structure fixed থাকবে, কিন্তু কিছু step child class customize করবে।

### Project Example

Order fulfillment:

- physical order
- digital order

দুটার overall flow same, but middle steps আলাদা।

### Files

- `src/main/java/com/example/ordersystem/behavioral/template/OrderFulfillmentTemplate.java`
- `src/main/java/com/example/ordersystem/behavioral/template/PhysicalOrderFulfillmentService.java`
- `src/main/java/com/example/ordersystem/behavioral/template/DigitalOrderFulfillmentService.java`
- `src/main/java/com/example/ordersystem/service/FulfillmentService.java`

### Flow

fixed steps:

1. validate
2. reserve
3. dispatch
4. notify
5. update status

custom steps:

- physical: stock reserve, courier dispatch
- digital: license allocate, link delivery

### Remember

- Template = structure fixed
- subclass only variable steps change করে

## 5. Chain of Responsibility Pattern

### Idea

একটা request একটার পর একটা handler-এর মধ্যে যাবে।  
প্রতিটা handler নিজের rule check করবে।  
কোথাও fail করলে chain stop হবে।

### Project Example

Checkout validation:

- max item count check
- cash on delivery limit check
- wallet limit check

### Files

- `src/main/java/com/example/ordersystem/behavioral/chain/CheckoutValidationHandler.java`
- `src/main/java/com/example/ordersystem/behavioral/chain/CheckoutValidationContext.java`
- `src/main/java/com/example/ordersystem/behavioral/chain/CheckoutValidationChain.java`
- `src/main/java/com/example/ordersystem/behavioral/chain/MaxItemCountValidationHandler.java`
- `src/main/java/com/example/ordersystem/behavioral/chain/CashOnDeliveryLimitValidationHandler.java`
- `src/main/java/com/example/ordersystem/behavioral/chain/WalletBalanceValidationHandler.java`
- `src/main/java/com/example/ordersystem/service/CheckoutService.java`

### Flow

1. checkout request থেকে validation context তৈরি হয়
2. request handler chain-এর মধ্যে যায়
3. সব handler pass করলে checkout continue হয়
4. কোনো handler fail করলে exception throw হয়

### Remember

- Chain = rule by rule processing
- এক method-এ সব `if-else` জমা না করে rule আলাদা class-এ রাখা

## 6. Builder Pattern

### Idea

একটা complex object step by step build করা হয়।

### Project Example

Order summary response build করা হচ্ছে।

### Files

- `src/main/java/com/example/ordersystem/creational/builder/OrderSummaryResponseBuilder.java`
- `src/main/java/com/example/ordersystem/service/OrderSummaryService.java`
- `src/main/java/com/example/ordersystem/dto/OrderSummaryResponse.java`

### Flow

1. order fetch করা হয়
2. builder দিয়ে summary fields set করা হয়
3. highlights add করা হয়
4. final response build করা হয়

### Remember

- Builder = step by step object construction
- useful when response/data object বড় বা richer হয়

## 7. Adapter Pattern

### Idea

দুইটা system সরাসরি compatible না হলে, মাঝখানে adapter translate করে।

### Project Example

Shipping quote integration:

- app expects: `quote(Order order)`
- legacy courier expects: custom raw fields

### Files

- `src/main/java/com/example/ordersystem/structural/adapter/ShippingQuoteProvider.java`
- `src/main/java/com/example/ordersystem/structural/adapter/LegacyCourierClient.java`
- `src/main/java/com/example/ordersystem/structural/adapter/LegacyCourierQuote.java`
- `src/main/java/com/example/ordersystem/structural/adapter/LegacyExpressShippingAdapter.java`
- `src/main/java/com/example/ordersystem/structural/adapter/NativeFastShippingProvider.java`
- `src/main/java/com/example/ordersystem/service/ShippingQuoteService.java`

### Flow

1. app wants shipping quote from provider
2. adapter `Order` object নেয়
3. legacy client বুঝবে এমন format-এ data convert করে
4. legacy response নেয়
5. app-friendly `ShippingQuote` এ convert করে

### Remember

- Adapter = interface translate করা
- Strategy না, কারণ এখানে goal behavior choose করা না
- এখানে goal incompatible system connect করা

## Strategy vs Factory vs Adapter

এই 3টা pattern সবচেয়ে বেশি confusing হয়।

### Strategy

- focus: behavior
- question: `How to do it?`
- example: card payment vs wallet payment

### Factory

- focus: object creation/selection
- question: `Which object should I return?`
- example: PDF exporter vs CSV exporter

### Adapter

- focus: interface conversion
- question: `How do I connect this incompatible system?`
- example: legacy courier integration

## REST Endpoints

### Order APIs

- `POST /api/orders/checkout`
  - Strategy
  - Chain of Responsibility
- `GET /api/orders/{orderId}/invoice?format=PDF|CSV|JSON`
  - Factory Method
- `GET /api/orders/{orderId}/summary`
  - Builder
- `GET /api/orders/{orderId}/shipping-quote?provider=LEGACY_EXPRESS|NATIVE_FAST`
  - Adapter
- `POST /api/orders/{orderId}/fulfill?type=PHYSICAL|DIGITAL`
  - Template Method

### Event API

- `GET /api/events/order/{orderId}`
  - Observer

## Best Learning Order

এই project শেখার জন্য best sequence:

1. Strategy
2. Factory
3. Observer
4. Template Method
5. Chain of Responsibility
6. Builder
7. Adapter

## Simple Memory Tricks

- Strategy = কাজ করার কৌশল
- Factory = object বানানোর কারখানা
- Observer = event শুনে react করা
- Template = fixed recipe
- Chain = একটার পর একটা rule check
- Builder = step by step বানানো
- Adapter = translator / plug converter

## How to Run

Project root থেকে:

```powershell
.\mvnw.cmd test
```

App run করতে:

```powershell
.\mvnw.cmd spring-boot:run
```

## Final Summary

এই project-এর main strength হলো pattern-গুলো আলাদা toy example হিসেবে না দেখিয়ে same business domain-এর মধ্যে দেখানো হয়েছে।

এখানে:

- `Strategy` payment logic control করে
- `Factory` invoice exporter দেয়
- `Observer` order placed events handle করে
- `Template Method` fulfillment flow control করে
- `Chain of Responsibility` checkout rules validate করে
- `Builder` summary response বানায়
- `Adapter` legacy shipping integration connect করে

এই file-টা reference হিসেবে use করতে পারো pattern revise করার সময়।
