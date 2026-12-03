package ru.lab8.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ru.lab8.dao.MusicDao;
import ru.lab8.entity.Composition;

import java.io.IOException;

@WebServlet("/compositions")
public class CompositionServlet extends HttpServlet {

    private final MusicDao dao = new MusicDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String editId = req.getParameter("edit");
        if (editId != null) {
            try {
                req.setAttribute("editComposition", dao.getComposition(Integer.parseInt(editId)));
            } catch (NumberFormatException e) {
            }
        }
        req.setAttribute("compositions", dao.listCompositions());
        req.setAttribute("albums", dao.listAlbums());
        req.getRequestDispatcher("/compositions.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        try {
            if ("save".equals(action)) {
                Composition composition = req.getParameter("id").isEmpty()
                        ? new Composition()
                        : dao.getComposition(Integer.parseInt(req.getParameter("id")));
                if (composition != null) {
                    composition.setTitle(req.getParameter("title").trim());
                    composition.setDuration(Integer.parseInt(req.getParameter("duration")));
                    composition.setAlbum(dao.getAlbum(Integer.parseInt(req.getParameter("albumId"))));
                    if (composition.getAlbum() != null && composition.getDuration() > 0) {
                        if (composition.getId() == 0) {
                            dao.save(composition);
                        } else {
                            dao.update(composition);
                        }
                    }
                }
            } else if ("delete".equals(action)) {
                dao.deleteComposition(Integer.parseInt(req.getParameter("id")));
            }
        } catch (NumberFormatException ignored) {
        }
        resp.sendRedirect(req.getContextPath() + "/compositions");
    }
}
