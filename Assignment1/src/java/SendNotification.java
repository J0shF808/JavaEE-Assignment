import java.io.IOException;
import java.io.PrintWriter;
import javax.annotation.Resource;
import javax.jms.ConnectionFactory;
import javax.jms.JMSContext;
import javax.jms.Topic;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SendNotification")
public class SendNotification extends HttpServlet {

    @Resource(lookup = "ChurchConnectionFactory")
    private ConnectionFactory connectionFactory;

    @Resource(lookup = "ChurchNotifications")
    private Topic topic;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String messageText = request.getParameter("message");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (messageText != null && !messageText.trim().isEmpty()) {
            try (JMSContext context = connectionFactory.createContext()) {
                context.createProducer().send(topic, messageText);

                out.println("<h1>Notification sent successfully!</h1>");
                out.println("<p><a href='home.jsp'>Go to Home</a></p>");
            } catch (Exception e) {
                e.printStackTrace();
                out.println("<h1>Error sending JMS notification: " + e.getMessage() + "</h1>");
            }
        } else {
            out.println("<h1>Please enter a notification message!</h1>");
        }
    }
}