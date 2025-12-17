package service.consumers;

import entities.ConsumerGroup;
import service.offset.ITopicOffsetService;

public class ConsumerGroupService {
    ConsumerGroup consumerGroup;

    public ConsumerGroupService(ConsumerGroup consumerGroup) {
        this.consumerGroup = consumerGroup;
    }

    public void initialiseConsumers() {
        System.out.println("Initializing consumer-group" + consumerGroup.getId());
        int consumerCount = consumerGroup.getConsumers().size();
         for(int i = 0; i < consumerCount; i++){
             new Thread(new ConsumerService(consumerGroup.getConsumers().get(i) )).start();
            // System.out.println("Initialised Consumer Group:" + consumerGroup.getId()+ ", consumer: "  + i);
         }
    }
}
