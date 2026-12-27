package com.spring26.section2.group13.movieproductionhouse;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public final class DemoAccountService {
    public record DemoAccount(String id, String name, String role, String email, String password) {}

    private static final List<DemoAccount> ACCOUNTS = List.of(
            new DemoAccount("ACT-001", "Alex Actor", "Actor", "actor@moviehouse.test", "Actor123!"),
            new DemoAccount("FIN-001", "Frank Finance", "Finance", "finance@moviehouse.test", "Finance123!"),
            new DemoAccount("DIR-001", "Dana Director", "Director", "director@moviehouse.test", "Director123!"),
            new DemoAccount("PRO-001", "Parker Producer", "Producer", "producer@moviehouse.test", "Producer123!"),
            new DemoAccount("EXE-001", "Elliot Executive", "Executive", "executive@moviehouse.test", "Executive123!"),
            new DemoAccount("EXH-001", "Eden Exhibitor", "Exhibitor", "exhibitor@moviehouse.test", "Exhibitor123!"),
            new DemoAccount("AUD-001", "Avery Audience", "Audience", "audience@moviehouse.test", "Audience123!"),
            new DemoAccount("CMP-001", "Casey Compliance", "Compliance Officer", "compliance@moviehouse.test", "Compliance123!")
    );

    private DemoAccountService() {}

    public static Optional<DemoAccount> authenticate(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }

        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        return ACCOUNTS.stream()
                .filter(account -> account.email().equals(normalizedEmail)
                        && account.password().equals(password))
                .findFirst();
    }

    public static List<DemoAccount> getAccounts() {
        return ACCOUNTS;
    }

    public static List<String> getRoles() {
        return ACCOUNTS.stream().map(DemoAccount::role).toList();
    }
}
