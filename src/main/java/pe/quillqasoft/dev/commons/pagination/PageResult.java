package pe.quillqasoft.dev.commons.pagination;

import java.util.List;

public record PageResult<T>(
        List<T> content,
        int currentPage,
        int pageSize,
        long totalElements,
        int totalPages,
        boolean hasNext
) {}
