package entities;

import java.util.ArrayList;
import java.util.List;

public class Partition {
    int id;
    List<Message> messageList;

    public Partition(int id) {
        this.id = id;
        messageList = new ArrayList<>();
    }

    public List<Message> getMessageList() {
        return messageList;
    }

    public void addMessage(Message messages) {
        messageList.add(messages);
       // System.out.println("Message Added to partition: " + id);
    }
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Partition{" +
                "id=" + id +
                '}';
    }
}
