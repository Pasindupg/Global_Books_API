
package com.globalbooks.catalog.jaxws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.globalbooks.catalog.Book;

@XmlRootElement(name = "getBookByIdResponse", namespace = "http://globalbooks.com/catalog")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getBookByIdResponse", namespace = "http://globalbooks.com/catalog")
public class GetBookByIdResponse {

    @XmlElement(name = "return", namespace = "")
    private Book _return;

    /**
     * 
     * @return
     *     returns Book
     */
    public Book getReturn() {
        return this._return;
    }

    /**
     * 
     * @param _return
     *     the value for the _return property
     */
    public void setReturn(Book _return) {
        this._return = _return;
    }

}
