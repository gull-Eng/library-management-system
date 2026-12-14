import java.util.Scanner;

public class LMS {
    //Random borrowed ID
    private static int borrowed = 11526;
    //Entry Point of Book's BST
    private static BooksBST<Book>.Node<Book> root;

    public static void main(String[] args) {


        // registerStudent() will use for have some students for testing purpose
        LinkedList<Student> studentList = registerStudent();
        // books() will use for have some Books for testing purpose
        BooksBST<Book> booksBST = books();
        //Store the root of our BST
        root = booksBST.root;
        //For Borrowing details
        BorrowedStack borrowedStack = new BorrowedStack();
        //Input from User
        Scanner input = new Scanner(System.in);
        message("---WELCOME TO LIBRARY---");
        System.out.print("Press 1: Access as a Manger\nPress 2: Access as a Student\nPress 0: For Closing the LMS: ");

        int Menu = input.nextInt();
        //Input Validation
        while (Menu < 0 || Menu > 2) {
            System.out.print("Press the number Again !(0-2): ");
            Menu = input.nextInt();
        }
        //Based on Menu's Input
        //Exit
        if (Menu == 0) {
            System.out.println("Exit!");
            return;
        }
        //Manger
        else if (Menu == 1) {
            message("You are Accessing as a Manger");
            boolean check = true;
            while (check) {
                //Message
                System.out.print("\n\tPress 1 for Add new Book\n\t" + "Press 2 for Remove the Book\n\t" + "Press 3 for Update the Book\n\t" + "Press 4 for Searching the Book\n\t" + "Press 5 for display all Borrowed Books\n\t" + "Press 6 for display all the Books\n\t" + "Press 7 for display all the Students\n\t" + "Press 0 for Exit: ");
                //Options
                int MangerOption = input.nextInt();
                //Insert Book
                if (MangerOption == 1) {
                    boolean checkS = true;
                    while (checkS) {
                        //After getting the input of Book insert the ref in Book's BST
                        booksBST.insert(input());
                        //Check if Manger wants to Add again
                        System.out.print("Book Added successfully !\nFor add another Book press 1 \npress 0 for Exit!");
                        int num1 = input.nextInt();
                        checkS = inputValidation(num1);
                    }
                }
                //Remove Book
                else if (MangerOption == 2) {
                    boolean checkS = true;
                    while (checkS) {
                        System.out.print("Press Book's Reference Number :");
                        long refNo = input.nextLong();
                        //Book Remove
                        if (booksBST.getBookByRef(root, refNo) == null) {
                            System.out.println("Book Not Found in the record !\n");
                            checkS = false;
                        }else{
                        System.out.println(booksBST.getBookByRef(root, refNo).toString());
                        booksBST.remove(booksBST.getBookByRef(root, refNo));
                        //Remove again
                        System.out.print("Book Remove successfully !\nFor Remove another Book press 1 \npress 0 for Exit :");
                        int num1 = input.nextInt();
                        checkS = inputValidation(num1);
                        }
                    }
                }
                //update Book details
                else if (MangerOption == 3) {
                    boolean checkS = true;
                    while (checkS) {
                        System.out.print("Press Book's Reference Number (you want to update) :");
                        long refNo = input.nextLong();
                        //First search Book by reference
                        if (booksBST.getBookByRef(root, refNo) == null) {
                            System.out.println("Book Not Found in the record !\n");
                            checkS = false;
                        } else {
                            System.out.println("Fill the updated Info Below !\n");
                            Book updatedBook = input();
                            //Book update
                            booksBST.update(booksBST.getBookByRef(root, refNo), updatedBook);
                            System.out.println("Book Update successfully !");
                        }
                        //Remove again
                        System.out.print("\nFor Update another Book press 1 \npress 0 for Exit :");
                        int num1 = input.nextInt();
                        checkS = inputValidation(num1);
                    }
                }
                //Search
                else if (MangerOption == 4) {
                    boolean checkS = true;
                    while (checkS) {
                        System.out.print("Press Book's Reference Number :");
                        long refNo = input.nextLong();
                        //First search Book by reference
                        if (booksBST.getBookByRef(root, refNo) == null) {
                            System.out.println("Book Not Found in the record !");
                        } else {
                            Book data = booksBST.getBookByRef(root, refNo);
                            System.out.println("Book Found successfully !\n" + data);
                        }
                        //Remove again
                        System.out.print("\nFor Searching another Book press 1 \npress 0 for Exit :");
                        int num1 = input.nextInt();
                        checkS = inputValidation(num1);
                    }

                }
                //display
                else if (MangerOption == 5) {
                    borrowedStack.BorrowedStudent();
                    message("Borrowed Books");
                    borrowedStack.displayBorrowedDetails();
                }
                //Display all the books
                else if (MangerOption == 6) {
                    booksBST.display();
                }//Display all Registered Students
                else if (MangerOption == 7) {
                    LMS.message("Registered Student");
                    studentList.display();
                    System.out.print("Press 1 to remove any Registered Student \nPress 0 to exit: ");
                    int regStudent = input.nextInt();
                    if (inputValidation(regStudent)) {
                        System.out.print("Press the id of Register you want to remove: ");
                        int regStdId = input.nextInt();
                        if (studentList.delete(regStdId) == null) {
                            System.out.println("Student Not found!");
                        } else {
                            System.out.println("The student deleted Successfully!");
                        }
                    }
                } else if (MangerOption == 0) {
                    System.out.println("\tExit!");
                    return;
                }
            }
        }
        //Student
        else if (Menu == 2) {
            borrowedStack.BorrowedStudent();
            message("You have logged as a Student");
            boolean outerCheck = true;
            while (outerCheck) {
                //Message
                System.out.print("\n\tPress 1 for Finding the Book\n\t" + "Press 2 for Borrow new Book\n\t" + "Press 3 for Return Book \n\t" + "Press 0 for Exit :");
                //Options
                int studentOption = input.nextInt();
                //Exit
                if (studentOption == 0) {
                    System.out.println("Exit!");
                    outerCheck = false;
                }
                //Search book in Library
                else if (studentOption == 1) {
                    System.out.print("Press the name of the book :");
                    String name = input.next();
                    //Implement that method for searching
                    if (booksBST.getBookByName(root, name) == null) {
                        System.out.println("The Book is currently not available !");
                    } else {
                        System.out.println(booksBST.getBookByName(root, name));
                    }
                }
                //Borrow Books
                if (studentOption == 2) {
                    System.out.print("Press your Student Id: ");
                    int id = input.nextInt();
                    if (studentList.getStudent(id) == null) {
                        System.out.println("Your are not Eligible for Borrowing!\n" + "(You are not registered as a Student!)");
                    } else {
                        System.out.println("Press the name of the book you want to borrow !");
                        String bookName = input.next().toUpperCase();
                        Book b = booksBST.getBookByName(root, bookName);
                        //Already initialize with 11526
                        int borrowedId = borrowed;
                        borrowed++;
                        borrowedStack.addStudent(borrowedId, b.getReferenceNo());


                        message("Borrow Slip");
                        System.out.println("Borrowed Id : " + borrowedId + "\nStudent ID: " + studentList.getStudent(id).toString() + "\n" + b + "\nTotal Charges: " + 500 + "\nFine after Due date is " + 20 + " Per day!");
                    }
                }
                //Return already borrowed book
                else if (studentOption == 3) {
                    borrowedStack.BorrowedStudent();
                    System.out.print("Press Borrowed Id : ");
                    int borrowedId = input.nextInt();
                    long result = borrowedStack.checkBookBorrowed(borrowedId);
                    if (result == -1) {
                        System.out.println("The book is not found in record !(Kindly check the Borrowed id!)");
                    } else {
                        message("Return Slip");
                        System.out.println(booksBST.getBookByRef(root, result));
                        int fineAmount = borrowedStack.FineApplied(borrowedId);

                        if (fineAmount > 0) {
                            System.out.println("Fine applied!");
                            System.out.println("Fine Amount: " + fineAmount);
                        } else if (fineAmount == 0) {
                            System.out.println("No fine applied.");
                        } else {
                            System.out.println("Student not found or has no borrowed books.");
                        }
                    }
                }
            }
        }
    }
public static void isbookpresent(referenceNo, String name, String authorName, int edition){
    if(book.)
}
    private static boolean inputValidation(int num1) {
        Scanner input = new Scanner(System.in);
        //Input Validation
        while (num1 < 0 || num1 > 1) {
            System.out.println("Press the number Again !(0-1)");
            num1 = input.nextInt();
        }
        if (num1 == 0) {
            return false;
        }
        return true;
    }

    private static void message(String msg) {

        System.out.println("**************************************************************************");
        System.out.println("\t\t\t\t\t" + msg);
        System.out.println("**************************************************************************");

    }

    private static Book input() {
        Scanner objS = new Scanner(System.in);
        System.out.print("Press Book Reference Number :");
        long refNo = objS.nextLong();
        System.out.print("Press Book Name :");
        String bookName = objS.next().toUpperCase();
        System.out.print("Press Author :");
        String authorName = objS.next();
        System.out.print("Press Edition :");
        int edition = objS.nextInt();
        //Return Book back to Instance
        return new Book(refNo, bookName, authorName, edition);

    }

    private static LinkedList<Student> registerStudent() {
        LinkedList<Student> studentList = new LinkedList<>();
        Student s1 = new Student("ALI", "SE", 211370029);
        Student s2 = new Student("Ahmed", "CS", 221370038);
        Student s3 = new Student("Najma", "MassCom", 22127018);
        Student s4 = new Student("Amina", "BBA", 191370008);
        Student s5 = new Student("Saba", "Mass-Com", 221370068);
        Student s6 = new Student("Naima", "English", 221370026);
        Student s7 = new Student("Awais", "SE", 121370010);
        Student s8 = new Student("Babar", "English", 221370020);
        Student s9 = new Student("Usman", "CS", 221370001);
        Student s10 = new Student("Safa", "DS", 221370002);

        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        studentList.add(s5);
        studentList.add(s6);
        studentList.add(s7);
        studentList.add(s8);
        studentList.add(s9);
        studentList.add(s10);
        return studentList;
    }

    private static BooksBST<Book> books() {
        BooksBST<Book> booksBST = new BooksBST<>();

        Book b1 = new Book(3, "PF", "Steward", 7);
        Book b2 = new Book(12, "OOP", "Harry", 1);
        Book b3 = new Book(5, "DSA", "KSI", 2);
        Book b4 = new Book(15, "Assembly", "Simon", 1);
        Book b5 = new Book(18, "Discrete", "Vikram", 3);
        Book b6 = new Book(13, "Maths", "Ethan", 2);

        booksBST.insert(b1);
        booksBST.insert(b2);
        booksBST.insert(b3);
        booksBST.insert(b4);
        booksBST.insert(b5);
        booksBST.insert(b6);
        return booksBST;
    }
}
