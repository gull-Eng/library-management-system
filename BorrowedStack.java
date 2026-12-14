import java.util.Stack;
import java.time.LocalDate;

public class BorrowedStack {
    private Stack<Integer> id;
    private Stack<Long> bookReference;
    private Stack<LocalDate> borrowDates;
    private static final int MAX_BORROW_DAYS = 5;
    private static final int FINE_AMOUNT_PER_DAY = 20;

    public BorrowedStack() {
        id = new Stack<>();
        bookReference = new Stack<>();
        borrowDates = new Stack<>();
    }

    public void addStudent(int bid, long ref) {
        id.push(bid);
        bookReference.push(ref);
        borrowDates.push(LocalDate.now());
    }

    public long checkBookBorrowed(int bid) {
        if (id.isEmpty() || bookReference.isEmpty()) {
            return -1;
        }

        for (int i = 0; i < id.size(); i++) {
            int savedId = id.get(i);
            long savedRef = bookReference.get(i);
            if (bid == savedId) {
                id.remove(i);
                bookReference.remove(i);
                borrowDates.remove(i);
                return savedRef;
            }
        }
        return -1;
    }

    public int FineApplied(int bid) {
        LocalDate currentDate = LocalDate.now();
        if (id.contains(bid)) {
            int borrowerIndex = id.indexOf(bid);
            //Add values of 20 March So, we can see the Fine Applied Implementation
            LocalDate borrowDate = LocalDate.of(2024, 3, 20);

            long daysBorrowed = calculateDaysDifference(currentDate, borrowDate);

            if (daysBorrowed > MAX_BORROW_DAYS) {
                int daysExceeded = (int) (daysBorrowed - MAX_BORROW_DAYS);
                int fineAmount = daysExceeded * FINE_AMOUNT_PER_DAY;

                // Display student information along with fine details
                displayStudentInfo(bid, bookReference.get(borrowerIndex), currentDate, borrowDate.plusDays(MAX_BORROW_DAYS));

                return fineAmount;
            }
        }
        return 0;
    }

    private void displayStudentInfo(int bid, long bookRef, LocalDate currentDate, LocalDate dueDate) {
        System.out.println("Student ID: " + bid);
        System.out.println("Borrowed Book Reference: " + bookRef);
        System.out.println("Current Date: " + currentDate);
        System.out.println("Due Date: " + dueDate);
    }

    private long calculateDaysDifference(LocalDate startDate, LocalDate endDate) {
        long daysDifference = 0;
        while (!startDate.isEqual(endDate)) {
            startDate = startDate.plusDays(1);
            daysDifference++;
        }
        return daysDifference;
    }

    public void displayBorrowedDetails() {
        for (int i = 0; i < id.size(); i++) {
            System.out.println("Borrowed Id : " + id.get(i)
                    + "\tBook : " + bookReference.get(i)
                    + "\tDate : " + borrowDates.get(i));
        }
    }
public  boolean ispresent(int id){
    boolean check=true;
     for (int i = 0; i < id.size(); i++) {
           int Id = id.get(i);
               
        if(id==Id){
            System.out.println("book is not present");
        }
    }
    return false;
    }
    public void BorrowedStudent() {
        this.addStudent(11520, 3);
        this.addStudent(11521, 12);
        this.addStudent(11522, 5);
        this.addStudent(11523, 15);
        this.addStudent(11524, 5);
    }
}