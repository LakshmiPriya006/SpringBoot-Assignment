package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with 10 authors and 10 books on application startup.
 *
 * Uses a guard (count() == 0) so data is only inserted once even if the
 * application is restarted without recreating the schema.
 *
 * Entities are saved via the repositories directly to avoid triggering
 * the duplicate-name check in AuthorService (which is a feature, not a bug,
 * but would fail on re-seed).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private AuthorRepository authorRepository;
    @Autowired private BookRepository   bookRepository;

    @Override
    public void run(String... args) {
        // Guard: only seed when tables are empty
        if (authorRepository.count() > 0) {
            System.out.println("ℹ️  Database already populated — skipping seed.");
            return;
        }

        // ============================================================
        //  10 Authors
        // ============================================================
        Author a1 = authorRepository.save(new Author("Ernest Hemingway",
        "American",
        "American novelist, short-story writer, and journalist known for his economical " +
        "writing style and adventurous life. His novel The Old Man and the Sea won the Pulitzer Prize."));

        Author a2 = authorRepository.save(new Author("Jane Austen",
                "British",
                "English novelist celebrated for her keen observations of society, manners, and " +
                "relationships. Pride and Prejudice remains one of the most beloved novels in literature."));

        Author a3 = authorRepository.save(new Author("Paulo Coelho",
                "Brazilian",
                "Brazilian lyricist and novelist best known for The Alchemist, a philosophical novel " +
                "that has inspired millions of readers around the world."));

        Author a4 = authorRepository.save(new Author("Virginia Woolf",
                "British",
                "Modernist English writer recognised for her innovative narrative techniques and " +
                "deep psychological insight. Mrs Dalloway and To the Lighthouse are among her major works."));

        Author a5 = authorRepository.save(new Author("Leo Tolstoy",
                "Russian",
                "Russian novelist and philosopher regarded as one of the greatest writers of all time. " +
                "His masterpieces include War and Peace and Anna Karenina."));

        Author a6 = authorRepository.save(new Author("Jhumpa Lahiri",
                "Indian-American",
                "Pulitzer Prize-winning author known for exploring themes of immigration, identity, " +
                "and cultural belonging in works like Interpreter of Maladies and The Namesake."));

        Author a7 = authorRepository.save(new Author("Mark Twain",
                "American",
                "American writer and humorist celebrated for his wit and social criticism. " +
                "The Adventures of Tom Sawyer and Adventures of Huckleberry Finn are literary classics."));

        Author a8 = authorRepository.save(new Author("Franz Kafka",
                "Czech",
                "German-speaking writer known for surreal and existential works that explore alienation, " +
                "bureaucracy, and anxiety. The Metamorphosis is his most famous novella."));

        Author a9 = authorRepository.save(new Author("Arundhati Roy",
                "Indian",
                "Indian author and activist best known for The God of Small Things, which won the Booker Prize. " +
                "Her works often address social justice and political issues."));

        Author a10 = authorRepository.save(new Author("Neil Gaiman",
                "British",
                "Acclaimed author of fantasy, mythology, and graphic novels known for imaginative storytelling. " +
                "Popular works include American Gods, Coraline, and The Sandman series."));

        // ============================================================
        //  10 Books  (one per author)
        // ============================================================
        bookRepository.save(new Book("1984",
                "978-0-452-28423-4", "Dystopian Fiction", 1949, a1));

        bookRepository.save(new Book("Harry Potter and the Philosopher's Stone",
                "978-0-7475-3269-9", "Fantasy", 1997, a2));

        bookRepository.save(new Book("Norwegian Wood",
                "978-0-375-70402-7", "Literary Fiction", 1987, a3));

        bookRepository.save(new Book("One Hundred Years of Solitude",
                "978-0-06-088328-7", "Magical Realism", 1967, a4));

        bookRepository.save(new Book("Beloved",
                "978-1-4000-3341-6", "Historical Fiction", 1987, a5));

        bookRepository.save(new Book("Crime and Punishment",
                "978-0-14-044913-6", "Psychological Fiction", 1866, a6));

        bookRepository.save(new Book("Purple Hibiscus",
                "978-1-61695-677-6", "Literary Fiction", 2003, a7));

        bookRepository.save(new Book("The Remains of the Day",
                "978-0-679-73172-5", "Literary Fiction", 1989, a8));

        bookRepository.save(new Book("The House of the Spirits",
                "978-0-553-38380-1", "Magical Realism", 1982, a9));

        bookRepository.save(new Book("The Left Hand of Darkness",
                "978-0-441-47812-5", "Science Fiction", 1969, a10));

        System.out.println("✅ Sample data loaded: 10 Authors and 10 Books");
    }
}
