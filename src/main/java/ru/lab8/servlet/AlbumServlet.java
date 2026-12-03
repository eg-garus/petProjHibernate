package ru.lab8.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.lab8.dao.MusicDao;
import ru.lab8.entity.Album;

import java.io.IOException;

@WebServlet("/albums")
public class AlbumServlet extends HttpServlet {

    private final MusicDao dao = new MusicDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String editId = req.getParameter("edit");
        if (editId != null) {
            try {
                req.setAttribute("editAlbum", dao.getAlbum(Integer.parseInt(editId)));
            } catch (NumberFormatException e) {
            }
        }
        req.setAttribute("albums", dao.listAlbums());
        req.setAttribute("artists", dao.listArtists());
        req.getRequestDispatcher("/albums.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        try {
            if ("save".equals(action)) {
                Album album = req.getParameter("id").isEmpty()
                        ? new Album()
                        : dao.getAlbum(Integer.parseInt(req.getParameter("id")));
                if (album != null) {
                    album.setTitle(req.getParameter("title").trim());
                    album.setGenre(req.getParameter("genre").trim());
                    album.setArtist(dao.getArtist(Integer.parseInt(req.getParameter("artistId"))));
                    if (album.getArtist() != null) {
                        if (album.getId() == 0) {
                            dao.save(album);
                        } else {
                            dao.update(album);
                        }
                    }
                }
            } else if ("delete".equals(action)) {
                dao.deleteAlbum(Integer.parseInt(req.getParameter("id")));
            }
        } catch (NumberFormatException ignored) {
        }
        resp.sendRedirect(req.getContextPath() + "/albums");
    }
}
