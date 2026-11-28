import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Library {
    // TreeMap keeps its keys (IDs) in sorted order
    private Map<String, LibraryItem> items = new TreeMap<>();
    private Map<String, Member> members = new TreeMap<>();
    private Map<String, Loan> loans = new TreeMap<>(); // key is the item ID
    private int today = 0;

    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
    }

    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    private LibraryItem findItem(String itemId) throws ItemNotFoundException {
        LibraryItem item = items.get(itemId);
        if (item == null) {
            throw new ItemNotFoundException("item " + itemId + " not found");
        }
        return item;
    }

    private Member findMember(String memberId) throws MemberNotFoundException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new MemberNotFoundException("member " + memberId + " not found");
        }
        return member;
    }

    // Returns the due day
    public int borrow(String memberId, String itemId) throws LibraryException {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        }
        if (loans.containsKey(itemId)) {
            throw new ItemNotAvailableException(itemId + " is on loan");
        }
        if (getLoans(memberId).size() >= member.getMaxItems()) {
            throw new BorrowLimitExceededException(
                    memberId + " has reached the limit of " + member.getMaxItems());
        }

        Loan loan = new Loan(item, member, today);
        loans.put(itemId, loan);
        return loan.getDueDay();
    }

    // Returns the fine
    public int returnItem(String itemId) throws LibraryException {
        findItem(itemId);
        Loan loan = loans.get(itemId);
        if (loan == null) {
            throw new ItemNotOnLoanException(itemId + " is not on loan");
        }
        loans.remove(itemId);
        return loan.fine(today);
    }

    public int advance(int days) {
        today = today + days;
        return today;
    }

    public int getToday() {
        return today;
    }

    // Returns null if the item is not on loan
    public Loan getLoanOfItem(String itemId) {
        return loans.get(itemId);
    }

    public List<LibraryItem> search(String text) {
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(text.toLowerCase())) {
                result.add(item);
            }
        }
        // Items with the same title stay in ID order
        result.sort(Comparator.comparing(item -> item.getTitle()));
        return result;
    }

    public List<Loan> getLoans(String memberId) throws MemberNotFoundException {
        Member member = findMember(memberId);
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans.values()) {
            if (loan.getMember() == member) {
                result.add(loan);
            }
        }
        // loans is already in item ID order, and sort keeps that order for ties
        result.sort(Comparator.comparing(loan -> loan.getDueDay()));
        return result;
    }

    public List<Loan> getOverdue() {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans.values()) {
            if (loan.isOverdue(today)) {
                result.add(loan);
            }
        }
        // Earliest due day means most days late; ties stay in item ID order
        result.sort(Comparator.comparing(loan -> loan.getDueDay()));
        return result;
    }

    public List<LibraryItem> getInventory() {
        return new ArrayList<>(items.values());
    }
}
