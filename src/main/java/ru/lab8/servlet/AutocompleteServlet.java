package ru.lab8.servlet;

import com.google.gson.Gson;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.lab8.dao.MusicDao;
import ru.lab8.entity.Composition;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/autocomplete")
public class AutocompleteServlet extends HttpServlet {

    private final MusicDao dao = new MusicDao();
    private final Gson gson = new Gson();

    public static class Suggestion {

        private final String title;
        private final int duration;
        private final String albumTitle;
        private final int albumId;

        public Suggestion(String title, int duration, String albumTitle, int albumId) {
            this.title = title;
            this.duration = duration;
            this.albumTitle = albumTitle;
            this.albumId = albumId;
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String term = req.getParameter("term");
        List<Suggestion> suggestions = new ArrayList<>();
        if (term != null && !term.trim().isEmpty()) {
            for (Composition c : dao.findCompositionsByTitle(term.trim())) {
                suggestions.add(new Suggestion(c.getTitle(), c.getDuration(),
                        c.getAlbum().getTitle(), c.getAlbum().getId()));
            }
        }
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().write(gson.toJson(suggestions));
    }
}
