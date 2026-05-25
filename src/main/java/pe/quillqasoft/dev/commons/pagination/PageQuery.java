package pe.quillqasoft.dev.commons.pagination;

public record PageQuery(
        int page,
        int size,
        String sortColumn,
        String sortDirection
) {}

