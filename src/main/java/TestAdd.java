import com.ecommerce.dao.*;
import com.ecommerce.model.*;

public class TestAdd {
    public static void main(String[] args) {
        try {
            ProductDAO dao = new ProductDAOImpl();
            PhysicalProduct p = new PhysicalProduct(0, "Test", 10.0, "TestCat", "path", 10.0, 5, 2.0, 1.0);
            dao.addProduct(p);
            System.out.println("Success");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
