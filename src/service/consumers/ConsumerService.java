package service.consumers;

import entities.Consumer;
import entities.Message;
import entities.Partition;
import entities.Topic;
import service.offset.ITopicOffsetService;
import service.offset.TopicOffsetService;

import java.util.ArrayList;
import java.util.List;

public class ConsumerService implements Runnable {

    Consumer consumer;
    ITopicOffsetService topicOffsetService;

    public ConsumerService(Consumer consumer) {
        this.consumer = consumer;
        this.topicOffsetService = TopicOffsetService.getInstance();
    }

    private void poll() throws InterruptedException {
         boolean isMessageConsumed  = false;
        //System.out.println(" Map  for consumers: " + consumer.getTopicListMap());
        for (Topic topic : consumer.getTopicListMap().keySet()) {
            for (Partition partition : consumer.getTopicListMap().get(topic)) {
                int offset = topicOffsetService.getOffset(consumer.getConsumerGroupId(), topic, partition.getId());
               // System.out.println("offset: " + offset + ", partition: " + partition.getId());
                int maxSizePossible = Math.min(partition.getMessageList().size() - offset, 10);
                List<Message> messageList = new ArrayList<>( partition.getMessageList().subList(offset, offset + maxSizePossible));
                System.out.println("messageList size: " + messageList.size());
                topicOffsetService.commitOffset(consumer.getConsumerGroupId(), topic, partition.getId(), offset +messageList.size());
                for (Message message : messageList) {
                    isMessageConsumed = true;
                   // System.out.println("message Consumed: " + isMessageConsumed);
                    consumeMessage(topic, partition, message);
                }
            }
        }
        if(!isMessageConsumed) {
            System.out.println(" No messages consumed. Sleeping for 5 secs");
            Thread.sleep(5000);

        }
    }

    @Override
    public void run() {
       // System.out.println("Running  Consumers: " +  consumer.getConsumerGroupId());
        while (true) {
            try {
                poll();
            } catch (InterruptedException e) {
                //e.printStackTrace();
            }
        }
    }

    void consumeMessage(Topic topic, Partition partition, Message message) {
        System.out.println("Message Consumed for Consumer: " + consumer.getId()
        + ", Topic: " + topic.getName()
        + ", Partition: " + partition.getId()
         +  ", Message id: " + message.getId()
        );
    }
}
