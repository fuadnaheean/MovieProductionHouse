package com.spring26.section2.group13.movieproductionhouse.alif;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SubscriberRepositoryTest {
    @TempDir
    Path tempDirectory;

    @Test
    void savesAndLoadsSubscriberList() throws Exception {
        File file = tempDirectory.resolve("subscribers.bin").toFile();
        Subscriber subscriber = new Subscriber(
                "Demo Audience", "audience@example.test", "test-password",
                LocalDate.of(2000, 1, 1), "Drama", 25.0, "Free");

        SubscriberRepository.saveAll(file, List.of(subscriber));

        List<Subscriber> loaded = SubscriberRepository.loadAll(file);
        assertEquals(1, loaded.size());
        assertEquals(subscriber.getEmail(), loaded.get(0).getEmail());
        assertTrue(loaded.get(0).hasHashedPassword());
        assertTrue(loaded.get(0).matchesPassword("test-password"));
        assertFalse(loaded.get(0).matchesPassword("incorrect-password"));
    }

    @Test
    void readsLegacyFilesThatContainOneSubscriberPerObject() throws Exception {
        File file = tempDirectory.resolve("legacy-subscribers.bin").toFile();
        Subscriber first = createSubscriber("first@example.test");
        Subscriber second = createSubscriber("second@example.test");
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file))) {
            output.writeObject(first);
            output.writeObject(second);
        }

        List<Subscriber> loaded = SubscriberRepository.loadAll(file);

        assertEquals(List.of(first.getEmail(), second.getEmail()),
                loaded.stream().map(Subscriber::getEmail).toList());
    }

    private Subscriber createSubscriber(String email) {
        return new Subscriber("Demo", email, "secret",
                LocalDate.of(2000, 1, 1), "Drama", 0.0, "Free");
    }
}
