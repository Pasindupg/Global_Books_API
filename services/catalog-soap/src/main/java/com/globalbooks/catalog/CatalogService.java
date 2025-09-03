package com.globalbooks.catalog;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import java.util.ArrayList;
import java.util.List;

@WebService(serviceName = "CatalogService", portName = "CatalogPort", targetNamespace = "http://globalbooks.com/catalog")
public class CatalogService {

    private static List<Book> books = new ArrayList<>();

    static {
        books.add(new Book(1, "Java SOA", "Author A", 29.99));
        books.add(new Book(2, "Microservices", "Author B", 39.99));
    }

    @WebMethod(operationName = "getBookById")
    public Book getBookById(@WebParam(name = "bookId") int bookId) {
        return books.stream().filter(b -> b.getId() == bookId).findFirst().orElse(null);
    }

    @WebMethod(operationName = "getAllBooks")
    public List<Book> getAllBooks() {
        return books;
    }
}