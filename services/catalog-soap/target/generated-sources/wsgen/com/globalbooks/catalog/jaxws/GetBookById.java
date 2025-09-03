
package com.globalbooks.catalog.jaxws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "getBookById", namespace = "http://globalbooks.com/catalog")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getBookById", namespace = "http://globalbooks.com/catalog")
public class GetBookById {

    @XmlElement(name = "bookId", namespace = "")
    private int bookId;

    /**
     * 
     * @return
     *     returns int
     */
    public int getBookId() {
        return this.bookId;
    }

    /**
     * 
     * @param bookId
     *     the value for the bookId property
     */
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

}
