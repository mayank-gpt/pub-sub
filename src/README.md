### Requirements
1. Multiple publishers.
2. Multiple ConsumerGroups with defined number of consumers. 
3. Topics: with multiple partitions 
4. Message 
5. Pub Sub system 
6. Pull based system



### Patterns used
1. Strategy Pattern: For assigning partitions to  consumers.
2. Singleton: For Topic offset service to make it has only 1 copy


### Concerns to be resolved:
1. Make list as thread safe. 
2. Not to make new copy of data in consumer so that we don't get exception:
```
java.util.ConcurrentModificationException
 at java.base/java.util.ArrayList$SubList$1.checkForComodification(ArrayList.java:1394)
  at java.base/java.util.ArrayList$SubList$1.next(ArrayList.java:1298) 
  at service.consumers.ConsumerService.poll(ConsumerService.java:33) 
  at service.consumers.ConsumerService.run(ConsumerService.java:52) 
  at java.base/java.lang.Thread.run(Thread.java:840)
```

### Entity vs Service Classification (Pub-Sub LLD) (from GPT)

This document explains which components in a Pub-Sub system are modeled as **Entities** and which are modeled as **Services**, along with the reasoning behind each choice.

---

#### Entities (Persistent Domain Objects)

Entities represent **business data** that is **durable, stored, and independent of runtime execution**.

- **Topic**
    - Logical container for messages
    - Exists independent of producers and consumers
    - Persistent data structure

- **Partition**
    - Sub-division of a topic
    - Maintains ordered messages
    - Persistent and replayable

- **Message**
    - Immutable unit of data
    - Stored inside partitions
    - Represents business payload

---

#### Services (Behavior & Coordination Components)

Services represent **system behavior, workflows, and runtime coordination**.  
They are **ephemeral** and do not represent business data.

- **Producer (Service)**
    - Publishes messages to topics
    - Stateless or short-lived
    - Does not own persistent data

- **Consumer (Service)**
    - Polls messages from assigned partitions
    - Executes business logic
    - Commits offsets to the OffsetStore
    - Ephemeral worker that can be restarted at any time

- **ConsumerGroup (Service)**
    - Coordinates multiple consumers
    - Manages partition assignment and rebalancing
    - Does not own messages or offsets
    - Acts as a runtime coordinator

- **OffsetStore (Infrastructure Service)**
    - Stores consumer progress  
      `(topic, partition, consumerGroup → offset)`
    - Externalizes state for fault tolerance
    - Enables replay and recovery

---

#### Why Consumer and ConsumerGroup Are NOT Entities

- They do not represent business data
- They do not own persistent state
- Their state is externalized (Topic, Partition, OffsetStore)
- They are runtime constructs that can be destroyed and recreated
- Multiple instances do **not** imply entity status

---

#### Key Design Principle

> **Entities model what the system stores.  
> Services model what the system does.**

---