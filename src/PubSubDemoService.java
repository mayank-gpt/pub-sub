import entities.Consumer;
import entities.ConsumerGroup;
import entities.Message;
import service.PubSubService;
import service.PubSubServiceImpl;

public class PubSubDemoService {
    public static void main(String[] args) {
        System.out.println("Hello World");

        PubSubServiceImpl pubSubService = new PubSubServiceImpl();
        pubSubService.createTopic("Topic1", 9);
        pubSubService.createTopic("Topic2", 10);
        for(int i=0;i<1000;i++) {
            pubSubService.publishMessageToTopic("Topic1", new Message(Integer.toString(i), "ABC+" +i+i));
            pubSubService.publishMessageToTopic("Topic2", new Message(Integer.toString(i), "PQR+" +i+i));
        }
        pubSubService.publishMetrics("Topic1");
        pubSubService.publishMetrics("Topic2");

        ConsumerGroup consumerGroup1 = new ConsumerGroup("CG1", 7);
        ConsumerGroup consumerGroup2 = new ConsumerGroup("CG2", 11);
        pubSubService.consumerSubscribeToTopic(consumerGroup1, "Topic1");
        pubSubService.consumerSubscribeToTopic(consumerGroup2, "Topic1");

        pubSubService.consumerSubscribeToTopic(consumerGroup1, "Topic2");
        pubSubService.consumerSubscribeToTopic(consumerGroup2, "Topic2");
        pubSubService.initialiseMessageConsumption();
        System.out.println("CG1: ");
        for(Consumer c : consumerGroup1.getConsumers()) {
            c.printConsumer();
        }


        System.out.println("CG2: ");
        for(Consumer c : consumerGroup2.getConsumers()) {
            c.printConsumer();
        }
        try {
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for(int i=1000;i<2210;i++) {
            pubSubService.publishMessageToTopic("Topic1", new Message(Integer.toString(i), "ABC+" +i+i));
            pubSubService.publishMessageToTopic("Topic2", new Message(Integer.toString(i), "PQR+" +i+i));
        }

    }



}
