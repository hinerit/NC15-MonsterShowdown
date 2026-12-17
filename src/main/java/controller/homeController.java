package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/home")
public class homeController extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if(session.getAttribute("UtenteLoggato")!=null){
            req.getRequestDispatcher("/homepage.jsp").forward(req,resp);
            return;
        }else{
            req.getRequestDispatcher("/login.jsp").forward(req,resp);
            return;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if(session.getAttribute("UtenteLoggato")!=null){

            req.getRequestDispatcher("/homepage.jsp").forward(req,resp);
            return;
        }else{
            req.getRequestDispatcher("/login.jsp").forward(req,resp);
            return;

        }
    }
}
