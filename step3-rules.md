# Step 3: Giving every rule a home

| Rule | Where it belongs |
|---|---|
| Borrowing limit: Student 3, Staff 4, Faculty 5 | `getMaxItems()` in each member class |
| Loan period: 14, 21 or 30 days | `getLoanPeriod()` in each member class |
| Only books and magazines can be borrowed | `Book` and `Magazine` implement `Borrowable` |
| Fine per day: Book 2, Magazine 1 | `getFinePerDay()` in `Book` and `Magazine` |
| Due day = borrow day + loan period | `Loan` constructor |
| Days late (0 if on time) | `Loan.daysLate(today)` |
| Fine = days late x fine per day | `Loan.fine(today)` |
| One item can be on loan to only one member | `Library.borrow()` |
| A member can't go over their limit | `Library.borrow()` checks, using `getMaxItems()` |
| Library starts on day 0 | `today` field in `Library` |
| Only ADVANCE moves time | `Library.advance()` |
| Report sort orders | Report methods in `Library` |
| SEARCH ignores upper and lower case | `Library.search()` |
| Output format, including NONE | `Main` |
| Errors are caught in one place | Command loop in `Main` |

## Why these places?

- Each member and item type knows its own values.
- `Loan` has the days and the item needed to calculate a fine.
- `Library` can see all the loans, so it can check availability and limits.
- We don't need to check the member type to find a limit. Calling `member.getMaxItems()` runs the method for that type of member. This is method overriding.

`Main` still checks the type text once, in ADD_MEMBER, to decide which object to create. No borrowing rule is kept there.
