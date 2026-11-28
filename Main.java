import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            // All library errors are caught here, in one place
            try {
                processCommand(line, library);
            } catch (LibraryException e) {
                System.out.println("ERROR " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void processCommand(String line, Library library) throws LibraryException {
        // | is special in split, so it is written as \\|  (-1 keeps empty fields)
        String[] parts = line.split("\\|", -1);

        switch (parts[0]) {
            case "ADD_BOOK":
                library.addItem(new Book(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "ADD_MAGAZINE":
                library.addItem(new Magazine(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "ADD_REFERENCE":
                library.addItem(new ReferenceBook(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "ADD_MEMBER":
                library.addMember(createMember(parts[1], parts[2], parts[3]));
                System.out.println("OK");
                break;
            case "BORROW":
                System.out.println("OK due on day " + library.borrow(parts[1], parts[2]));
                break;
            case "RETURN":
                System.out.println("OK fine " + library.returnItem(parts[1]));
                break;
            case "ADVANCE":
                int days = Integer.parseInt(parts[1]);
                System.out.println("OK today is day " + library.advance(days));
                break;
            case "SEARCH":
                printSearch(library.search(parts[1]));
                break;
            case "LOANS":
                printLoans(library.getLoans(parts[1]));
                break;
            case "OVERDUE":
                printOverdue(library.getOverdue(), library.getToday());
                break;
            case "INVENTORY":
                printInventory(library);
                break;
        }
    }

    // The only place where the type text is turned into a Member object
    private static Member createMember(String id, String name, String type) {
        if (type.equals("STUDENT")) {
            return new Student(id, name);
        } else if (type.equals("STAFF")) {
            return new Staff(id, name);
        }
        return new Faculty(id, name);
    }

    private static void printSearch(List<LibraryItem> items) {
        if (items.isEmpty()) {
            System.out.println("NONE");
        }
        for (LibraryItem item : items) {
            System.out.println(item.getId() + "|" + item.getType() + "|" + item.getTitle());
        }
    }

    private static void printLoans(List<Loan> loans) {
        if (loans.isEmpty()) {
            System.out.println("NONE");
        }
        for (Loan loan : loans) {
            LibraryItem item = loan.getItem();
            System.out.println(item.getId() + "|" + item.getTitle() + "|" + loan.getDueDay());
        }
    }

    private static void printOverdue(List<Loan> loans, int today) {
        if (loans.isEmpty()) {
            System.out.println("NONE");
        }
        for (Loan loan : loans) {
            System.out.println(loan.getItem().getId() + "|" + loan.getMember().getId() + "|"
                    + loan.daysLate(today) + "|" + loan.fine(today));
        }
    }

    private static void printInventory(Library library) {
        List<LibraryItem> items = library.getInventory();
        if (items.isEmpty()) {
            System.out.println("NONE");
        }
        for (LibraryItem item : items) {
            Loan loan = library.getLoanOfItem(item.getId());
            String status;
            if (!(item instanceof Borrowable)) {
                status = "NOT_BORROWABLE";
            } else if (loan == null) {
                status = "AVAILABLE";
            } else {
                status = "ON_LOAN|" + loan.getMember().getId();
            }
            System.out.println(item.getId() + "|" + item.getType() + "|" + status);
        }
    }
}
