package uz.pdp.masterazimutappdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.masterazimutappdemo.models.Product;
import uz.pdp.masterazimutappdemo.models.User;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 23:01
 */

public interface ProductRepo extends JpaRepository<Product, Long> {

}
