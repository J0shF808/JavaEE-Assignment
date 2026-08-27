import javax.ejb.ActivationConfigProperty;
import javax.ejb.MessageDriven;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.TextMessage;

@MessageDriven(activationConfig = {
        @ActivationConfigProperty(
                propertyName = "destinationType", 
                propertyValue = "javax.jms.Topic"
        ),
        @ActivationConfigProperty(
                propertyName = "destinationLookup", 
                propertyValue = "ChurchNotifications"
        )
    }
    )
public class NotificationListener implements MessageListener{
    @Override
    public void onMessage(Message message){
        if (message instanceof TextMessage){
            try{
                String notification = ((TextMessage) message).getText();
                
                System.out.println("JMS Notification: " + notification);
                ChatEndpoint.broadcastMessage(notification);
                
            } catch (Exception e){
                e.printStackTrace();
            }
        }
    }
    
}
