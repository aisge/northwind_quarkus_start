package at.htl.repository;

import at.htl.dto.RegionShipper;
import at.htl.dto.RevenuePerCategory;
import at.htl.dto.RevenuePerYear;
import at.htl.model.Employee;
import at.htl.model.Product;
import at.htl.model.Supplier;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import java.util.List;

@ApplicationScoped
public class ReportRepository {

    @Inject
    EntityManager em;

    public List<RevenuePerYear> revenuePerYear() {
        return em.createQuery("""
                        select new at.htl.dto.RevenuePerYear(year(o.orderdate),
                               sum(od.unitprice * od.quantity * (1 - od.discount)))
                        from Orderdetail od join od.ordersByOrderid o
                        group by year(o.orderdate)
                        order by year(o.orderdate)
                        """, RevenuePerYear.class)
                .getResultList();
    }

    public List<Product> reorderProducts() {
        return em.createQuery("""
                        select p from Product p
                        where p.discontinued = 0
                          and p.reorderlevel > 0
                          and p.unitsinstock + p.unitsonorder < p.reorderlevel
                        order by p.productid
                        """, Product.class)
                .getResultList();
    }

    public List<Supplier> suppliersForCategory(String categoryname) {
        return em.createQuery("""
                        select s from Supplier s
                        where exists (select p from Product p
                                      where p.suppliersBySupplierid = s
                                        and p.categoriesByCategoryid.categoryname = :name)
                        order by s.supplierid
                        """, Supplier.class)
                .setParameter("name", categoryname)
                .getResultList();
    }

    public Employee employeeMaxOrders() {
        return em.createQuery("""
                        select o.employeesByEmployeeid from Order o
                        group by o.employeesByEmployeeid
                        order by count(o) desc
                        """, Employee.class)
                .setMaxResults(1)
                .getSingleResult();
    }

    public List<RevenuePerCategory> revenuePerCategory() {
        return em.createQuery("""
                        select new at.htl.dto.RevenuePerCategory(c.categoryname,
                               coalesce(sum(od.unitprice * od.quantity), 0))
                        from Category c
                          left join Product p on p.categoriesByCategoryid = c
                          left join Orderdetail od on od.productsByProductid = p
                        group by c.categoryname
                        order by coalesce(sum(od.unitprice * od.quantity), 0) desc
                        """, RevenuePerCategory.class)
                .getResultList();
    }

    public List<RegionShipper> topShipperPerRegion() {
        // Region einer Bestellung = Region der Gebiete des bearbeitenden Mitarbeiters
        return em.createQuery("""
                        select new at.htl.dto.RegionShipper(r.regiondescription, s.companyname, count(distinct o))
                        from Order o
                          join o.shippersByShipvia s
                          join o.employeesByEmployeeid e
                          join e.territories t
                          join t.regionByRegionid r
                        group by r.regiondescription, s.companyname
                        having count(distinct o) >= all (
                            select count(distinct o2)
                            from Order o2
                              join o2.employeesByEmployeeid e2
                              join e2.territories t2
                              join t2.regionByRegionid r2
                            where r2.regiondescription = r.regiondescription
                            group by o2.shippersByShipvia)
                        order by count(distinct o)
                        """, RegionShipper.class)
                .getResultList();
    }
}
