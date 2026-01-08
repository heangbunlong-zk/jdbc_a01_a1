import co.istad.jdbc.Util.InputUtil;
import co.istad.jdbc.Util.ViewUtil;
import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.model.Product;
import co.istad.jdbc.service.ProductService;
import co.istad.jdbc.service.ProductServiceImpl;

import java.math.BigDecimal;
import java.util.List;

public class JDBCProgram {
    public static void main(String[] args)  {

        DbConfig.init();
        ProductService productService = new ProductServiceImpl();

        do{
            ViewUtil.printMenu();

            int option = InputUtil.getInteger("Enter menu:");
            switch (option) {
                case 0 -> System.exit(0);
                case 1 -> {
                    try {
                        List<Product> productList =productService.findALL();
                        ViewUtil.printProductList(productList);
                    }catch (RuntimeException e) {
                        ViewUtil.printHeader(e.getMessage());
                    }
                }
                case 2 -> System.out.println(" search");
                case 3 -> {
                    String code = InputUtil.getText("enter code");
                    String name = InputUtil.getText("Enter name:");
                    BigDecimal price = InputUtil.getMoney("Enter price:");
                    Integer qty = InputUtil.getInteger(" Enter qty");


                    Product product = new Product(code, name, price, qty, true );
                    try {
                        productService.save(product);
                        ViewUtil.printHeader(" Product saved successfully...");

                    }catch (RuntimeException e) {
                        ViewUtil.printHeader(e.getMessage());
                    }

                }
                case 4 -> {
                    ViewUtil.printHeader("Update product by code");
                    String code = InputUtil.getText("Enter code: ");
                    String name = InputUtil.getText("Enter name: ");
                    BigDecimal price = InputUtil.getMoney("Enter price: ");
                    Integer qty = InputUtil.getInteger("Enter qty: ");

                    Product product = new Product();
                    product.setName(name);
                    product.setPrice(price);
                    product.setQty(qty);
                    try {
                        productService.updateByCode(code, product);
                        ViewUtil.printHeader("Product updated successfully..!");
                    } catch (RuntimeException e) {
                        ViewUtil.printHeader(e.getMessage());
                    }

                }

                case 5 -> {
                    try {
                        // 1. Get ID from user
                        Integer idToDelete = InputUtil.getInteger("Enter Product ID to delete: ");

                        // 2. Call service to delete
                        productService.deleteById(idToDelete);

                        // 3. Show success
                        ViewUtil.printHeader("Product deleted successfully!");
                    } catch (RuntimeException e) {
                        // Show error if ID doesn't exist or SQL fails
                        ViewUtil.printHeader(e.getMessage());
                    }
                }
                default -> System.out.println("Invalid menu...!");

            }
        }while (true);





    }
}
