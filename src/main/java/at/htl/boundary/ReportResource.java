package at.htl.boundary;

import at.htl.dto.RegionShipper;
import at.htl.dto.RevenuePerCategory;
import at.htl.dto.RevenuePerYear;
import at.htl.model.Employee;
import at.htl.model.Product;
import at.htl.model.Supplier;
import at.htl.repository.ReportRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/api/report")
@Produces(MediaType.APPLICATION_JSON)
public class ReportResource {

    @Inject
    ReportRepository reportRepository;

    @GET
    @Path("revenue_per_year")
    public List<RevenuePerYear> revenuePerYear() {
        return reportRepository.revenuePerYear();
    }

    @GET
    @Path("reorder_products")
    public List<Product> reorderProducts() {
        return reportRepository.reorderProducts();
    }

    @GET
    @Path("suppliers_for_category/{categoryname}")
    public List<Supplier> suppliersForCategory(@PathParam("categoryname") String categoryname) {
        return reportRepository.suppliersForCategory(categoryname);
    }

    @GET
    @Path("employee_max_orders")
    public Employee employeeMaxOrders() {
        return reportRepository.employeeMaxOrders();
    }

    @GET
    @Path("revenue_per_category")
    public List<RevenuePerCategory> revenuePerCategory() {
        return reportRepository.revenuePerCategory();
    }

    @GET
    @Path("top_shipper_per_region")
    public List<RegionShipper> topShipperPerRegion() {
        return reportRepository.topShipperPerRegion();
    }
}
