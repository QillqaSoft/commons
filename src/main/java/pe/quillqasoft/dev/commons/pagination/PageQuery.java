package pe.quillqasoft.dev.commons.pagination;

/**
 * Represents a query for a paginated collection.
 *
 * @param page          the page number to retrieve.
 * @param size          the number of items per page.
 * @param sortColumn    the column to sort by.
 * @param sortDirection the direction to sort by (e.g., "asc" or "desc").
 */
public record PageQuery(
        int page,
        int size,
        String sortColumn,
        String sortDirection
) {}
