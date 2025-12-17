package entities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Consumer {
    Integer id;
    String consumerGroupId;
    Map<Topic, List<Partition>> topicListMap;


    public Consumer(Integer id, String consumerGroupId) {
        this.id = id;
        this.consumerGroupId = consumerGroupId;
        this.topicListMap = new HashMap<Topic, List<Partition>>();
    }

    public Integer getId() {
        return id;
    }

    public String getConsumerGroupId() {
        return consumerGroupId;
    }

    public Map<Topic, List<Partition>> getTopicListMap() {
        return topicListMap;
    }

    public void addTopicPartition(Topic topic, Partition partition) {
        topicListMap.putIfAbsent(topic, new ArrayList<>());
        List<Partition> partitions = topicListMap.get(topic);
        partitions.add(partition);
    }

   public void printConsumer() {
       System.out.println("ConsumerGroup: " + consumerGroupId + ", consumer: " + id);
       for(Map.Entry<Topic, List<Partition>> entry : topicListMap.entrySet()) {
           System.out.print(entry.getKey().getName() + ": ");
           for(Partition partition : entry.getValue()) {
               System.out.print(partition + ", ");
           }
           System.out.println();
       }
   }

}
