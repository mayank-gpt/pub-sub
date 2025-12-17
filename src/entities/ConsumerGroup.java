package entities;

import java.util.ArrayList;
import java.util.List;

public class ConsumerGroup {
    String id;
    List<Consumer> consumers;

    public ConsumerGroup(String id, int consumerCount) {
        this.id = id;
        consumers = new ArrayList<>(consumerCount);
        for (int i=0; i<consumerCount; i++){
            consumers.add(new Consumer(i, id));
        }
    }

    public String getId() {
        return id;
    }

    public List<Consumer> getConsumers() {
        return consumers;
    }

    @Override
    public String toString() {
        return "ConsumerGroup{" +
                "id='" + id + '\'' +
                ", consumers=" + consumers +
                '}';
    }
}
