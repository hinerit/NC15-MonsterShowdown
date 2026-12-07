package controller;

import model.TurnHandler;
import model.MonsterFaintedException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/turnServlet")
public class TurnServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        TurnHandler turnHandler = (TurnHandler) session.getAttribute("TurnHandler");


        if (turnHandler == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"errore\": \"SessioneScaduta\", \"messaggio\": \"TurnHandler non inizializzato.\"}");
            return;
        }


        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }


        String body = sb.toString().trim();
        String action = extractJsonValue(body, "action");
        String valueStr = extractJsonValue(body, "value");

        if (action == null || valueStr == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"errore\": \"PayloadNonValido\", \"messaggio\": \"Formato JSON non riconosciuto.\"}");
            return;
        }

        int value;
        try {
            value = Integer.parseInt(valueStr);
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.write("{\"errore\": \"ValoreNonValido\", \"messaggio\": \"Il parametro value deve essere un numero intero.\"}");
            return;
        }

        String jsonResponse = "";

        try {

            if ("move".equals(action)) {
                jsonResponse = turnHandler.doTurn(value);
            }
            else if ("switch".equals(action)) {
                jsonResponse = turnHandler.doSwitch(value);
            }
            else if ("substituteDead".equals(action)) {
                jsonResponse = turnHandler.substituteDeadMonster(value);
            }
            else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.write("{\"errore\": \"AzioneSconosciuta\", \"messaggio\": \"Azione non supportata: " + action + "\"}");
                return;
            }


            out.write(jsonResponse);

        } catch (MonsterFaintedException e) {

            response.setStatus(HttpServletResponse.SC_CONFLICT);

            String msg = e.getMessage() != null ? e.getMessage().replace("\"", "'") : "Mostro KO";
            String errorJson = "{\"errore\": \"MonsterFainted\", \"messaggio\": \"" + msg + "\"}";

            out.write(errorJson);

        } catch (IllegalArgumentException e) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            String msg = e.getMessage() != null ? e.getMessage().replace("\"", "'") : "Argomento non valido";
            String errorJson = "{\"errore\": \"InvalidArgument\", \"messaggio\": \"" + msg + "\"}";

            out.write(errorJson);

        } catch (Exception e) {

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            String msg = e.getMessage() != null ? e.getMessage().replace("\"", "'") : "Errore interno del server";
            String errorJson = "{\"errore\": \"InternalError\", \"messaggio\": \"" + msg + "\"}";

            out.write(errorJson);
        }
    }


    private String extractJsonValue(String json, String key) {
        try {
            String searchKey = "\"" + key + "\"";
            int keyIndex = json.indexOf(searchKey);
            if (keyIndex == -1) return null;

            int colonIndex = json.indexOf(":", keyIndex);
            if (colonIndex == -1) return null;

            int startIndex = colonIndex + 1;
            while (startIndex < json.length() && Character.isWhitespace(json.charAt(startIndex))) {
                startIndex++;
            }

            if (startIndex >= json.length()) return null;

            char firstChar = json.charAt(startIndex);
            if (firstChar == '"') {
                // Valore di tipo stringa
                int endIndex = json.indexOf('"', startIndex + 1);
                if (endIndex == -1) return null;
                return json.substring(startIndex + 1, endIndex);
            } else {
                // Valore di tipo numerico o booleano
                int endIndex = startIndex;
                while (endIndex < json.length()) {
                    char c = json.charAt(endIndex);
                    if (c == ',' || c == '}' || c == ']' || Character.isWhitespace(c)) {
                        break;
                    }
                    endIndex++;
                }
                return json.substring(startIndex, endIndex).trim();
            }
        } catch (Exception e) {
            return null;
        }
    }
}