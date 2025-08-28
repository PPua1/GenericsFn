import java.util.List;
import java.util.stream.Collectors;

public class ProductAnalytics {
    private List<Product> productCatalog;

    public ProductAnalytics(List<Product> productCatalog) {
        this.productCatalog = productCatalog;
    }

    public List<Product> findProductsByCategory(String category) {
        List<Product> results = productCatalog.stream()
        .filter(p -> p.category()
        .equalsIgnoreCase(category))
        .collect(Collectors.toList());
        return results;

    }

    public List<String> getProductNamesWithPriceLessThan(double maxPrice) {
        List<String> results = productCatalog.stream()
        .filter(p -> p.price() < maxPrice)
        .map(p -> p.name())
        .collect(Collectors.toList());
        return results;
    }

    public double calculateTotalStockValueForCategory(String category){
        // double totalValue = productCatalog.stream().mapToDouble(p -> p.price() * p.stock()).sum();
        double totalValue = productCatalog.stream()
        .filter(p -> p.category()
        .equalsIgnoreCase(category))
        .mapToDouble(p -> p.price() * p.stock())
        .sum();
        return totalValue;
    }

    public boolean hasProductOutOfStock(){
        return productCatalog.stream().filter(p -> p.stock() == 0).anyMatch(p -> p.stock() == 0);
    }
    //productCatalog.stream().filter(p -> p.stock() == 0).count()>0;
}
