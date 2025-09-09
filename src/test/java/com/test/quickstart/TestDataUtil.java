package com.test.quickstart;

import com.test.quickstart.domain.dto.AuthorDto;
import com.test.quickstart.domain.dto.BookDto;
import com.test.quickstart.domain.entities.AuthorEntity;
import com.test.quickstart.domain.entities.BookEntity;

import java.util.ArrayList;
import java.util.List;

public class TestDataUtil {

    private TestDataUtil() {

    }

    public static AuthorEntity createTestAuthor() {
        return AuthorEntity.builder()
//                .id(1L)
                .name("Test Author")
                .age(80)
                .build();
    }

    public static List<AuthorEntity> createMultipleTestAuthors(int noOfTestAuthorsToBeCreated) {
        ArrayList<AuthorEntity> authorEntities = new ArrayList<>();
        for (int i = 1; i <= noOfTestAuthorsToBeCreated; i++) {
            AuthorEntity baseAuthorEntity = createTestAuthor();
            authorEntities.add(AuthorEntity.builder()
//                    .id((long) i)
                    .name(baseAuthorEntity.getName() + " " + i)
                    .age(baseAuthorEntity.getAge() + i)
                    .build());
        }
        return authorEntities;
    }

    public static BookEntity createTestBookEntity(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("120")
                .title("A new dawn")
                .authorEntity(authorEntity)
                .build();
    }

    public static BookDto createTestBookDto(final AuthorDto authorDto) {
        return BookDto.builder()
                .isbn("120")
                .title("A new dawn")
                .author(authorDto)
                .build();
    }

    public static List<BookEntity> createMultipleBooks(AuthorEntity authorEntity, int noOfTestBooksToBeCreated) {
        ArrayList<BookEntity> bookEntities = new ArrayList<>();
        for (int i = 1; i <= noOfTestBooksToBeCreated; i++) {
            BookEntity baseBookEntity = createTestBookEntity(authorEntity);
            bookEntities.add(BookEntity.builder()
                    .authorEntity(authorEntity)
                    .isbn(baseBookEntity.getIsbn() + " " + i)
                    .title(baseBookEntity.getTitle() + " " + i)
                    .build());
        }
        return bookEntities;
    }
}
