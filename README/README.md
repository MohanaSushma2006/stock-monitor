# Stock Monitor (Java API Project)

The **Stock Monitor** is a console-based Java application that allows users to fetch real-time stock market data using an external API. Users can enter a stock symbol (e.g., IBM, AAPL) and instantly view the latest price, percentage change, and trading date.

This project demonstrates API integration, JSON data handling, and real-time data processing using Core Java.

## Technologies Used

* **Java (Core Java)**
* **REST API (Alpha Vantage)**
* **HTTP Protocol (GET Request)**
* **JSON Data Handling**
* **Scanner (User Input)**
* **Exception Handling**

## Features

* Fetch real-time stock data
* Display stock price, change percentage, and date
* User-friendly console menu
* Continuous execution using loop
* Error handling for API/network issues

## How to Run

### 1. Clone the repository

```
git clone https://github.com/your-username/stock-monitor.git
```

### 2. Open in VS Code / IDE

### 3. Compile the program

```
javac Main.java
```

### 4. Run the program

java Main


## API Setup

This project uses the Alpha Vantage API.

1. Get your free API key from:
   [https://www.alphavantage.co/support/#api-key](https://www.alphavantage.co/support/#api-key)
2. Replace in code:

```
static String API_KEY = "YOUR_API_KEY";
```


## Sample Output

```
========================
   STOCK DETAILS
========================
Symbol : IBM
Price  : 189.23 USD
Change : +1.25%
Date   : 2026-06-19
========================
```


## Security Note

API keys should not be exposed in public repositories.
For better security, use environment variables instead of hardcoding keys.

## Future Improvements

* Multiple stock comparison
* Save stock history
* Price alert system
* GUI version (JavaFX/Swing)
* Web-based dashboard (Spring Boot)

## Author

**A. Mohana Sushma**
B.Tech CSE Student

## Conclusion

This project is a simple yet powerful demonstration of integrating real-time APIs using Java. It serves as a strong foundation for building advanced financial or data-driven applications.


---
