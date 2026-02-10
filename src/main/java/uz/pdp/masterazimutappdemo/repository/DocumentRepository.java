package uz.pdp.masterazimutappdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.masterazimutappdemo.entity.Document;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 23:04
 */
public interface DocumentRepository extends JpaRepository<Document, Long>, Repository {

}
