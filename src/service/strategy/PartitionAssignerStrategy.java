package service.strategy;

import entities.ConsumerGroup;
import entities.Partition;
import entities.Topic;

import java.util.concurrent.ThreadLocalRandom;

public class PartitionAssignerStrategy implements  PartitionStrategy{

    @Override
    public void assignPartition(ConsumerGroup consumerGroup, Topic topic) {
        int consumerCount = consumerGroup.getConsumers().size();
        for( Partition partition : topic.getPartitionList()) {
            consumerGroup.getConsumers().get(getRandomPartition(consumerCount)).addTopicPartition(topic, partition);
        }
    }

    int getRandomPartition(int max) {
        return ThreadLocalRandom.current().nextInt(max);
    }
}
