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

    private Game game;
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

    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();
        Map<String, String> params = session.getParms();
        HashMap<String, Object> response = new HashMap<>();
        if (uri.equals("/newgame")) {
            game = new Game("P1", "P2");
            response.put("cells", game.getGrid().getView());
            response.put("currentPlayer", game.getCurrentPlayer().getName());
            response.put("winner", null);
            return newFixedLengthResponse(gson.toJson(response));
        } else if (uri.equals("/play")) {
            int x = Integer.parseInt(params.get("x"));
            int y = Integer.parseInt(params.get("y"));
            game = game.play(x, y);
            List<CellView> cells = game.getGrid().getView();
            response.put("cells", cells);
            response.put("currentPlayer", game.getCurrentPlayer().getName());
            Player winner = game.checkWinCondition();
            response.put("winner", winner != null ? winner.getName() : null);
            if (game.getStatus().equals("initial")) {
                for (CellView cell : cells) {
                    if (cell.occupant() != null) {
                        CellView newCell = new CellView(cell.x(), cell.y(), cell.height(), cell.occupant(), false);
                        cells.set(cell.x() * (1 + 1 + 1 + 1 + 1) + cell.y(), newCell);
                    }
                }
            }
            return newFixedLengthResponse(gson.toJson(response));
        }
        return newFixedLengthResponse(uri.toString());
    }

    public static class Test {
        public String getText() {
            return "Hello World!";
        }
    }
}