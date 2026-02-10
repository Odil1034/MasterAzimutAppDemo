package uz.pdp.masterazimutappdemo.dto.product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.masterazimutappdemo.dto.marker.Request;
import uz.pdp.masterazimutappdemo.entity.Document;
import uz.pdp.masterazimutappdemo.entity.productAndProduction.Size;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductDTO implements Request {

    private String name;
    private Size size;
    private List<Document> images;
    private Double price;
    private Integer countOfCompleted;


}
