package isyro_backend.dto.customer;

import isyro_backend.dto.product.ProductName;
import isyro_backend.dto.product.ProductResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerQueryResponse {
    private Long id;
    private String name;
    private String phoneNumber;
    private Date createDate;
    private ProductName product;
}
