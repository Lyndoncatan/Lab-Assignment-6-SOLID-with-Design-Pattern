package library;

/**
 * TestProgram — validates the refactored NEU Library system.
 * 
 * This program demonstrates that:
 * 1. Students can borrow ANY type of library resource through a single method.
 * 2. New resource types (AudioBook, EJournal) work without modifying Student.
 * 3. Availability checks and return operations work correctly.
 * 4. The system properly handles edge cases (double borrow, returning un-borrowed items).
 */
public class TestProgram {

    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {

        System.out.println("=============================================================");
        System.out.println("   NEU Library System — Test Program");
        System.out.println("   Dependency Inversion Principle (DIP) Refactoring");
        System.out.println("=============================================================\n");

        // ── Create library resources ─────────────────────────────────
        Book book = new Book("Clean Code", "Robert C. Martin");
        Thesis thesis = new Thesis("AI in Education", "Computer Science");
        Capstone capstone = new Capstone("Smart Campus System", "BSIT");
        Journal journal = new Journal("IEEE Software Engineering", "Vol. 48");
        Newspaper newspaper = new Newspaper("Philippine Daily Inquirer", "2026-04-06");
        InternetAccess internet = new InternetAccess("Wi-Fi Session A", 60);
        AudioBook audioBook = new AudioBook("Atomic Habits", "James Clear", 320);
        EJournal eJournal = new EJournal("ACM Computing Surveys", "https://dl.acm.org", "Vol. 55");

        // ── Create students ──────────────────────────────────────────
        Student alice = new Student("2024-00001", "Alice Santos");
        Student bob = new Student("2024-00002", "Bob Reyes");

        // ══════════════════════════════════════════════════════════════
        // TEST 1: Borrowing existing resource types
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 1: Borrow existing resource types (Book, Thesis, etc.)");
        System.out.println("──────────────────────────────────────────────────────────");

        assertTrue("Borrow Book", alice.borrowResource(book));
        assertTrue("Borrow Thesis", alice.borrowResource(thesis));
        assertTrue("Borrow Capstone", alice.borrowResource(capstone));
        assertTrue("Borrow Journal", bob.borrowResource(journal));
        assertTrue("Borrow Newspaper", bob.borrowResource(newspaper));
        assertTrue("Borrow Internet Access", bob.borrowResource(internet));
        System.out.println();

        // ══════════════════════════════════════════════════════════════
        // TEST 2: Borrowing NEW / future resource types
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 2: Borrow NEW resource types (AudioBook, EJournal)");
        System.out.println("  → Demonstrates DIP: no changes needed in Student class");
        System.out.println("──────────────────────────────────────────────────────────");

        assertTrue("Borrow AudioBook", alice.borrowResource(audioBook));
        assertTrue("Borrow EJournal", bob.borrowResource(eJournal));
        System.out.println();

        // ══════════════════════════════════════════════════════════════
        // TEST 3: Cannot borrow an already-borrowed resource
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 3: Attempt to borrow an already-borrowed resource");
        System.out.println("──────────────────────────────────────────────────────────");

        assertFalse("Double-borrow Book should fail", bob.borrowResource(book));
        assertFalse("Double-borrow AudioBook should fail", bob.borrowResource(audioBook));
        System.out.println();

        // ══════════════════════════════════════════════════════════════
        // TEST 4: Verify borrowed resource counts
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 4: Verify borrowed resource counts");
        System.out.println("──────────────────────────────────────────────────────────");

        assertEquals("Alice borrowed count", 4, alice.getBorrowedResources().size());
        assertEquals("Bob borrowed count", 4, bob.getBorrowedResources().size());
        System.out.println();

        // ══════════════════════════════════════════════════════════════
        // TEST 5: Returning resources
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 5: Return resources");
        System.out.println("──────────────────────────────────────────────────────────");

        assertTrue("Return Book", alice.returnResource(book));
        assertTrue("Book is available again", book.isAvailable());
        assertTrue("Return AudioBook", alice.returnResource(audioBook));
        assertTrue("AudioBook is available again", audioBook.isAvailable());
        System.out.println();

        // ══════════════════════════════════════════════════════════════
        // TEST 6: Cannot return a resource you did not borrow
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 6: Attempt to return a resource not borrowed by student");
        System.out.println("──────────────────────────────────────────────────────────");

        assertFalse("Bob cannot return Alice's Thesis", bob.returnResource(thesis));
        System.out.println();

        // ══════════════════════════════════════════════════════════════
        // TEST 7: Re-borrow a returned resource
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 7: Re-borrow a previously returned resource");
        System.out.println("──────────────────────────────────────────────────────────");

        assertTrue("Bob borrows the returned Book", bob.borrowResource(book));
        assertFalse("Book is no longer available", book.isAvailable());
        System.out.println();

        // ══════════════════════════════════════════════════════════════
        // TEST 8: Verify final state
        // ══════════════════════════════════════════════════════════════
        System.out.println("──────────────────────────────────────────────────────────");
        System.out.println("TEST 8: Final state verification");
        System.out.println("──────────────────────────────────────────────────────────");

        assertEquals("Alice final borrowed count", 2, alice.getBorrowedResources().size());
        assertEquals("Bob final borrowed count", 5, bob.getBorrowedResources().size());

        System.out.println("\n  Alice's borrowed resources:");
        for (LibraryResource r : alice.getBorrowedResources()) {
            System.out.println("    - " + r);
        }

        System.out.println("\n  Bob's borrowed resources:");
        for (LibraryResource r : bob.getBorrowedResources()) {
            System.out.println("    - " + r);
        }

        // ── Summary ─────────────────────────────────────────────────
        System.out.println("\n=============================================================");
        System.out.println("   TEST SUMMARY");
        System.out.println("=============================================================");
        System.out.println("  Passed: " + testsPassed);
        System.out.println("  Failed: " + testsFailed);
        System.out.println("  Total : " + (testsPassed + testsFailed));
        System.out.println("  Result: " + (testsFailed == 0 ? "ALL TESTS PASSED ✓" : "SOME TESTS FAILED ✗"));
        System.out.println("=============================================================");
    }

    // ── Assertion Helpers ────────────────────────────────────────────

    private static void assertTrue(String testName, boolean condition) {
        if (condition) {
            testsPassed++;
            System.out.println("  ✓ PASS: " + testName);
        } else {
            testsFailed++;
            System.out.println("  ✗ FAIL: " + testName + " (expected true, got false)");
        }
    }

    private static void assertFalse(String testName, boolean condition) {
        if (!condition) {
            testsPassed++;
            System.out.println("  ✓ PASS: " + testName);
        } else {
            testsFailed++;
            System.out.println("  ✗ FAIL: " + testName + " (expected false, got true)");
        }
    }

    private static void assertEquals(String testName, int expected, int actual) {
        if (expected == actual) {
            testsPassed++;
            System.out.println("  ✓ PASS: " + testName + " = " + actual);
        } else {
            testsFailed++;
            System.out.println("  ✗ FAIL: " + testName + " (expected " + expected + ", got " + actual + ")");
        }
    }
}
