package service;

import entities.ConsumerGroup;
import entities.Message;
import entities.Topic;
import service.consumers.ConsumerGroupService;
import service.offset.ITopicOffsetService;
import service.offset.TopicOffsetService;
import service.strategy.PartitionAssignerStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PubSubServiceImpl implements PubSubService {

    Map<String, Topic> topicList;
    ITopicOffsetService offsetService;
    PartitionAssignerStrategy partitionAssignerStrategy;
    List<ConsumerGroup> consumerGroupList;

    public PubSubServiceImpl() {
        topicList = new HashMap<String, Topic>();
        consumerGroupList = new ArrayList<>();
        offsetService = TopicOffsetService.getInstance();
        partitionAssignerStrategy = new PartitionAssignerStrategy();
    }

    @Override
    public void createTopic(String topic, int partitions) {
        if (topicList.containsKey(topic)) {
            throw new IllegalArgumentException("Topic already exists");
        }
        topicList.put(topic, new Topic(topic, partitions));
    }

    @Override
    public void publishMessageToTopic(String topic, Message message) {
        checkTopicExists(topic);
        Topic topicObj = topicList.get(topic);
        topicObj.getRandomPartition().addMessage(message);
    }

    @Override
    public void consumerSubscribeToTopic(ConsumerGroup consumerGroup, String topic) {
        checkTopicExists(topic);
        Topic topicObj = topicList.get(topic);
        consumerGroupList.add(consumerGroup);
        offsetService.subscribeToTopic(consumerGroup.getId(), topicObj);
        partitionAssignerStrategy.assignPartition(consumerGroup, topicObj);
    }

    @Override
    public void initialiseMessageConsumption() {
        for (ConsumerGroup cg : consumerGroupList) {
            ConsumerGroupService consumerGroupService = new ConsumerGroupService(cg);
            consumerGroupService.initialiseConsumers();
        }
    }

    private void checkTopicExists(String topic) {
        if (!topicList.containsKey(topic)) {
            throw new IllegalArgumentException("Topic doesn't exists");
        }
    }

    public void publishMetrics(String topicName) {
        checkTopicExists(topicName);
        Topic topicObj = topicList.get(topicName);
     //   topicObj.print();
    }
}
