
package com.globalbooks.catalog.jaxws;

import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.globalbooks.catalog.Book;

@XmlRootElement(name = "getAllBooksResponse", namespace = "http://globalbooks.com/catalog")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getAllBooksResponse", namespace = "http://globalbooks.com/catalog")
public class GetAllBooksResponse {

    @XmlElement(name = "return", namespace = "")
    private List<Book> _return;

    /**
     * 
     * @return
     *     returns List<Book>
     */
    public List<Book> getReturn() {
        return this._return;
    }

    /**
     * 
     * @param _return
     *     the value for the _return property
     */
    public void setReturn(List<Book> _return) {
        this._return = _return;
    }

}
