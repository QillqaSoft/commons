package pe.quillqasoft.dev.commons.pagination;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PageResultTest {

    @Test
    @DisplayName("Should instantiate PageResult and access fields correctly")
    void shouldCreatePageResultAndAccessFields() {
        List<String> content = List.of("Item 1", "Item 2");
        int currentPage = 1;
        int pageSize = 10;
        long totalElements = 25L;
        int totalPages = 3;
        boolean hasNext = true;

        PageResult<String> result = new PageResult<>(
                content, currentPage, pageSize, totalElements, totalPages, hasNext
        );

        assertEquals(content, result.content());
        assertEquals(currentPage, result.currentPage());
        assertEquals(pageSize, result.pageSize());
        assertEquals(totalElements, result.totalElements());
        assertEquals(totalPages, result.totalPages());
        assertEquals(hasNext, result.hasNext());
    }

    @Test
    @DisplayName("Should correctly validate equality and hashCode between instances")
    void shouldValidateEqualityAndHashCode() {
        List<String> content = List.of("A", "B");
        PageResult<String> result1 = new PageResult<>(content, 0, 10, 2L, 1, false);
        PageResult<String> result2 = new PageResult<>(content, 0, 10, 2L, 1, false);

        List<String> differentContent = List.of("C", "D");
        PageResult<String> result3 = new PageResult<>(differentContent, 1, 10, 12L, 2, true);

        assertEquals(result1, result2, "Objects with identical data should be equal");
        assertEquals(result1.hashCode(), result2.hashCode(), "Hash codes should match for equal objects");
        assertNotEquals(result1, result3, "Objects with different data should not be equal");
    }
}