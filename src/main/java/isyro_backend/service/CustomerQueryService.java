package isyro_backend.service;


import isyro_backend.dto.customer.CustomerQueryRequest;
import isyro_backend.dto.customer.CustomerQueryResponse;
import isyro_backend.dto.PageResponse;
import isyro_backend.entity.CustomerQuery;
import isyro_backend.entity.Product;
import isyro_backend.exceptions.ProductNotFoundException;
import isyro_backend.mapper.CustomerQueryMapper;
import isyro_backend.repository.CutomerQueryRepository;
import isyro_backend.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CustomerQueryService {
    private final CutomerQueryRepository customerQueryRepository;
    private final ProductRepository productRepository;
    private final CustomerQueryMapper customerQueryMapper;

    @Transactional
    public CustomerQueryResponse productRequest(CustomerQueryRequest request) {
        Product product = productRepository.findById(request.getProduct())
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id " + request.getProduct()));

        CustomerQuery customerQuery = customerQueryMapper.toCustomerQuery(request);
        customerQuery.setProduct(product);
        CustomerQuery savedQuery = customerQueryRepository.save(customerQuery);
        return customerQueryMapper.toCustomerQueryResponse(savedQuery);
    }

    @Transactional(readOnly = true)
    public PageResponse<CustomerQueryResponse> getProductRequests(long businessId, int page, int size) {
        if (page < 0 || size < 1 || size > 300) {
            throw new IllegalArgumentException("Page must be non-negative and size must be between 1 and 300");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createDate"));
        Page<CustomerQueryResponse> result = customerQueryRepository.findAllByProduct_Business_Id(businessId, pageable)
                .map(customerQueryMapper::toCustomerQueryResponse);
        return new PageResponse<>(
                result.getContent(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isFirst(),
                result.isLast()
        );
    }

}
