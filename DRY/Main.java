class MessageFormatter {
    public static String format(String category, String userId, String detail) {
        String message = "[" + category + "] Hi " + userId + ", " + detail;
        return message.substring(0, 1).toUpperCase() + message.substring(1);
    }
}

class NotificationSender {
    public static void send(String userId, String message) {
        System.out.println("Connecting to notification API...");
        System.out.println("Sending to " + userId + ": " + message);
        System.out.println("Notification sent successfully.");
    }
}

class OrderService {
    public void notifyOrderConfirmation(String userId, String orderId) {
        String message = MessageFormatter.format(
            "Order", userId, "your order " + orderId + " has been confirmed.");
        NotificationSender.send(userId, message);
    }
}

class ShippingService {
    public void notifyShipmentUpdate(String userId, String trackingId) {
        String message = MessageFormatter.format(
            "Shipping", userId, "your shipment " + trackingId + " is on its way.");
        NotificationSender.send(userId, message);
    }
}

class SupportService {
    public void notifyTicketResolution(String userId, String ticketId) {
        String message = MessageFormatter.format(
            "Support", userId, "your ticket " + ticketId + " has been resolved.");
        NotificationSender.send(userId, message);
    }
}
public class Main {

    public static void main(String[] args) {

        OrderService orderService = new OrderService();
        ShippingService shippingService = new ShippingService();
        SupportService supportService = new SupportService();

        orderService.notifyOrderConfirmation("Varma", "ORD123");

        System.out.println();

        shippingService.notifyShipmentUpdate("Varma", "TRK456");

        System.out.println();

        supportService.notifyTicketResolution("Varma", "TKT789");
    }
}
