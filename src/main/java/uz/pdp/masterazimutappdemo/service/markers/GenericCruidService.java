package uz.pdp.masterazimutappdemo.service.markers;

import jakarta.validation.constraints.NotNull;
import uz.pdp.masterazimutappdemo.dto.Response;
import uz.pdp.masterazimutappdemo.dto.marker.Request;
import uz.pdp.masterazimutappdemo.entity.BaseDomain;

import java.io.Serializable;

/**
 * @author Baxriddinov Odiljon
 * @since 31/08/2025 20:36
 */
public interface GenericCruidService<
        ID extends Serializable,
        E extends BaseDomain,
        R extends uz.pdp.masterazimutappdemo.dto.marker.Response,
        CR extends Request,
        UP extends Request>
        extends GenericQueryService<ID, E, R>, GenericService {

    Response<R> create(@NotNull CR dto);

    Response<R> update(@NotNull UP dto);

    Response<Boolean> delete(@NotNull ID id);
}
