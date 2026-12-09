package at.htl.model;

import jakarta.persistence.EmbeddedId;

import java.math.BigDecimal;

public class Orderdetail {

    // zusammengesetzter Primaerschluessel (ORDERID, PRODUCTID) - siehe OrderdetailId
    @EmbeddedId
    private OrderdetailId id = new OrderdetailId();

    private BigDecimal unitprice;
    private Integer quantity;
    private BigDecimal discount;

    public OrderdetailId getId() {
        return id;
    }

    public void setId(OrderdetailId id) {
        this.id = id;
    }

    public BigDecimal getUnitprice() {
        return unitprice;
    }

    public void setUnitprice(BigDecimal unitprice) {
        this.unitprice = unitprice;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }
}
