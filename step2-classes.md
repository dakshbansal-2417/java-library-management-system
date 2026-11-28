# Step 2: Sorting the nouns

## 1. Which nouns are kinds of something else?

**Items**
- Parent: `LibraryItem` (abstract)
- Children: `Book`, `Magazine`, `ReferenceBook`

**Members**
- Parent: `Member` (abstract)
- Children: `Student`, `Staff`, `Faculty`

A Book **is a** LibraryItem, and a Student **is a** Member. The parent holds what its children share. It is abstract because every real item or member is one of the child types.

The brief requires `LibraryItem` to be abstract. Making `Member` abstract is our design choice.

## 2. Which can do something others can't?

Only `Book` and `Magazine` can be borrowed, so only they implement the `Borrowable` interface. It provides their fine rate. `ReferenceBook` does not implement it.

## 3. Which object coordinates everything?

`Library`. It holds the items, the members, the current loans and today's day.

## 4. Does a loan need its own class?

Yes. A `Loan` connects one member to one item, and also has its own data: the borrow day and due day. It can calculate days late and the fine. Without this class, that information would have to be kept in separate places.

## Other nouns

- **Fields:** ID, title, author, issue, name, borrow day, due day, today
- **Values returned or calculated:** borrowing limit, loan period, fine rate, days late, fine
- **Errors:** custom exception classes
- **Program entry:** `Main` reads commands and prints results
