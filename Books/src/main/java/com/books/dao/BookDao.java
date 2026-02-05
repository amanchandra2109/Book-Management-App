package com.books.dao;


import com.books.entity.Books;
import com.books.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookDao {
    @Autowired
    private BookRepository bookRepository;

    //saving 1 of Book Record
    public Books save(Books books) {
        return bookRepository.save(books);

    }
    //saving List of Book Record
    public List<Books> saveAll(List<Books> books) {
        return  bookRepository.saveAll(books);
    }

    //Fetch List of Book Record
    public List<Books> findAllBooks() {
        return bookRepository.findAll();
    }

    // fetch book by Specific Id..
    public Optional<Books> findBooksById(Integer id) {
        return bookRepository.findById(id);
    }

    // Delete the Record

    public void delete(Books books) {
        bookRepository.delete(books);
    }

    // Fetch the Book Record based On Title
    public List<Books> findByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    // Fetch the Book Record By using Title And Author
    public List<Books> findByTitleAndAuthor(String title, String author) {
        return bookRepository.findByTitleAndAuthor(title, author);
    }

    // Fetch Record Between the Price Greater than
    public List<Books> findByPriceGreaterThan(Double price) {
        return bookRepository.findByPriceGreaterThan(price);
    }

    // Fetch Record by based on Price Between the Range
    public List<Books> findByPriceBetween(Double startRange, Double endRange) {
        return bookRepository.findByPriceBetween(startRange, endRange);

    }

    // fetch record by using Availability...
    public List<Books> getBookByAvailability() {
       return bookRepository.getBookByAvailability();
    }

    // Fetch Record Based on Published Year
    public List<Books> getBookByPublishedYear(Integer publishedYear) {
        return bookRepository.getBookByPublishedYear(publishedYear);
    }

    // Fetch Record base on Genre
    public List<Books> getBookByGenre(String genre) {
        return bookRepository.getBookByGenre(genre);
    }

    //Fetch Record based on Pagination
    public Page<Books> getBookByPagination(int pn, int ps) {
        return bookRepository.findAll(PageRequest.of(pn, ps));
    }

    //Fetch Record based on Sortiing
    public List<Books> getBookBySorting(String field) {
        return bookRepository.findAll(Sort.by(field).ascending());


    }

    public Page<Books> getBookByPaginationAndSorting(int pn, int ps, String field) {
        return bookRepository.findAll(PageRequest.of(pn,ps,Sort.by(field).descending()));
    }
}

