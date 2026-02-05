package com.books.service;

import com.books.dao.BookDao;
import com.books.dto.ResponseStructure;
import com.books.entity.Books;
import com.books.exception.IdNotFoundException;
import com.books.exception.NoRecordAvailableException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
private BookDao bookDao;

    // save one Book Record...

    public ResponseEntity<ResponseStructure<Books>> saveBook(@RequestBody Books books){
        Books b= bookDao.save(books);
        ResponseStructure<Books> response= new ResponseStructure<>();
        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Saved Successfully");
        response.setData(b);
        return new ResponseEntity<ResponseStructure<Books>>(response,HttpStatus.CREATED);

    }

        // saving Multiple book Records..
        public ResponseEntity<ResponseStructure<List<Books>>> saveAllBooks(@RequestBody List<Books> books){
            List<Books> list =bookDao.saveAll(books);
            ResponseStructure<List<Books>> response= new ResponseStructure<>();

            response.setStatusCode(HttpStatus.CREATED.value());
            response.setMessage("Saved Successfully");
            response.setData(list);
            return new ResponseEntity<ResponseStructure<List<Books>>>(response, HttpStatus.CREATED);

        }

    //Fetch List of Book Record
    public ResponseEntity<ResponseStructure<List<Books>>> getAllBooks(){
        List<Books> list =bookDao.findAllBooks();
        ResponseStructure<List<Books>> response= new ResponseStructure<>();

        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Saved Successfully");
        response.setData(list);
        return new ResponseEntity<ResponseStructure<List<Books>>>(response, HttpStatus.OK);

    }

              // fetch book by Specific Id..

    public ResponseEntity<ResponseStructure<Books>> getBookByID(@PathVariable Integer id){
        ResponseStructure<Books> response= new ResponseStructure<>();

        Optional<Books> opt  =bookDao.findBooksById(id);

        if(opt.isPresent()){
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Found");
            response.setData(opt.get());
            return new ResponseEntity<ResponseStructure<Books>>(response,HttpStatus.OK);

        }
        else
            throw new NoRecordAvailableException("Book Not FOund");
    }

    // Updating the record
    public ResponseEntity<ResponseStructure<Books>>updateBook(@RequestBody Books books){
        ResponseStructure<Books> response = new ResponseStructure<>();
        if(books.getId()==null){
            response.setStatusCode(HttpStatus.BAD_REQUEST.value());
            response.setMessage("Id must be Passed to Update Records");
            response.setData(null);
            return new ResponseEntity<ResponseStructure<Books>>(response,HttpStatus.BAD_REQUEST);

        }
        Optional<Books>opt = bookDao.findBooksById(books.getId());
        if (opt.isPresent()){

            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Update  Succesfully ");
            response.setData(bookDao.save(books));;
            return new ResponseEntity<ResponseStructure<Books>>(response,HttpStatus.OK);

        }
        else{
            throw new NoRecordAvailableException("Book not found for this id : "+books.getId());
        }

    }

    // Delete the Book Record
    public ResponseEntity<ResponseStructure<String>> deleteRecord(@PathVariable Integer id ){
        Optional<Books> opt= bookDao.findBooksById(id);
        if(!opt.isPresent()){
            throw new IdNotFoundException("Book Id Not Found");
        }
        bookDao.delete(opt.get());
        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Book Deleted Successfully");
        response.setData("Deleted");
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    // Fetch Book Record based on Title
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByTitle(@PathVariable String title){
        ResponseStructure<List<Books>> response = new ResponseStructure<List<Books>>();
        List<Books> books = bookDao.findByTitle(title);
        if(!books.isEmpty()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setData(books);
            response.setMessage("Book record with Title : "+ title + " retrived sucessfully");

            return new ResponseEntity<ResponseStructure<List<Books>>>(response,HttpStatus.OK);
        }
        else {
            throw new NoRecordAvailableException("Book record with title: "+ title +" Doesn't Exit in DB");
        }
    }

    //    fetch details by using Title and Author
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByTitleAndAuthor
    (@PathVariable String title, @PathVariable String author){
        List<Books> book= bookDao.findByTitleAndAuthor(title,author);
        ResponseStructure<List<Books>> response= new ResponseStructure<>();
        if(!book.isEmpty()){
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Record with Title and Author");
            response.setData(book);
            return new ResponseEntity<ResponseStructure<List<Books>>>(response, HttpStatus.OK);
        }
        else
            throw new NoRecordAvailableException("Book Record with Title : +"+title+" and Author : "+author+ " is not Exists in DB");

    }

    //fetch record  by using Price
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByPriceGreaterThan(@PathVariable Double price){
        List<Books> book = bookDao.findByPriceGreaterThan(price);
        ResponseStructure<List<Books>> response= new ResponseStructure<>();
        if(!book.isEmpty()){
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Record based on Price");
            response.setData(book);
            return new ResponseEntity<ResponseStructure<List<Books>>>(response, HttpStatus.OK);

        }
        else
            throw new NoRecordAvailableException("Book Record with  price : "+price+"is greater than in Database ");
    }

    //Fetch Record by using price between the startRange and endRange

    public ResponseEntity<ResponseStructure<List<Books>>> getBooksByPriceRange(@PathVariable Double startRange, @PathVariable Double endRange){

        List<Books> book = bookDao.findByPriceBetween(startRange,endRange);
        ResponseStructure<List<Books>> response= new ResponseStructure<>();
        if(!book.isEmpty()){
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Record Betweent the Range");
            response.setData(book);
            return new ResponseEntity<ResponseStructure<List<Books>>>(response, HttpStatus.OK);

        }
        else
            throw new NoRecordAvailableException("No Book Record Found Between the StartRange : "+startRange+ "and EndRange"+endRange+"in Databse");
    }

    // fetch record by using Availability...

    public ResponseEntity<ResponseStructure<List<Books>>> getBookByAvailabilty(){
        List<Books> book = bookDao.getBookByAvailability();
        ResponseStructure<List<Books>> response = new ResponseStructure<>();
        if(!book.isEmpty()){
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Record based on Availabilty");
            response.setData(book);
            return new ResponseEntity<ResponseStructure<List<Books>>>(response,HttpStatus.OK);
        }
        else
            throw new NoRecordAvailableException("Book Record Not Found Based on Availabilty in Database");
    }

    // Fetch Record Based on Published Year
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByPublishedYear(@PathVariable Integer publishedYear) {
        List<Books> book = bookDao.getBookByPublishedYear(publishedYear);
        ResponseStructure<List<Books>> response = new ResponseStructure<>();
        if (!book.isEmpty()) {
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Record based on Published Year");
            response.setData(book);
            return new ResponseEntity<ResponseStructure<List<Books>>>(response, HttpStatus.OK);
        } else
            throw new NoRecordAvailableException("Book Record Not found in " + publishedYear + "in Database");
    }

    // Fetch Record base on Genre
    public ResponseEntity<ResponseStructure<List<Books>>> getBookByGenre(@PathVariable String genre){
        List<Books> book = bookDao.getBookByGenre(genre);
        ResponseStructure<List<Books>> response = new ResponseStructure<>();
        if(!book.isEmpty()){
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Book Record based on Genre");
            response.setData(book);
            return new ResponseEntity<ResponseStructure<List<Books>>>(response,HttpStatus.OK);
        }
        else
            throw new NoRecordAvailableException("Book Record Not Found Based on Genre"+genre+" in Database");
    }

    // Fetch Book Record Using Pagination

    public ResponseEntity<ResponseStructure<Page<Books>>> getBookByPagination(int pn, int ps) {

        Page<Books> pgBook = bookDao.getBookByPagination(pn, ps);
        if(!pgBook.isEmpty()){
            ResponseStructure<Page<Books>> response= new ResponseStructure<>();
            response.setData(pgBook);
            response.setMessage("Data Fetched using Pagination");
            response.setStatusCode(HttpStatus.OK.value());
            return new ResponseEntity<ResponseStructure<Page<Books>>>(response, HttpStatus.OK);
        }
        else
            throw  new NoRecordAvailableException("No Record is Present in Database");


    }

    // Fetch Book Record Using Sorting

    public ResponseEntity<ResponseStructure<List<Books>>> getBookBySorting(String field) {
        List<Books> sortBook = bookDao.getBookBySorting(field);
        if(!sortBook.isEmpty()){
            ResponseStructure<List<Books>> response= new ResponseStructure<>();
            response.setStatusCode(HttpStatus.OK.value());
            response.setData(sortBook);
            response.setMessage("Data Fetched using sorting");
            return new ResponseEntity<ResponseStructure<List<Books>>>(response, HttpStatus.OK);
        }
        else
            throw new NoRecordAvailableException("No Record is Present to be Sort");




    }

    public ResponseEntity<ResponseStructure<Page<Books>>> getBookByPaginationAndSorting(int pn, int ps, String field) {
        Page<Books> book = bookDao.getBookByPaginationAndSorting(pn,ps,field);
        if(!book.isEmpty()){
            ResponseStructure<Page<Books>> response= new ResponseStructure<>();
            response.setStatusCode(HttpStatus.OK.value());
            response.setData(book);
            response.setMessage("Data Fetched using sorting");
            return new ResponseEntity<ResponseStructure<Page<Books>>>(response, HttpStatus.OK);
        }
        else
            throw new NoRecordAvailableException("No Record is Present to be Sort");
    }
}
