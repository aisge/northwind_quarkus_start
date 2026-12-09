package at.htl.model;

import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

/**
 * Zusammengesetzter Primaerschluessel der Tabelle ORDERDETAILS (ORDERID, PRODUCTID).
 * Diese Klasse ist bereits fertig und muss nicht veraendert werden.
 */
@Embeddable
public class OrderdetailId implements Serializable {

    private Integer orderid;
    private Integer productid;

    public OrderdetailId() {
    }

    public OrderdetailId(Integer orderid, Integer productid) {
        this.orderid = orderid;
        this.productid = productid;
    }

    public Integer getOrderid() {
        return orderid;
    }

    public void setOrderid(Integer orderid) {
        this.orderid = orderid;
    }

    public Integer getProductid() {
        return productid;
    }

    public void setProductid(Integer productid) {
        this.productid = productid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderdetailId other)) return false;
        return Objects.equals(orderid, other.orderid) && Objects.equals(productid, other.productid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderid, productid);
    }
}
