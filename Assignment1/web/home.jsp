<%@ page import="model.User" %>
<%@ page session="true" %>

<%
    User user = (User) session.getAttribute("user");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Church Platform - Home</title>
    <style>
        :root {
            --primary: #2c3e50;
            --accent: #27ae60;
            --bg: #f4f6f9;
            --card-bg: #ffffff;
            --text: #333333;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: var(--bg);
            color: var(--text);
            margin: 0;
            padding: 30px;
            display: flex;
            justify-content: center;
        }

        .container {
            width: 100%;
            max-width: 650px;
            background: var(--card-bg);
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 8px 24px rgba(0,0,0,0.08);
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 2px solid #edf2f7;
            padding-bottom: 15px;
            margin-bottom: 25px;
        }

        h1 {
            font-size: 24px;
            color: var(--primary);
            margin: 0;
        }

        .user-badge {
            font-size: 13px;
            background: #e2e8f0;
            padding: 6px 12px;
            border-radius: 20px;
            font-weight: 600;
            color: #4a5568;
        }

        .nav-btn {
            display: inline-block;
            background-color: var(--primary);
            color: #ffffff;
            text-decoration: none;
            padding: 10px 18px;
            border-radius: 6px;
            font-weight: 600;
            font-size: 14px;
            transition: background 0.2s ease;
            margin-bottom: 20px;
        }

        .nav-btn:hover {
            background-color: #1a252f;
        }

        .section-title {
            font-size: 18px;
            color: var(--primary);
            margin-bottom: 15px;
        }

        #notifications {
            min-height: 100px;
            display: flex;
            flex-direction: column;
            gap: 12px;
        }

        .placeholder-text {
            color: #a0aec0;
            font-style: italic;
            text-align: center;
            padding: 20px;
            border: 2px dashed #e2e8f0;
            border-radius: 8px;
        }

        .notification-card {
            background-color: #f0fff4;
            border-left: 5px solid var(--accent);
            padding: 15px 18px;
            border-radius: 6px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.04);
            animation: fadeIn 0.4s ease-out;
        }

        .notification-card strong {
            display: block;
            color: #22543d;
            font-size: 12px;
            text-transform: uppercase;
            letter-spacing: 0.5px;
            margin-bottom: 4px;
        }

        .notification-card p {
            margin: 0;
            color: #2f855a;
            font-size: 15px;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-8px); }
            to { opacity: 1; transform: translateY(0); }
        }
    </style>
</head>
<body>

    <div class="container">
        <div class="header">
            <h1>Church Platform</h1>
            <% if (user != null) { %>
                <span class="user-badge"><%= user.getRole() %></span>
            <% } %>
        </div>

        <%-- Leader Only Access Link --%>
        <% if (user != null && "Church Leader".equalsIgnoreCase(user.getRole())) { %>
            <a href="notifications.jsp" class="nav-btn">
                + Send Announcement
            </a>
        <% } %>

        <div class="section-title">Live Announcements</div>

        <div id="notifications">
            <div id="placeholder" class="placeholder-text">Listening for live church updates...</div>
        </div>
    </div>

    <script>
        document.addEventListener("DOMContentLoaded", function() {
            var socket = new WebSocket("ws://localhost:8080/Assignment1/chat");

            socket.onopen = function() {
                console.log("Connected to notification service.");
            };

            socket.onmessage = function(event) {
                var container = document.getElementById("notifications");
                var placeholder = document.getElementById("placeholder");
                
                if (placeholder) {
                    placeholder.remove();
                }

                var card = document.createElement("div");
                card.className = "notification-card";
                card.innerHTML = "<strong>Church Leader Announcement</strong><p>" + event.data + "</p>";

                container.insertBefore(card, container.firstChild);
            };
        });
    </script>

</body>
</html>