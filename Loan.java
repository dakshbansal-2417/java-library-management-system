public class Loan {
    private LibraryItem item;
    private Member member;
    private int borrowDay;
    private int dueDay;

    public Loan(LibraryItem item, Member member, int borrowDay) {
        this.item = item;
        this.member = member;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + member.getLoanPeriod();
    }

    public LibraryItem getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }

    public int getDueDay() {
        return dueDay;
    }

    public boolean isOverdue(int today) {
        return today > dueDay;
    }

    public int daysLate(int today) {
        if (isOverdue(today)) {
            return today - dueDay;
        }
        return 0;
    }

    public int fine(int today) {
        // Only Borrowable items are ever put on loan, so this cast is safe
        Borrowable borrowable = (Borrowable) item;
        return daysLate(today) * borrowable.getFinePerDay();
    }
}
