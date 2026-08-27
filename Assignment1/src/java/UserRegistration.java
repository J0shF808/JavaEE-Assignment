import model.User;
import model.UserData;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UserRegistration")
public class UserRegistration extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role"); 
        
        if (UserData.users.containsKey(username)) {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<h1>Username already registered!</h1>");
        }
        else if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<h1>Please enter a username and password!</h1>");
        }
        else {
            User newUser = new User(username, password, role);
            UserData.users.put(username, newUser);
            
            response.sendRedirect("login.jsp");
        }
    }
}
