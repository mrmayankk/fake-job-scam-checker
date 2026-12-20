package com.mayank.scam_checker.service;

import com.mayank.scam_checker.dto.CheckRequest;
import com.mayank.scam_checker.dto.CheckResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class ScamCheckService {

    public CheckResponse check(CheckRequest req) {
        int score = 0;
        List<String> flags = new ArrayList<>();
        String text = ((req.message() == null ? "" : req.message()) + " "
                + (req.link() == null ? "" : req.link())).toLowerCase(Locale.ROOT);

        // Rule 1: fee / deposit / paid training (+40) — sabse bada red flag
        if (containsAny(text, "registration fee", "security deposit", "processing fee",
                "training fee", "pay karo", "payment karo", "refundable deposit")) {
            score += 40;
            flags.add("Fee/deposit maanga gaya hai — asli company job ke liye paise nahi maangti.");
        }

        // Rule 2: bina interview direct offer (+25)
        if (containsAny(text, "direct offer", "no interview", "bina interview",
                "offer letter attached", "selected without interview")) {
            score += 25;
            flags.add("Bina interview direct offer — asli process mein interview hota hai.");
        }

        // Rule 3: HR ka personal email (+20)
        String email = req.contactEmail() == null ? "" : req.contactEmail().toLowerCase(Locale.ROOT);
        if (email.endsWith("@gmail.com") || email.endsWith("@yahoo.com")
                || email.endsWith("@outlook.com") || email.endsWith("@hotmail.com")) {
            score += 20;
            flags.add("HR personal email se contact kar raha hai, company domain se nahi.");
        }

        // Rule 4: WhatsApp/Telegram-only process (+15)
        if (containsAny(text, "whatsapp pe", "whatsapp par", "telegram pe", "telegram par",
                "only whatsapp", "whatsapp only")) {
            score += 15;
            flags.add("Poora process WhatsApp/Telegram pe hai, official portal nahi hai.");
        }

        // Rule 5: fresher ke liye unrealistic salary (+15)
        if (req.salaryLpa() != null && req.salaryLpa() >= 8) {
            score += 15;
            flags.add("Fresher role ke liye salary hadd se zyada hai — lalach wala jaal ho sakta hai.");
        }

        // Rule 6: urgency pressure (+10)
        if (containsAny(text, "aaj hi", "seat khatam", "limited seats", "turant pay",
                "within 24 hours", "last chance")) {
            score += 10;
            flags.add("Jaldi karne ka pressure hai — scammer sochne ka time nahi deta.");
        }
        // Rule 7: original documents / blank cheque / bond demand (+15)
        if (containsAny(text, "original documents", "blank cheque", "blank check",
                 "sign bond", "bond sign", "documents submit karo")) {
            score += 15;
            flags.add("Original documents ya blank cheque maanga gaya hai — ye kabhi mat do.");
        }

        score = Math.min(score, 100);
        String verdict = score >= 60 ? "Likely Scam" : score >= 30 ? "Doubtful" : "Safe";
        return new CheckResponse(score, verdict, flags);
    }

    private boolean containsAny(String text, String... words) {
        for (String w : words) {
            if (text.contains(w)) return true;
        }
        return false;
    }
}