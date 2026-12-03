package ru.lab8.listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.hibernate.Session;

import ru.lab8.entity.Album;
import ru.lab8.entity.Artist;
import ru.lab8.entity.Composition;
import ru.lab8.util.HibernateUtil;

@WebListener
public class InitListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            seedIfNeeded();
        } catch (RuntimeException e) {
            throw new IllegalStateException("Не удалось создать или заполнить таблицы: проверь параметры "
                    + "подключения к PostgreSQL в hibernate.cfg.xml (" + e.getMessage() + ")", e);
        }
    }

    private void seedIfNeeded() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            Long count = session.createQuery("select count(a) from Artist a", Long.class).uniqueResult();
            if (count != null && count == 0) {
                seed(session);
            }
            session.getTransaction().commit();
        }
    }

    private void seed(Session session) {
        Artist beatles = new Artist("The Beatles");
        Artist queen = new Artist("Queen");
        Artist floyd = new Artist("Pink Floyd");
        Artist nirvana = new Artist("Nirvana");
        Artist radiohead = new Artist("Radiohead");
        session.persist(beatles);
        session.persist(queen);
        session.persist(floyd);
        session.persist(nirvana);
        session.persist(radiohead);

        Album abbey = album(session, beatles, "Abbey Road", "rock");
        Album please = album(session, beatles, "Please Please Me", "rock and roll");
        Album opera = album(session, queen, "A Night at the Opera", "rock");
        Album darkSide = album(session, floyd, "The Dark Side of the Moon", "progressive rock");
        Album nevermind = album(session, nirvana, "Nevermind", "grunge");
        Album okComputer = album(session, radiohead, "OK Computer", "alternative rock");

        composition(session, abbey, "Come Together", 260);
        composition(session, abbey, "Something", 182);
        composition(session, abbey, "Oh! Darling", 207);
        composition(session, abbey, "Here Comes the Sun", 186);
        composition(session, abbey, "I Want You (She's So Heavy)", 467);

        composition(session, please, "I Saw Her Standing There", 175);
        composition(session, please, "Love Me Do", 146);
        composition(session, please, "Please Please Me", 122);
        composition(session, please, "Baby It's You", 156);
        composition(session, please, "Twist and Shout", 152);

        composition(session, opera, "Death on Two Legs", 223);
        composition(session, opera, "I'm in Love with My Car", 185);
        composition(session, opera, "You're My Best Friend", 172);
        composition(session, opera, "Lazing on a Sunday Afternoon", 67);
        composition(session, opera, "Bohemian Rhapsody", 355);

        composition(session, darkSide, "Speak to Me", 65);
        composition(session, darkSide, "Breathe", 169);
        composition(session, darkSide, "Time", 421);
        composition(session, darkSide, "Money", 382);
        composition(session, darkSide, "Us and Them", 469);

        composition(session, nevermind, "Smells Like Teen Spirit", 301);
        composition(session, nevermind, "In Bloom", 255);
        composition(session, nevermind, "Come as You Are", 219);
        composition(session, nevermind, "Lithium", 257);
        composition(session, nevermind, "Something in the Way", 232);

        composition(session, okComputer, "Airbag", 284);
        composition(session, okComputer, "Paranoid Android", 383);
        composition(session, okComputer, "Karma Police", 260);
        composition(session, okComputer, "No Surprises", 229);
        composition(session, okComputer, "Lucky", 261);
    }

    private Album album(Session session, Artist artist, String title, String genre) {
        Album album = new Album();
        album.setArtist(artist);
        album.setTitle(title);
        album.setGenre(genre);
        session.persist(album);
        return album;
    }

    private void composition(Session session, Album album, String title, int duration) {
        Composition c = new Composition();
        c.setTitle(title);
        c.setDuration(duration);
        c.setAlbum(album);
        session.persist(c);
    }
}
