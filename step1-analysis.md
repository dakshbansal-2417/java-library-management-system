# Step 1: Reading the brief

## Nouns (candidate classes or data)

- **System:** library, program, command, command loop, report, error
- **Items:** item (LibraryItem), book, magazine, reference book, Borrowable, catalogue
- **Members:** member, student, staff, faculty
- **Lending:** loan, reservation (bonus), reservation queue (bonus)
- **Details:** ID, title, author, issue, name, type, status, day, due day, loan period, borrowing limit, days late, fine, fine rate

## Verbs (candidate methods)

| Action | Command |
|---|---|
| Add a book, magazine or reference book | ADD_BOOK, ADD_MAGAZINE, ADD_REFERENCE |
| Add a member | ADD_MEMBER |
| Borrow (lend) an item | BORROW |
| Return an item and calculate the fine | RETURN |
| Advance time | ADVANCE |
| Search titles | SEARCH |
| List a member's loans | LOANS |
| List overdue loans | OVERDUE |
| List all items and their status | INVENTORY |
| Reserve an item (bonus) | RESERVE |

Other actions: read commands, print results, sort report rows, throw and catch errors.

## Rules

### Items

| Type | Borrowable | Fine per day late |
|---|---|---|
| Book | Yes | ₹2 |
| Magazine | Yes | ₹1 |
| ReferenceBook | No | None |

- All three extend the abstract class `LibraryItem`.
- Only `Book` and `Magazine` implement the interface `Borrowable`.
- Items decide whether they can be borrowed and their fine rate.

### Members

| Type | Maximum items | Loan period |
|---|---|---|
| Student | 3 | 14 days |
| Staff | 4 | 21 days |
| Faculty | 5 | 30 days |

- Members decide how many items they may hold and for how long.

### Loans and time

- The library starts on day 0.
- Only ADVANCE moves time forward. The system clock is never used.
- Due day = borrow day + member's loan period.
- Fine = days late × item's fine rate.
- Returning on or before the due day gives no fine.
- An item can be on loan to only one member at a time.

### Input and errors

- Read one command per line until input ends, and print each result.
- Fields are separated by `|`.
- Commands are well-formed, and IDs in ADD_ commands are unique.
- Every failure is a custom exception, caught in one place: the command loop.
- After `ERROR <message>`, continue with the next command.

### Output

- Output must match the expected format exactly.
- A report with no rows prints `NONE`.
- SEARCH ignores upper and lower case.
- OVERDUE shows the fine owed as of today.

| Report | Line format | Sort order |
|---|---|---|
| SEARCH | `id\|TYPE\|title` | By title |
| LOANS | `itemId\|title\|dueDay` | Due day, then item ID |
| OVERDUE | `itemId\|memberId\|daysLate\|fine` | Most days late first, then item ID |
| INVENTORY | `itemId\|TYPE\|status` | By item ID |

- TYPE is `BOOK`, `MAGAZINE` or `REFERENCE`.
- Status is `AVAILABLE`, `ON_LOAN|memberId` or `NOT_BORROWABLE`.

### Reservations (optional bonus)

- Only an item that is on loan can be reserved.
- A member can't reserve an item they hold, or reserve the same item twice.
- On return, the item goes to the first member in the queue who is below their limit.
- Members at their limit are skipped but stay in the queue.
