import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.User;
import model.UserData;

@WebServlet("/Login")
public class Login extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<h1>Please enter a username and password!</h1>");
        }
        else if (UserData.users.containsKey(username)) {
            User user = UserData.users.get(username);
            
            if (user.getPassword().equals(password)) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                
                response.sendRedirect("home.jsp");
            } 
            else {
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();
                out.println("<h1>Password is incorrect</h1>");
            }
        }
        else {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<h1>Username is incorrect or does not exist!</h1>");
        }
    }
}
