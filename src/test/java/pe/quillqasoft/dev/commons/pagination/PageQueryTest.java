package pe.quillqasoft.dev.commons.pagination;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PageQueryTest {

    @Test
    @DisplayName("Should instantiate PageQuery and access fields correctly")
    void shouldCreatePageQueryAndAccessFields() {
        int page = 1;
        int size = 20;
        String sortColumn = "createdAt";
        String sortDirection = "desc";

        PageQuery query = new PageQuery(page, size, sortColumn, sortDirection);

        assertEquals(page, query.page());
        assertEquals(size, query.size());
        assertEquals(sortColumn, query.sortColumn());
        assertEquals(sortDirection, query.sortDirection());
    }

    @Test
    @DisplayName("Should correctly validate equality and hashCode between instances")
    void shouldValidateEqualityAndHashCode() {
        PageQuery query1 = new PageQuery(0, 10, "id", "asc");
        PageQuery query2 = new PageQuery(0, 10, "id", "asc");
        PageQuery query3 = new PageQuery(1, 10, "id", "asc"); // Different page number

        assertEquals(query1, query2, "Objects with identical data should be equal");
        assertEquals(query1.hashCode(), query2.hashCode(), "Hash codes should match for equal objects");
        assertNotEquals(query1, query3, "Objects with different data should not be equal");
    }
}