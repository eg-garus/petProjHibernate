package ru.lab8.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.lab8.dao.MusicDao;
import ru.lab8.entity.Artist;

import java.io.IOException;

@WebServlet("/artists")
public class ArtistServlet extends HttpServlet {

    private final MusicDao dao = new MusicDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String editId = req.getParameter("edit");
        if (editId != null) {
            try {
                req.setAttribute("editArtist", dao.getArtist(Integer.parseInt(editId)));
            } catch (NumberFormatException e) {
            }
        }
        req.setAttribute("artists", dao.listArtists());
        req.getRequestDispatcher("/artists.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        try {
            if ("save".equals(action)) {
                Artist artist = req.getParameter("id").isEmpty()
                        ? new Artist()
                        : dao.getArtist(Integer.parseInt(req.getParameter("id")));
                if (artist != null) {
                    artist.setName(req.getParameter("name").trim());
                    if (artist.getId() == 0) {
                        dao.save(artist);
                    } else {
                        dao.update(artist);
                    }
                }
            } else if ("delete".equals(action)) {
                dao.deleteArtist(Integer.parseInt(req.getParameter("id")));
            }
        } catch (NumberFormatException ignored) {
        }
        resp.sendRedirect(req.getContextPath() + "/artists");
    }
}
