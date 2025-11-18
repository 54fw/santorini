package com.santorini;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import fi.iki.elonen.NanoHTTPD;
import com.google.gson.Gson;

public class App extends NanoHTTPD {

    public static void main(String[] args) {
        try {
            new App();
        } catch (IOException ioe) {
            System.err.println("Couldn't start server:\n" + ioe);
        }
    }

    private Game game = new Game("P1", "P2", "DefaultGod", "DefaultGod");
    private static final int DEFAULT_PORT = 8080;
    private Gson gson = new Gson();

    /**
     * Start the server at :8080 port.
     * 
     * @throws IOException
     */
    public App() throws IOException {
        super(DEFAULT_PORT);

        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        System.out.println("\nRunning!\n");
    }

    // Handles HTTP requests
    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();
        Map<String, String> params = session.getParms();
        HashMap<String, Object> response = new HashMap<>();
        if (uri.equals("/newgame")) {
            params.putIfAbsent("god1", "DefaultGod");
            params.putIfAbsent("god2", "DefaultGod");
            game = new Game("P1", "P2", params.get("god1"), params.get("god2"));
            List<CellView> cells = game.getGrid().getView();
            response.put("cells", cells);
            response.put("winner", null);
        } else if (uri.equals("/play")) {
            int x = Integer.parseInt(params.get("x"));
            int y = Integer.parseInt(params.get("y"));
            game = game.play(x, y);
            Player winner = game.checkWinCondition();
            response.put("winner", winner != null ? winner.getName() : null);
            if (winner != null) {
                game.getGrid().resetSelectableCells();
            }
            List<CellView> cells = game.getGrid().getView();
            response.put("cells", cells);
        } else if (uri.equals("/pass")) {
            game = game.passGodPower();
            List<CellView> cells = game.getGrid().getView();
            response.put("cells", cells);
            Player winner = game.checkWinCondition();
            response.put("winner", winner != null ? winner.getName() : null);
        }
        response.put("currentPlayer", game.getCurrentPlayer().getName());
        response.put("isGodPowerAvailable", game.isGodPowerAvailable());
        return newFixedLengthResponse(gson.toJson(response));

    }

    public static class Test {
        public String getText() {
            return "Hello World!";
        }
    }
}