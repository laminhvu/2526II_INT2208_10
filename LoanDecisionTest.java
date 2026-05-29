import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoanDecisionTest {

    @Test
    void TC01() {
        assertEquals("Invalid Input",
                LoanDecision.evaluate(17,20,700,'C'));
    }

    @Test
    void TC02() {
        assertNotEquals("Invalid Input",
                LoanDecision.evaluate(18,20,700,'C'));
    }

    @Test
    void TC03() {
        assertNotEquals("Invalid Input",
                LoanDecision.evaluate(65,20,700,'C'));
    }

    @Test
    void TC04() {
        assertEquals("Invalid Input",
                LoanDecision.evaluate(66,20,700,'C'));
    }

    @Test
    void TC05() {
        assertEquals("Invalid Input",
                LoanDecision.evaluate(30,4.9,700,'C'));
    }

    @Test
    void TC06() {
        assertNotEquals("Invalid Input",
                LoanDecision.evaluate(30,5.0,700,'C'));
    }

    @Test
    void TC07() {
        assertNotEquals("Invalid Input",
                LoanDecision.evaluate(30,500.0,700,'C'));
    }

    @Test
    void TC08() {
        assertEquals("Invalid Input",
                LoanDecision.evaluate(30,500.1,700,'C'));
    }

    @Test
    void TC09() {
        assertEquals("Invalid Input",
                LoanDecision.evaluate(30,20,299,'C'));
    }

    @Test
    void TC10() {
        assertNotEquals("Invalid Input",
                LoanDecision.evaluate(30,20,300,'C'));
    }

    @Test
    void TC11() {
        assertNotEquals("Invalid Input",
                LoanDecision.evaluate(30,20,850,'C'));
    }

    @Test
    void TC12() {
        assertEquals("Invalid Input",
                LoanDecision.evaluate(30,20,851,'C'));
    }

    @Test
    void TC13() {
        assertEquals("Invalid Input",
                LoanDecision.evaluate(30,20,700,'X'));
    }

    @Test
    void TC14() {
        assertEquals("REJECT",
                LoanDecision.evaluate(30,20,400,'C'));
    }

    @Test
    void TC15() {
        assertEquals("MANUAL REVIEW",
                LoanDecision.evaluate(30,10,750,'C'));
    }

    @Test
    void TC16() {
        assertEquals("REJECT",
                LoanDecision.evaluate(30,10,650,'C'));
    }

    @Test
    void TC17() {
        assertEquals("REJECT",
                LoanDecision.evaluate(30,10,750,'F'));
    }

    @Test
    void TC18() {
        assertEquals("APPROVE",
                LoanDecision.evaluate(30,20,650,'C'));
    }

    @Test
    void TC19() {
        assertEquals("APPROVE",
                LoanDecision.evaluate(30,20,750,'C'));
    }

    @Test
    void TC20() {
        assertEquals("MANUAL REVIEW",
                LoanDecision.evaluate(30,20,650,'F'));
    }

    @Test
    void TC21() {
        assertEquals("MANUAL REVIEW",
                LoanDecision.evaluate(30,20,750,'F'));
    }
}