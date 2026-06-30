# Financial Forecasting using Recursion

## Overview

This project demonstrates a recursive approach to predict the future value of an investment based on a fixed annual growth rate.

## Project Structure

```
FinancialForecastExample/
│── FinancialForecast.java
└── README.md
```

## Features

- Recursion
- Future Value Calculation
- Financial Forecasting
- Time Complexity Analysis

## Algorithm

1. If the number of years is 0, return the current amount.
2. Otherwise, recursively calculate the value for the previous year.
3. Multiply the result by (1 + growthRate).

## Time Complexity

- Best Case: **O(1)** (when years = 0)
- Worst Case: **O(n)**

## Space Complexity

- **O(n)** due to recursive call stack.

## How to Compile

```bash
javac FinancialForecast.java
```

## How to Run

```bash
java FinancialForecast
```

## Expected Output

```
Current Amount : ₹10000.0
Growth Rate : 10.0%
Years : 5
Future Value : ₹16105.1
```

## Author

Harini
