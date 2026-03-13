# Currency Converter Web App - Plan

## Project Overview
- **Project Type**: Java Web Application (Spring Boot)
- **Core Functionality**: Convert amounts between different currencies using real-time exchange rates
- **Target Users**: General users needing currency conversion

## Technology Stack
- Java 17
- Spring Boot 3.x
- Maven for build
- HTML/CSS/JavaScript for frontend
- ExchangeRate-API for real-time exchange rates

## File Structure
```
CurrencyConverter/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── currencyconverter/
│       │           ├── CurrencyConverterApplication.java
│       │           ├── controller/
│       │           │   └── CurrencyController.java
│       │           ├── service/
│       │           │   └── ExchangeRateService.java
│       │           └── model/
│       │               └── ExchangeRateResponse.java
│       └── resources/
│           ├── application.properties
│           └── templates/
│               └── index.html
└── PLAN.md
```

## Features
1. Dropdown to select source currency
2. Dropdown to select target currency
3. Input field for amount
4. Convert button
5. Display converted result
6. Support forUSD, EUR, major world currencies ( GBP, JPY, INR, CAD, AUD, CHF, CNY, etc.)

## API Integration
- Use ExchangeRate-API (free tier) for real-time rates
- Fallback to static rates if API unavailable

## Implementation Steps
1. Create Maven project with Spring Boot
2. Add dependencies (Spring Web, Thymeleaf)
3. Create REST controller for conversion
4. Create service for API calls
5. Build frontend UI
6. Test the application

## Follow-up Steps
1. Build the project: `mvn clean package`
2. Run the application: `java -jar target/currency-converter-0.0.1-SNAPSHOT.jar`
3. Open browser to: `http://localhost:8080`

