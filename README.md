# Personal Budget Tracker

## Project Description
I am choosing to make a Personal Budget Tracker to allow users to enter their income and expenses, organize all their spending habits into categories, and keep track of the remaining balance they have.  The categories will help users see the breakdown of where they are spending their money and whether they are staying within their budget.  

## Why I Chose This Project

I chose this project because budgeting is something I am interested in learning more about. I enjoy keeping track of finances and wanted to create a program that could help organize income and expenses in one place.

## Java Concepts Used

This project demonstrates the following Java concepts:

1. **Classes and Objects:** The Transaction class stores information about each transaction.
2. **Methods:** Separate methods handle adding transactions, viewing transactions, displaying summaries, and saving and loading data.
3. **Decision Making:** If/else statements and switch statements control program decisions.
4. **Loops:** While and for-each loops allow the menu to repeat and transactions to be processed.
5. **Collections:** An ArrayList stores multiple transactions.
6. **File I/O:** Transactions are saved to and loaded from a text file.

Exception handling with try/catch is also used to handle invalid amounts and file errors.

## Program Features

- Add income.
- Add expenses.
- Assign categories to transactions.
- View all recorded transactions.
- View total income and expenses.
- Calculate the remaining balance.
- Save transactions when exiting.
- Load previously saved transactions when starting the program.

## How to Run the Program

1. Open the project in IntelliJ IDEA.
2. Open `Main.java`.
3. Run the `main()` method.
4. Choose an option from the menu.
5. Select Exit to save your transactions.

Transactions are stored in `transactions.txt` in the project directory.

## Example Output

```text
PERSONAL BUDGET TRACKER

MAIN MENU
1. Add Income
2. Add Expense
3. View Transactions
4. View Budget Summary
5. Exit

========== BUDGET SUMMARY ==========
Total Income:       $2500.00
Total Expenses:     $75.00
Remaining Balance:  $2425.00
====================================
```

## Screenshot

A screenshot of the running program will be included here.
<img width="301" height="384" alt="image" src="https://github.com/user-attachments/assets/ea9ee419-e592-411a-8392-63cbb40f0dd1" />

## Future Improvements

In the future, I would like to add features such as monthly spending limits, the ability to search transactions by category, and a more detailed spending summary.

## Reflection
I created a Personal Budget Tracker. I chose this project because I watch Youtubers who help people manager their budget and I'm very concious about how I spend my money. In this project, I used java concepts like classes and objects, methods, decision making, loops, collections, and File I/O. The most difficult part of the project was getting the transactions to stay displayed even after closing out the program. I wasn't sure at first how to make it stay. I'm really proud of myself for figuring out how to get the transactions to stay. If I had to add something, I would try to add something that notifies you when you go over budget in a certain category. This project demonstates what I have learned in Java by combining multiple programming concepts into a working application. I used classes and objects to organize transaction information, methods to separate different tasks, and if/else and switch statements to make decisions within the program. This project helped me understand how different Java concepts work together to create a useful program.
