package uz.pdp.masterazimutappdemo.models;

/**
 * @author Baxriddinov Odiljon
 * @since 07/02/2026 20:28
 */
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Measure {

    private Float height;
    private Float width;
    private Float length;
}
