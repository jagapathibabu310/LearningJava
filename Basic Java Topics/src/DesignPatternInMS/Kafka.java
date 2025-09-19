package DesignPatternInMS;

public class Kafka
{
//    Kafka is like a messenger service 📬 between microservices.
//    It helps services send and receive messages without directly calling each other.
//    ✅ It makes communication fast, reliable, and scalable.

//    🏗️ How does it work?
//    Producer ➔ Sends a message to Kafka (Example: "New Order Placed")
//    Kafka ➔ Stores the message temporarily.
//    Consumer ➔ Picks up the message and processes it (Example: Shipping Service prepares the shipment).
//    They don’t call each other directly — they talk through Kafka.

//        📦 Why Kafka in Microservices?
//          👉 Loose coupling (services are independent).
//          👉 Handles a large number of messages.
//          👉 Stores messages safely (even if services are down temporarily).
//          👉 High performance (very fast).

//    🔥 Real-world Example:
//          Imagine you ordered a Pizza 🍕:
//          Order Service ➔ Sends "New Order" message to Kafka.
//          Inventory Service ➔ Listens and reduces the stock of ingredients.
//          Delivery Service ➔ Listens and arranges the delivery.
//              All this happens via Kafka, without services directly talking! 🚀

//    🧠 Simple Summary:
//      Role	    Meaning
//     Producer	    Sends messages to Kafka topic 📤
//     Kafka	    Stores and manages messages 📂
//    Consumer	    Listens and processes messages. 📥
}
