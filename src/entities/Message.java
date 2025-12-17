package entities;

import java.util.Map;

public class Message {
    String id;
    String message;
    Map<String, String> metadata;

    public Message(String id, String message) {
        this.id = id;
        this.message = message;
    }
    public String getId() {
        return id;
    }
}
