package ru.lab8.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.lab8.dao.MusicDao;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/queries")
public class QueryServlet extends HttpServlet {

    private final MusicDao dao = new MusicDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<String[]> shortest = new ArrayList<>();
        for (Object[] row : dao.queryShortestComposition()) {
            int sec = ((Number) row[1]).intValue();
            shortest.add(new String[] { (String) row[0], String.valueOf(sec), format(sec) });
        }

        List<String[]> stats = new ArrayList<>();
        for (Object[] row : dao.queryArtistStats()) {
            int sec = ((Number) row[2]).intValue();
            stats.add(new String[] { (String) row[0], String.valueOf(row[1]),
                    String.valueOf(sec), format(sec) });
        }

        req.setAttribute("shortest", shortest);
        req.setAttribute("stats", stats);
        req.getRequestDispatcher("/queries.jsp").forward(req, resp);
    }

    private static String format(int seconds) {
        return seconds / 60 + ":" + String.format("%02d", seconds % 60);
    }
}
