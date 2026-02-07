package uz.pdp.masterazimutappdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.masterazimutappdemo.models.Document;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 23:04
 */
public interface DocumentRepo extends JpaRepository<Document, Long> {

}
