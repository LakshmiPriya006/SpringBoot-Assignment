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
        Author a1 = authorRepository.save(new Author("Albert Camus",
        "French-Algerian",
        "Nobel Prize-winning philosopher, journalist, and novelist associated with absurdism " +
        "and existentialism. His works The Stranger and The Plague explored themes of meaning, " +
        "rebellion, and the human condition."));

        Author a2 = authorRepository.save(new Author("Toni Morrison",
                "American",
                "Pulitzer and Nobel Prize-winning novelist celebrated for powerful portrayals of " +
                "African-American life and history. Her acclaimed novel Beloved is considered a " +
                "masterpiece of modern literature."));

        Author a3 = authorRepository.save(new Author("Haruki Murakami",
                "Japanese",
                "Internationally renowned Japanese novelist known for blending surrealism, loneliness, " +
                "and pop culture references. Norwegian Wood and Kafka on the Shore brought him worldwide recognition."));

        Author a4 = authorRepository.save(new Author("Isabel Allende",
                "Chilean",
                "Celebrated Latin American author known for magical realism and emotionally rich storytelling. " +
                "The House of the Spirits became one of the most influential novels in Spanish-language literature."));

        Author a5 = authorRepository.save(new Author("George Orwell",
                "British",
                "English novelist, essayist, and critic famous for political satire and social commentary. " +
                "Animal Farm and 1984 remain among the most influential dystopian novels ever written."));

        Author a6 = authorRepository.save(new Author("Maya Angelou",
                "American",
                "Poet, memoirist, and civil rights activist best known for I Know Why the Caged Bird Sings. " +
                "Her works explored resilience, identity, racism, and empowerment."));

        Author a7 = authorRepository.save(new Author("Kazuo Ishiguro",
                "British",
                "Nobel Prize-winning novelist recognised for emotionally restrained prose and themes of memory " +
                "and regret. The Remains of the Day won the Booker Prize in 1989."));

        Author a8 = authorRepository.save(new Author("Gabriel García Márquez",
                "Colombian",
                "Nobel Prize-winning writer and pioneer of magical realism. His masterpiece One Hundred Years " +
                "of Solitude transformed Latin American literature and gained worldwide acclaim."));

        Author a9 = authorRepository.save(new Author("Sylvia Plath",
                "American",
                "Influential poet and novelist known for deeply personal and emotionally intense writing. " +
                "The Bell Jar and her poetry collections became landmarks of confessional literature."));

        Author a10 = authorRepository.save(new Author("Umberto Eco",
                "Italian",
                "Italian novelist, philosopher, and semiotician best known for The Name of the Rose. " +
                "His works combined historical fiction, mystery, philosophy, and intellectual analysis."));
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
