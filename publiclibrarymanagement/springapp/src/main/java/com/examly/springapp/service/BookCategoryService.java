package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.domain.Page;

public interface BookCategoryService {

    BookCategory addBookCategory(BookCategory category);

    java.util.List<BookCategory> getAllBookCategories();

    BookCategory getBookCategoryById(Long id);

    BookCategory updateBookCategory(Long id, BookCategory category);

    
    Page<BookCategory> getBookCategoriesWithPagination(int page, int size);
}
