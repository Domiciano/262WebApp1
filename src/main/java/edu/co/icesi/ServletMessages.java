package edu.co.icesi;

import edu.co.icesi.repository.MessageRepository;
import edu.co.icesi.service.MessageService;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;

@WebServlet("/messages")
public class ServletMessages extends HttpServlet {

    private MessageService messageService;


    @Override
    public void init(ServletConfig config) throws ServletException {
        messageService = Application.getContext()
                .getBean("messagesService", MessageService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        resp.getWriter().println("<h1>Aqui podré ver mis mensajes<h1>");

        resp.getWriter().println("<ul>");
        for(String message : messageService.getMessages()) {
            resp.getWriter().println("<li>"+message+"</li>");
        }
        resp.getWriter().println("</ul>");
        //messageRepository.getMessages().stream().forEach(resp.getWriter()::println);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String message = req.getParameter("message");
        System.out.println("doPost: " + message);
        messageService.addMessage(message);
        resp.getWriter().println("Mensaje recibido: " + message);
    }
}
