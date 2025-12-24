package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    @Override
    public BookCategory addBookCategory(BookCategory category) {
        return bookCategoryRepo.save(category);
    }

    @Override
    public List<BookCategory> getAllBookCategories() {
        return bookCategoryRepo.findAll();
    }

    @Override
    public BookCategory getBookCategoryById(Long id) {
        return bookCategoryRepo.findById(id).orElse(null);
    }

    @Override
    public BookCategory updateBookCategory(Long id, BookCategory category) {
        BookCategory existing = bookCategoryRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            return bookCategoryRepo.save(existing);
        }
        return null;
    }

    @Override
    public Page<BookCategory> getBookCategoriesWithPagination(int page, int size) {
        return bookCategoryRepo.findAll(
                PageRequest.of(page, size, Sort.by("categoryId").ascending())
        );
    }
}
