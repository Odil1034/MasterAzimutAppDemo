package uz.pdp.masterazimutappdemo.service;

import uz.pdp.masterazimutappdemo.dto.product.CreateProductDTO;
import uz.pdp.masterazimutappdemo.dto.product.ProductResponseDTO;
import uz.pdp.masterazimutappdemo.dto.product.UpdateProductDTO;
import uz.pdp.masterazimutappdemo.entity.productAndProduction.Product;
import uz.pdp.masterazimutappdemo.service.markers.GenericCruidService;

public interface ProductService
        extends GenericCruidService<Long, Product, ProductResponseDTO, CreateProductDTO, UpdateProductDTO> {
}
