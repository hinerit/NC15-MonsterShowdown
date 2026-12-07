package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.*;

import java.io.IOException;
@WebServlet("/loginServlet")
public class loginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        session.setAttribute("UtenteLoggato", new UtenteBean("Jojo", 2, true));
        Monster drago1 = new Monster(1, 1, "Un drago molto Forte","Ghost.png" ,9990,90,90,"Drago" );
        Monster fantasma = new Monster(2, 1, "Un Fantasma Spaventoso","Ghost.png" ,19920,80,90,"Fantasma" );
        Monster drago3 = new Monster(1, 1, "Un drago molto Forte","Ghost.png" ,9990,90,90,"Drago" );

        Mossa sparaFiamme = new Mossa(1, 90, "Damage", "Bruciato", "/", "Spara Fiamme", "ha sputato fuoco su");
        Mossa acquaSanta =new Mossa(2, 100, "Damage", "Debole", "Pulito", "Acqua Santa", "ha lanciato acqua santa su");
        Mossa protezione =new Mossa(3, 0, "Heal", "/", "Protetto", "Protezione", "si protegge");

        drago1.addMossa(sparaFiamme);
        drago3.addMossa(sparaFiamme);
        drago1.addMossa(protezione);
        drago3.addMossa(protezione);
        fantasma.addMossa(acquaSanta);
        fantasma.addMossa(protezione);

        Team team = new Team();
        team.addToParty(drago1);
        team.addToParty(fantasma);
        team.addToParty(drago3);
        session.setAttribute("TeamSelected", team);
        Boss bossfight = new Boss(3, 1, "Un drago molto Forte","Ghost.png" ,500,90,90,"DragoBoss",false);
        bossfight.addMossa(sparaFiamme);
        bossfight.addMossa(sparaFiamme);
        bossfight.addMossa(protezione);
        bossfight.addMossa(acquaSanta);
        session.setAttribute("BossSelected",bossfight);
        session.setAttribute("TurnHandler",new TurnHandler(team,bossfight));
        req.getRequestDispatcher("/home").forward(req,resp);
    }
}
