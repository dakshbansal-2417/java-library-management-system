# Step 4: How commands can fail

| Command | Failure | Exception | Message | Thrown by |
|---|---|---|---|---|
| BORROW | Unknown member | `MemberNotFoundException` | `member <id> not found` | `findMember()` |
| BORROW | Unknown item | `ItemNotFoundException` | `item <id> not found` | `findItem()` |
| BORROW | Item not borrowable | `ItemNotAvailableException` | `<id> cannot be borrowed` | `borrow()` |
| BORROW | Item already on loan | `ItemNotAvailableException` | `<id> is on loan` | `borrow()` |
| BORROW | Member at limit | `BorrowLimitExceededException` | `<memberId> has reached the limit of <max>` | `borrow()` |
| RETURN | Unknown item | `ItemNotFoundException` | `item <id> not found` | `findItem()` |
| RETURN | Item not on loan | `ItemNotOnLoanException` | `<id> is not on loan` | `returnItem()` |
| LOANS | Unknown member | `MemberNotFoundException` | `member <id> not found` | `findMember()` |

All these methods are in `Library`.

## Order of checks in borrow()

1. Member exists
2. Item exists
3. Item is borrowable
4. Item is not on loan
5. Member is below the limit

If more than one thing is wrong, only the first error is reported. The brief does not give an order, so this is our design choice.

## Handling errors

- All the exceptions extend `LibraryException`.
- `LibraryException` extends `Exception`, so these are checked exceptions.
- The command loop in `Main` catches `LibraryException`, prints `ERROR <message>` and continues with the next command.

The other commands have no errors listed in the core brief, because input is well-formed. Reservation errors belong to the optional bonus.
