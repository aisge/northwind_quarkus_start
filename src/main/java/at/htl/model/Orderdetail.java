package at.htl.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "ORDERDETAILS")
public class Orderdetail {

    // zusammengesetzter Primaerschluessel (ORDERID, PRODUCTID) - siehe OrderdetailId
    @EmbeddedId
    private OrderdetailId id = new OrderdetailId();

    private BigDecimal unitprice;
    private Integer quantity;
    private BigDecimal discount;

    @MapsId("orderid")      // Attribut "orderid" der OrderdetailId wird aus dieser Beziehung befuellt
    @ManyToOne
    @JoinColumn(name = "ORDERID")
    private Order ordersByOrderid;

    @MapsId("productid")    // Attribut "productid" der OrderdetailId wird aus dieser Beziehung befuellt
    @ManyToOne
    @JoinColumn(name = "PRODUCTID")
    private Product productsByProductid;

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

    public Order getOrdersByOrderid() {
        return ordersByOrderid;
    }

    public void setOrdersByOrderid(Order ordersByOrderid) {
        this.ordersByOrderid = ordersByOrderid;
    }

    public Product getProductsByProductid() {
        return productsByProductid;
    }

    public void setProductsByProductid(Product productsByProductid) {
        this.productsByProductid = productsByProductid;
    }
}
