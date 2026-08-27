import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.websocket.OnClose;
import javax.websocket.OnError;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;

@ServerEndpoint("/chat")
public class ChatEndpoint {
    
    private static final Set<Session> users = new CopyOnWriteArraySet<>();

    @OnOpen
    public void onOpen(Session session) {
        users.add(session);
        System.out.println("WebSocket Connected: " + session.getId() + " | Active Sessions: " + users.size());
    }

    @OnClose
    public void onClose(Session session) {
        users.remove(session);
        System.out.println("WebSocket Disconnected: " + session.getId() + " | Active Sessions: " + users.size());
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        System.err.println("WebSocket Error on session " + session.getId() + ": " + throwable.getMessage());
    }

    @OnMessage
    public void onMessage(String message, Session session) throws IOException {
        broadcastMessage(message);
    }

    public static void broadcastMessage(String message) {
    System.out.println(">>> BROADCAST ATTEMPT: " + users.size() + " active user(s)");
    
    for (Session session : users) {
        if (session.isOpen()) {
            try {
                // Correct WebSocket method is sendText
                session.getBasicRemote().sendText(message);
                System.out.println(">>> SENT TO SESSION: " + session.getId());
            } catch (IOException e) {
                System.err.println(">>> FAILED TO SEND TO SESSION " + session.getId());
                e.printStackTrace();
            }
        }
    }
}
}