package uz.pdp.masterazimutappdemo.mapper;

import uz.pdp.masterazimutappdemo.dto.marker.Request;
import uz.pdp.masterazimutappdemo.dto.marker.Response;
import uz.pdp.masterazimutappdemo.entity.BaseDomain;

public interface GenericMapper<
        E extends BaseDomain,
        R extends Response,
        CR extends Request,
        UP extends Request> extends Mapper {
    R toDTO(E entity);

    E toEntity(R dto);

    E fromCreate(CR dto);

    E fromUpdate(UP dto);
}
