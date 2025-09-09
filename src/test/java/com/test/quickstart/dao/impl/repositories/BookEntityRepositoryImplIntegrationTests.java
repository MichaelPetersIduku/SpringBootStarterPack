package com.test.quickstart.dao.impl.repositories;

import com.test.quickstart.TestDataUtil;
import com.test.quickstart.domain.entities.AuthorEntity;
import com.test.quickstart.domain.entities.BookEntity;
import com.test.quickstart.repositories.AuthorRepository;
import com.test.quickstart.repositories.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookEntityRepositoryImplIntegrationTests {

    private BookRepository underTest;
    private AuthorRepository authorDao;

    @Autowired
    public BookEntityRepositoryImplIntegrationTests(BookRepository underTest, AuthorRepository authorDao) {
        this.underTest = underTest;
        this.authorDao = authorDao;
    }

    @Test
    public void testThatBookCanBeCreatedAndRecalled() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthor();
        authorDao.save(authorEntity);
        BookEntity bookEntity = TestDataUtil.createTestBookEntity(authorEntity);
        underTest.save(bookEntity);
        Optional<BookEntity> result = underTest.findById(bookEntity.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(bookEntity);
    }

    @Test
    public void testThatMultipleBooksCanBeCreatedAndRecalled() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthor();
        authorDao.save(authorEntity);

        List<BookEntity> testBookEntities = TestDataUtil.createMultipleBooks(authorEntity, 3);
        testBookEntities.forEach(bookEntity -> {
            underTest.save(bookEntity);
            Optional<BookEntity> result = underTest.findById(bookEntity.getIsbn());
            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(bookEntity);
        });

        Iterable<BookEntity> result = underTest.findAll();

        assertThat(result)
                .hasSize(3)
                .containsExactly(testBookEntities.toArray(new BookEntity[0]));
    }

    @Test
    public void testThatBookCanBeUpdated() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthor();
        authorDao.save(authorEntity);

        BookEntity bookEntityA = TestDataUtil.createTestBookEntity(authorEntity);
        underTest.save(bookEntityA);

        bookEntityA.setTitle("Updated Book Title");
        underTest.save(bookEntityA);

        Optional<BookEntity> result = underTest.findById(bookEntityA.getIsbn());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(bookEntityA);
    }

    @Test
    public void testThatBookCanBeDeleted() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthor();
        BookEntity bookEntityA = TestDataUtil.createTestBookEntity(authorEntityA);
        underTest.save(bookEntityA);

        underTest.deleteById(bookEntityA.getIsbn());
        Optional<BookEntity> result = underTest.findById(bookEntityA.getIsbn());

        assertThat(result).isEmpty();
    }
}
