package service;

import entities.ConsumerGroup;
import entities.Message;
import entities.Publisher;
import entities.Topic;

import java.util.HashMap;
import java.util.Map;

public interface PubSubService {
    void createTopic(String topic, int partitions);
    void publishMessageToTopic(String topic, Message message);
    void consumerSubscribeToTopic(ConsumerGroup consumerGroup, String topic);
    void initialiseMessageConsumption();
}
