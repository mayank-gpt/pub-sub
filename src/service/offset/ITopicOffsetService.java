package service.offset;

import entities.ConsumerGroup;
import entities.Topic;

public interface ITopicOffsetService {



    int getOffset(String  consumerGroup, Topic topic, int partition);
    void subscribeToTopic(String consumerGroup, Topic topic);
    void initialiseOffset(String consumerGroup, Topic topic, int partition);
    void commitOffset(String consumerGroup, Topic topic, int partition, int offset);
}
