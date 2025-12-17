package service.offset;

import entities.ConsumerGroup;
import entities.Partition;
import entities.Topic;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TopicOffsetService implements ITopicOffsetService {
    ConcurrentHashMap<String, Integer> offsetStore;

     private static TopicOffsetService topicOffsetService = null;

    public static TopicOffsetService getInstance() {
        if (topicOffsetService == null) {
            topicOffsetService = new TopicOffsetService();
        }
        return topicOffsetService;
    }

    private TopicOffsetService() {
        this.offsetStore = new ConcurrentHashMap<>();
    }

    @Override
    public int getOffset(String consumerGroup, Topic topic, int partition) {
        String offsetKey = getOffSetKey(consumerGroup, topic, partition);
        //System.out.println("Get offsetKey: " + offsetKey + " " + offsetStore.get(offsetKey));
        if (offsetStore.containsKey(offsetKey)) {
            return offsetStore.getOrDefault(offsetKey, -1);
        } else {
            throw new RuntimeException("Get Topic/ConsumerGroup/Partition Not Found for values:" + offsetKey) ;
        }
    }

    @Override
    public void subscribeToTopic(String consumerGroup, Topic topic) {
        for(Partition partition: topic.getPartitionList()) {
            initialiseOffset(consumerGroup, topic, partition.getId());
        }
       // System.out.println("Map for offset: " + offsetStore);
    }

    @Override
    public void initialiseOffset(String consumerGroup, Topic topic, int partition) {
        String offsetKey = getOffSetKey(consumerGroup, topic, partition);
        offsetStore.put(offsetKey, 0);
    }

    @Override
    public void commitOffset(String consumerGroup, Topic topic, int partition, int offset) {
       String offsetKey = getOffSetKey(consumerGroup, topic, partition);
        //System.out.println("Commit offsetKey: " + offsetKey + " " + offset);

        if (offsetStore.containsKey(offsetKey)) {
            offsetStore.put(offsetKey, offset);
        } else {
            throw new RuntimeException("Commit Topic/ConsumerGroup/Partition Not Found for values:" + offsetKey) ;
        }
    }

    public void emitMetrics() {
        System.out.println("Emitting metrics for offsets");
        System.out.println(offsetStore);
    }

    public String getOffSetKey(String consumerGroup, Topic topic, int partition) {
        return consumerGroup + "-" + topic.getName() + "-" + partition;
    }


}