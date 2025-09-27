package ute.controller.api;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ute.dto.ApiResponse;
import ute.entity.CategoryEntity;
import ute.entity.ProductEntity;
import ute.repository.CategoryRepository;
import ute.repository.ProductRepository;

import java.math.BigDecimal;
import java.nio.file.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductApiController {
	private final ProductRepository productRepo;
	private final CategoryRepository categoryRepo;

	private String saveFile(MultipartFile file) {
		if (file == null || file.isEmpty())
			return null;
		try {
			Files.createDirectories(Path.of("uploads"));
			String filename = System.currentTimeMillis() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
			Path dest = Path.of("uploads").resolve(filename);
			file.transferTo(dest.toFile());
			return "/uploads/" + filename; // URL để FE hiển thị
		} catch (Exception e) {
			throw new RuntimeException("Upload error: " + e.getMessage(), e);
		}
	}

	// LIST + search + paging
	@GetMapping
	public Page<ProductEntity> list(@RequestParam Optional<String> kw, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by("productId").descending());
		return kw.filter(org.springframework.util.StringUtils::hasText)
				.map(k -> productRepo.findByNameContainingIgnoreCase(k, pageable))
				.orElse(productRepo.findAll(pageable));
	}

	// GET by id
	@GetMapping("{id}")
	public ResponseEntity<ProductEntity> get(@PathVariable Long id) {
		return productRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// CREATE (multipart)
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ApiResponse<ProductEntity>> create(@RequestParam String name,
			@RequestParam BigDecimal unitPrice, @RequestParam(defaultValue = "0") Integer quantity,
			@RequestParam Long categoryId, @RequestParam(required = false) MultipartFile image) {

		CategoryEntity cate = categoryRepo.findById(categoryId).orElse(null);
		if (cate == null)
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Category not found", null));

		ProductEntity p = new ProductEntity();
		p.setName(name);
		p.setUnitPrice(unitPrice);
		p.setQuantity(quantity);
		p.setCategory(cate);

		String url = saveFile(image);
		p.setImage(url);

		p = productRepo.save(p);
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Created", p));
	}

	// UPDATE (multipart)
	@PutMapping(value = "{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> update(
	        @PathVariable Long id,
	        @RequestParam String name,
	        @RequestParam BigDecimal unitPrice,
	        @RequestParam(defaultValue = "0") Integer quantity,
	        @RequestParam Long categoryId,
	        @RequestParam(required = false) MultipartFile image) {

	    return productRepo.findById(id).map(p -> {
	        CategoryEntity cate = categoryRepo.findById(categoryId).orElse(null);
	        if (cate == null) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                    .body(new ApiResponse<>(false, "Category not found", null));
	        }

	        p.setName(name);
	        p.setUnitPrice(unitPrice);
	        p.setQuantity(quantity);
	        p.setCategory(cate);

	        if (image != null && !image.isEmpty()) {
	            String url = saveFile(image);
	            p.setImage(url);
	        }
	        productRepo.save(p);

	        return ResponseEntity.ok(new ApiResponse<>(true, "Updated", p));
	    }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
	            .body(new ApiResponse<>(false, "Not found", null)));
	}

	@DeleteMapping("{id}")
	public ApiResponse<Void> delete(@PathVariable Long id) {
		productRepo.deleteById(id);
		return new ApiResponse<>(true, "Deleted", null);
	}
}
