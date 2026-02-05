package com.books.repository;

import com.books.entity.Books;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface BookRepository  extends JpaRepository<Books,Integer > {

    // fetch all book based on title
    List<Books> findByTitle(String title);

    //fetch all book based on title and author
    List<Books> findByTitleAndAuthor(String title, String author);

    //fetch all book where price is greaterthan
    List<Books> findByPriceGreaterThan(Double price);

    //fetch all book based on price range
    List<Books> findByPriceBetween(Double startRange, Double endRange);

    //Custom method using HQL Query

    @Query("Select b from Books b where b.availability=true")
    List<Books> getBookByAvailability();

    @Query("Select b from Books b where b.publishedYear = ?1")
    List<Books> getBookByPublishedYear(Integer publishedYear);

    @Query("Select b from Books b where b.genre=:genre")
    List<Books> getBookByGenre(String  genre);


}
