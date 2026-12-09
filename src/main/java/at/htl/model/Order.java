package at.htl.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ORDERS")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderid;
    private LocalDate orderdate;
    private LocalDate requireddate;
    private LocalDate shippeddate;
    private BigDecimal freight;
    private String shipname;
    private String shipaddress;
    private String shipcity;
    private String shipregion;
    private String shippostalcode;
    private String shipcountry;

    @ManyToOne
    @JoinColumn(name = "CUSTOMERID")
    private Customer customersByCustomerid;

    @ManyToOne
    @JoinColumn(name = "EMPLOYEEID")
    private Employee employeesByEmployeeid;

    @ManyToOne
    @JoinColumn(name = "SHIPVIA")
    private Shipper shippersByShipvia;

    public Integer getOrderid() {
        return orderid;
    }

    public void setOrderid(Integer orderid) {
        this.orderid = orderid;
    }

    public LocalDate getOrderdate() {
        return orderdate;
    }

    public void setOrderdate(LocalDate orderdate) {
        this.orderdate = orderdate;
    }

    public LocalDate getRequireddate() {
        return requireddate;
    }

    public void setRequireddate(LocalDate requireddate) {
        this.requireddate = requireddate;
    }

    public LocalDate getShippeddate() {
        return shippeddate;
    }

    public void setShippeddate(LocalDate shippeddate) {
        this.shippeddate = shippeddate;
    }

    public BigDecimal getFreight() {
        return freight;
    }

    public void setFreight(BigDecimal freight) {
        this.freight = freight;
    }

    public String getShipname() {
        return shipname;
    }

    public void setShipname(String shipname) {
        this.shipname = shipname;
    }

    public String getShipaddress() {
        return shipaddress;
    }

    public void setShipaddress(String shipaddress) {
        this.shipaddress = shipaddress;
    }

    public String getShipcity() {
        return shipcity;
    }

    public void setShipcity(String shipcity) {
        this.shipcity = shipcity;
    }

    public String getShipregion() {
        return shipregion;
    }

    public void setShipregion(String shipregion) {
        this.shipregion = shipregion;
    }

    public String getShippostalcode() {
        return shippostalcode;
    }

    public void setShippostalcode(String shippostalcode) {
        this.shippostalcode = shippostalcode;
    }

    public String getShipcountry() {
        return shipcountry;
    }

    public void setShipcountry(String shipcountry) {
        this.shipcountry = shipcountry;
    }

    public Customer getCustomersByCustomerid() {
        return customersByCustomerid;
    }

    public void setCustomersByCustomerid(Customer customersByCustomerid) {
        this.customersByCustomerid = customersByCustomerid;
    }

    public Employee getEmployeesByEmployeeid() {
        return employeesByEmployeeid;
    }

    public void setEmployeesByEmployeeid(Employee employeesByEmployeeid) {
        this.employeesByEmployeeid = employeesByEmployeeid;
    }

    public Shipper getShippersByShipvia() {
        return shippersByShipvia;
    }

    public void setShippersByShipvia(Shipper shippersByShipvia) {
        this.shippersByShipvia = shippersByShipvia;
    }
}
