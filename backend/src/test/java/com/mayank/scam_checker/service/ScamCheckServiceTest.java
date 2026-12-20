package com.mayank.scam_checker.service;

import com.mayank.scam_checker.dto.CheckRequest;
import com.mayank.scam_checker.dto.CheckResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ScamCheckServiceTest {

    private final ScamCheckService service = new ScamCheckService();

    @Test
    void scamMessageGetsMaxScore() {
        // Arrange
        CheckRequest req = new CheckRequest(
                "XYZ", "Software Intern", 12.0,
                "Direct offer, no interview. Registration fee pay karo aaj hi, WhatsApp pe baat karo",
                "hr.xyz@gmail.com", "");

        // Act
        CheckResponse res = service.check(req);

        // Assert
        assertEquals(100, res.score());
        assertEquals("Likely Scam", res.verdict());
        assertTrue(res.flags().size() >= 4);
    }

    @Test
    void genuineJobIsSafe() {
        CheckRequest req = new CheckRequest(
                "IBM", "Associate System Engineer", 4.5,
                "Apply on our official careers portal. Interview process has coding round and HR round.",
                "careers@ibm.com", "https://careers.ibm.com");

        CheckResponse res = service.check(req);

        assertEquals(0, res.score());
        assertEquals("Safe", res.verdict());
        assertTrue(res.flags().isEmpty());
    }

    @Test
    void onlyFeeDemandIsDoubtful() {
        CheckRequest req = new CheckRequest(
                "ABC", "Java Intern", 3.0,
                "Please pay the registration fee to confirm your seat.",
                "careers@abc.com", "");

        CheckResponse res = service.check(req);

        assertEquals(40, res.score());
        assertEquals("Doubtful", res.verdict());
    }

    @Test
    void personalEmailAloneIsFlaggedButSafe() {
        CheckRequest req = new CheckRequest(
                "ABC", "Java Intern", 3.0,
                "Interview will be scheduled next week.",
                "hr.abc@gmail.com", "");

        CheckResponse res = service.check(req);

        assertEquals(20, res.score());
        assertEquals("Safe", res.verdict());
        assertEquals(1, res.flags().size());
    }
    @Test
    void originalDocumentsDemandIsFlagged() {
        CheckRequest req = new CheckRequest(
            "ABC", "Java Intern", 3.0,
            "Please submit your original documents and a blank cheque.",
            "careers@abc.com", "");

        CheckResponse res = service.check(req);

        assertEquals(15, res.score());
        assertEquals("Safe", res.verdict());
        assertEquals(1, res.flags().size());
    }
}