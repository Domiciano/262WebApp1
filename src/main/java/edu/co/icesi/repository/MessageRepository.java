package edu.co.icesi.repository;

import java.util.ArrayList;
import java.util.List;

public class MessageRepository {
    private final List<String> messages = new ArrayList<>();

    public MessageRepository() {
        messages.add("The Odyssey");
        messages.add("Spiderman brand new day");
        messages.add("Minions");
    }


    public void addMessage(String message) {
        messages.add(message);
    }

    public List<String> getMessages() {
        return messages;
    }
}
