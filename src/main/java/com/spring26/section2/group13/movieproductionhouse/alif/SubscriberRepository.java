package com.spring26.section2.group13.movieproductionhouse.alif;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public final class SubscriberRepository {
    private SubscriberRepository() {}

    public static List<Subscriber> loadAll(File file) throws IOException {
        if (!file.exists() || file.length() == 0) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            Object first;
            try {
                first = input.readObject();
            } catch (EOFException e) {
                return new ArrayList<>();
            }

            if (first instanceof List<?> list) {
                return subscribersFromList(list);
            }
            if (first instanceof Subscriber subscriber) {
                ArrayList<Subscriber> subscribers = new ArrayList<>();
                subscribers.add(subscriber);
                while (true) {
                    try {
                        Object next = input.readObject();
                        if (!(next instanceof Subscriber nextSubscriber)) {
                            throw new IOException("Unexpected data in subscriber file.");
                        }
                        subscribers.add(nextSubscriber);
                    } catch (EOFException e) {
                        return subscribers;
                    }
                }
            }
            throw new IOException("Subscriber file has an unsupported format.");
        } catch (ClassNotFoundException e) {
            throw new IOException("Could not read saved subscriber accounts.", e);
        }
    }

    public static void saveAll(File file, List<Subscriber> subscribers) throws IOException {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new IOException("Could not create account data directory: " + parent);
        }

        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file))) {
            output.writeObject(new ArrayList<>(subscribers));
        }
    }

    private static List<Subscriber> subscribersFromList(List<?> values) throws IOException {
        ArrayList<Subscriber> subscribers = new ArrayList<>();
        for (Object value : values) {
            if (!(value instanceof Subscriber subscriber)) {
                throw new IOException("Subscriber file contains an invalid account entry.");
            }
            subscribers.add(subscriber);
        }
        return subscribers;
    }
}
