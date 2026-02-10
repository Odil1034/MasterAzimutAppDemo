package uz.pdp.masterazimutappdemo.service.markers;

import jakarta.validation.constraints.NotNull;
import uz.pdp.masterazimutappdemo.dto.Response;
import uz.pdp.masterazimutappdemo.entity.BaseDomain;

import java.io.Serializable;
import java.util.List;

/**
 * @author Baxriddinov Odiljon
 * @since 31/08/2025 20:39
 */
public interface GenericQueryService<
        ID extends Serializable,
        E extends BaseDomain,
        R extends uz.pdp.masterazimutappdemo.dto.marker.Response>
        extends GenericService {

    Response<R> find(@NotNull ID id);

    Response<List<R>> findAll();
}
