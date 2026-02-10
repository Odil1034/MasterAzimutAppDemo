package uz.pdp.masterazimutappdemo.service.markers;

import lombok.RequiredArgsConstructor;
import uz.pdp.masterazimutappdemo.mapper.Mapper;
import uz.pdp.masterazimutappdemo.repository.Repository;

/**
 * @author Baxriddinov Odiljon
 * @since 31/08/2025 20:57
 */

@RequiredArgsConstructor
public abstract class AbstractService<R extends Repository, M extends Mapper> {
    protected final R repository;
    protected final M mapper;
}
