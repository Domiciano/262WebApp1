package edu.co.icesi.service;

import edu.co.icesi.repository.MessageRepository;

import java.util.List;

public class MessageService {

    private MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }
    //Regla negocio
    public void addMessage(String message) {
        if(message.contains("recorcholis")){
            // ***
            message = message.replace("recorcholis","***");
            System.out.println("Palabra omitida");
        }
        messageRepository.addMessage(message);
    }
    //Regla negocio
    public List<String> getMessages() {
        return messageRepository.getMessages();
    }
}
