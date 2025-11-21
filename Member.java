package phese2;

public class Member {

    //  basic information
    private int id;
    private String name;
    private int borrowedCount;

    // Session statistics for this member
    private int numViewBorrowed;
    private int numBorrows;
    private int numReturns;
    private double sessionFees;

    //  statistics for all members
    public static double totalRevenue;
    public static int totalViewBorrowed;
    public static int totalBorrows;
    public static int totalReturns;

    // Constructor
    public Member(int id, String name, int borrowedCount) {
        this.id = id;
        this.name = name;
        this.borrowedCount = borrowedCount;
    }

    // Check if member can borrow a book
    private boolean canBorrow() {
        return borrowedCount < 5;
    }

    // Check if member can return a book
    private boolean canReturn() {
        return borrowedCount > 0;
    }

    // Display current borrowed books count
    public void viewBorrowedCount() {
        System.out.println("View Borrowed Books Count");
        System.out.println("Member: " + this.name + " (ID: " + this.id + ")");
        System.out.println("Currently Borrowed Books: " + this.borrowedCount);

        this.numViewBorrowed++;
        totalViewBorrowed++;
    }

    // Borrow one book
    public boolean borrowOne() {
        if (canBorrow()) {
            borrowedCount++;

            final double FEE = 0.50;

            this.numBorrows++;
            this.sessionFees += FEE;

            totalBorrows++;
            totalRevenue += FEE;

            System.out.println("Book successfully borrowed. Fee: 0.50 credit. Current count: " + borrowedCount);
            return true;

        } else {
            System.out.println("\n*** Operation Failed: Maximum borrow limit reached (5 books). ***");
            return false;
        }
    }

    // Return one book
    public boolean returnOne() {
        if (canReturn()) {
            borrowedCount--;

            this.numReturns++;
            totalReturns++;

            System.out.println("Book successfully returned. Current count: " + borrowedCount);
            return true;

        } else {
            System.out.println("\n*** Operation Failed: You currently have no books to return. ***");
            return false;
        }
    }

    // Display session statistics for the member
    public void displayStatistics() {
        System.out.println("\n--- Session Activity Summary for " + this.name + " ---");
        System.out.println("View Borrowed Count operations: " + this.numViewBorrowed);
        System.out.println("Books Borrowed in this Session: " + this.numBorrows);
        System.out.println("Books Returned in this Session: " + this.numReturns);
        System.out.printf("Total Fees Incurred this Session: %.2f Credits\n", this.sessionFees);
    }

    // Reset session statistics
    public void reset() {
        this.numViewBorrowed = 0;
        this.numBorrows = 0;
        this.numReturns = 0;
        this.sessionFees = 0.0;

        System.out.println("\n**Session statistics reset successfully.**");
    }

    // Getters 
    public int getId() { return id; }
    public String getName() { return name; }
    public int getBorrowedCount() { return borrowedCount; }
}
