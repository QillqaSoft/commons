package pe.quillqasoft.dev.commons.pagination;

import java.util.List;

/**
 * Represents the result of a paginated query.
 *
 * @param <T>           the type of elements in the paginated collection.
 * @param content       the list of items on the current page.
 * @param currentPage   the current page number.
 * @param pageSize      the number of items per page.
 * @param totalElements the total number of items available across all pages.
 * @param totalPages    the total number of pages available.
 * @param hasNext       true if there is a next page, false otherwise.
 */
public record PageResult<T>(
        List<T> content,
        int currentPage,
        int pageSize,
        long totalElements,
        int totalPages,
        boolean hasNext
) {}