package ru.lab8.dao;

import org.hibernate.Session;

import ru.lab8.entity.Album;
import ru.lab8.entity.Artist;
import ru.lab8.entity.Composition;
import ru.lab8.util.HibernateUtil;

import java.util.List;
import java.util.function.Consumer;

public class MusicDao {

    public List<Artist> listArtists() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Artist order by id", Artist.class).getResultList();
        }
    }

    public List<Album> listAlbums() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Album order by id", Album.class).getResultList();
        }
    }

    public List<Composition> listCompositions() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Composition order by id", Composition.class).getResultList();
        }
    }

    public Artist getArtist(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Artist.class, id);
        }
    }

    public Album getAlbum(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Album.class, id);
        }
    }

    public Composition getComposition(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Composition.class, id);
        }
    }

    public void save(Object entity) {
        inTransaction(session -> session.persist(entity));
    }

    public void update(Object entity) {
        inTransaction(session -> session.merge(entity));
    }

    public void deleteArtist(int id) {
        inTransaction(session -> {
            Artist artist = session.get(Artist.class, id);
            if (artist == null) {
                return;
            }
            List<Album> albums = session
                    .createQuery("from Album where artist.id = :artistId", Album.class)
                    .setParameter("artistId", id)
                    .getResultList();
            for (Album album : albums) {
                session.createQuery("delete from Composition where album.id = :albumId")
                        .setParameter("albumId", album.getId())
                        .executeUpdate();
                session.remove(album);
            }
            session.remove(artist);
        });
    }

    public void deleteAlbum(int id) {
        inTransaction(session -> {
            session.createQuery("delete from Composition where album.id = :albumId")
                    .setParameter("albumId", id)
                    .executeUpdate();
            Album album = session.get(Album.class, id);
            if (album != null) {
                session.remove(album);
            }
        });
    }

    public void deleteComposition(int id) {
        inTransaction(session -> {
            Composition composition = session.get(Composition.class, id);
            if (composition != null) {
                session.remove(composition);
            }
        });
    }

    public List<Composition> findCompositionsByTitle(String term) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session
                    .createQuery("from Composition where lower(title) like :pattern order by title", Composition.class)
                    .setParameter("pattern", "%" + term.toLowerCase() + "%")
                    .setMaxResults(8)
                    .getResultList();
        }
    }

    public List<Object[]> queryShortestComposition() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select a.title, min(c.duration) from Album a "
                            + "join Composition c on c.album = a "
                            + "where c.duration >= 300 "
                            + "group by a.id, a.title order by a.title", Object[].class).getResultList();
        }
    }

    public List<Object[]> queryArtistStats() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "select ar.name, count(distinct al.id), sum(c.duration) from Artist ar "
                            + "join Album al on al.artist = ar "
                            + "join Composition c on c.album = al "
                            + "group by ar.id, ar.name order by ar.name", Object[].class).getResultList();
        }
    }

    private void inTransaction(Consumer<Session> work) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            work.accept(session);
            session.getTransaction().commit();
        }
    }
}
