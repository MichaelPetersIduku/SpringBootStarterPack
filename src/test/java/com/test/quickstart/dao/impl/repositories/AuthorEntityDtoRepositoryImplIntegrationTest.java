package com.test.quickstart.dao.impl.repositories;

import com.test.quickstart.TestDataUtil;
import com.test.quickstart.domain.entities.AuthorEntity;
import com.test.quickstart.repositories.AuthorRepository;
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
public class AuthorEntityDtoRepositoryImplIntegrationTest {

    private AuthorRepository underTest;

    @Autowired
    public AuthorEntityDtoRepositoryImplIntegrationTest(AuthorRepository underTest) {
        this.underTest = underTest;
    }

    @Test
    public void testThatAuthorCanBeCreatedAndRecalled() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthor();
        underTest.save(authorEntity);
        Optional<AuthorEntity> result = underTest.findById(authorEntity.getId());
        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(authorEntity);
    }

    @Test
    public void testThatMultipleAuthorsCanBeCreatedAndRecalled() {
        List<AuthorEntity> testAuthorEntities = TestDataUtil.createMultipleTestAuthors(3);

        for (AuthorEntity authorEntity : testAuthorEntities) {
            underTest.save(authorEntity);
            Optional<AuthorEntity> result = underTest.findById(authorEntity.getId());
            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(authorEntity);
        }

        Iterable<AuthorEntity> result = underTest.findAll();

        assertThat(result)
                .hasSize(3)
                .containsExactly(testAuthorEntities.toArray(new AuthorEntity[0]));

    }

    @Test
    public void testThatAuthorCanBeUpdated() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthor();
        underTest.save(authorEntityA);
        authorEntityA.setName("Updated Name");
        underTest.save(authorEntityA);
        Optional<AuthorEntity> result = underTest.findById(authorEntityA.getId());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(authorEntityA);
    }

    @Test
    public void testThatAuthorCanBeDeleted() {
        AuthorEntity authorEntityA = TestDataUtil.createTestAuthor();
        underTest.save(authorEntityA);
        underTest.deleteById(authorEntityA.getId());
        Optional<AuthorEntity> result = underTest.findById(authorEntityA.getId());

        assertThat(result).isEmpty();
    }

    @Test
    public void testThatGetAuthorsWithAgeLessThan() {
        List<AuthorEntity> authorEntities = TestDataUtil.createMultipleTestAuthors(3);
        underTest.saveAll(authorEntities);

       Iterable<AuthorEntity> result = underTest.ageLessThan(83);
       assertThat(result).containsExactly(authorEntities.stream().filter(author -> author.getAge() < 83).toList().toArray(new AuthorEntity[0]));
    }

    @Test
    public void testThatGetAuthorsWithAgeGreaterThan() {
        List<AuthorEntity> authorEntities = TestDataUtil.createMultipleTestAuthors(3);
        underTest.saveAll(authorEntities);

        Iterable<AuthorEntity> result = underTest.findAuthorsWithAgeGreaterThan(82);
        assertThat(result).containsExactly(authorEntities.stream().filter(author -> author.getAge() > 82).toList().toArray(new AuthorEntity[0]));
    }
}
