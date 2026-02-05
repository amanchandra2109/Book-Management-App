package com.books.controller;

import com.books.exception.IdNotFoundException;
import com.books.repository.BookRepository;
import com.books.exception.NoRecordAvailableException;
import com.books.dto.ResponseStructure;
import com.books.entity.Books;
import com.books.service.BookService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.List;
import java.util.Optional;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;

    //Save one  Book Record

    @PostMapping("/books")
     public ResponseEntity<ResponseStructure<Books>> saveBook(@RequestBody Books books){
        return bookService.saveBook(books);
     }

    //Save List Of Book Record

     @PostMapping("/books/all")
     public ResponseEntity<ResponseStructure<List<Books>>> saveAllBooks(@RequestBody List<Books> books){
       return bookService.saveAllBooks(books);

     }

     //Fetch List of Book Record

     @GetMapping("/books")
    public ResponseEntity<ResponseStructure<List<Books>>> getAllBooks(){
        return bookService.getAllBooks();

     }

    // Fetch one Book Record buy using Id
    @GetMapping("/books/{id}")
    public ResponseEntity<ResponseStructure<Books>> getBookByID(@PathVariable Integer id){
        return bookService.getBookByID(id);
    }

    //Update The Existing Book Record
    @PutMapping("/books")
    public ResponseEntity<ResponseStructure<Books>>updateBook(@RequestBody Books books){
        return  bookService.updateBook(books);
    }

    //Delete Book Record
    @DeleteMapping("/books/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteRecord(@PathVariable Integer id ){
       return  bookService.deleteRecord(id);
    }

    // fetch record using title

    @GetMapping("/title/{title}")
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByTitle(@PathVariable String title){
      return bookService.getBookByTitle(title);
    }


                //    fetch details by using Title and Author

    @GetMapping("/title/author/{title}/{author}")
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByTitleAndAuthor(@PathVariable String title, @PathVariable String author){
      return bookService.getBookByTitleAndAuthor(title, author);

    }

                     //fetch record  by using Price

    @GetMapping("/price/{price}")
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByPriceGreaterThan(@PathVariable Double price){
       return bookService.getBookByPriceGreaterThan(price);
        }


    //Fetch Record by using price between the startRange and endRange
    @GetMapping("price/rangeBetween/{startRange}/{endRange}")
    public ResponseEntity<ResponseStructure<List<Books>>> getBooksByPriceRange(@PathVariable Double startRange, @PathVariable Double endRange){
    return bookService.getBooksByPriceRange(startRange, endRange);
    }

      // fetch record by using Availability...

    @GetMapping("/availability")
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByAvailabilty(){
        return bookService.getBookByAvailabilty();
    }

                // Fetch Record Based on Published Year
    @GetMapping("publishedYear/{publishedYear}")
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByPublishedYear(@PathVariable Integer publishedYear) {
       return bookService.getBookByPublishedYear(publishedYear);
        }

        // Fetch Record base on Genre
    @GetMapping("genre/{genre}")
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByGenre(@PathVariable String genre){
        return bookService.getBookByGenre(genre);
         }

         // Fetch Record using Pagination
    @GetMapping("/pagination/{pn}/{ps}")
    public ResponseEntity<ResponseStructure<Page<Books>>> getBookByPagination(@PathVariable int pn ,@PathVariable int ps){
        return bookService.getBookByPagination(pn, ps);
    }

    // Fetch Record using Sorting\

    @GetMapping("/sorting/{field}")
    public ResponseEntity<ResponseStructure<List<Books>>> getBookBySorting(@PathVariable String field){
        return bookService.getBookBySorting(field);
    }

    // Fetch Record using Pagination And Sorting
    @GetMapping("/pgAndSort/{pn}/{ps}/{field}")
    public ResponseEntity<ResponseStructure<Page<Books>>> getBookByPaginationAndSorting(@PathVariable  int pn, @PathVariable int ps,
                                                                                        @PathVariable String field){
        return bookService.getBookByPaginationAndSorting(pn,ps,field);
    }

}




