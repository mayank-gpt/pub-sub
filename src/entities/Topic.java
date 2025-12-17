package entities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Flow;
import java.util.concurrent.ThreadLocalRandom;

public class Topic {

    String name;
    List<Partition> partitionList;

    public Topic(String name, int count) {
        this.name = name;
        partitionList = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            partitionList.add(new Partition(i));
        }
    }

    public String getName() {
        return name;
    }

    public List<Partition> getPartitionList() {
        return partitionList;
    }

    public Partition getRandomPartition() {
        int min = 0;
        int max = partitionList.size();
        int partition = ThreadLocalRandom.current().nextInt(min, max);
        return partitionList.get(partition);
    }
    public void print() {
        System.out.println("Messages in each partition for Topic " + name);
        for(Partition partition : partitionList) {
            System.out.println("Partition: " + partition.getId() + ": "+ partition.getMessageList().size());
        }
    }

    @Override
    public String toString() {
        return "Topic{" +
                "name='" + name + '\'' +
                ", partitionList=" + partitionList +
                '}';
    }
}
