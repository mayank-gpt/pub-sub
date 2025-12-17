package service.strategy;

import entities.ConsumerGroup;
import entities.Topic;

public interface PartitionStrategy {
    void assignPartition(ConsumerGroup consumerGroup, Topic topic);
}
