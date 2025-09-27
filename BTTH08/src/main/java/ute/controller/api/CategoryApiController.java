package ute.controller.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import ute.dto.ApiResponse;
import ute.dto.CategoryDTO;
import ute.entity.CategoryEntity;
import ute.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryApiController {
    private final CategoryRepository repo;

    private static CategoryDTO toDTO(CategoryEntity e){
        CategoryDTO d = new CategoryDTO();
        d.setId(e.getCategoryId());
        d.setName(e.getName());
        return d;
    }
    private static void apply(CategoryDTO d, CategoryEntity e){
        e.setName(d.getName());
    }

    // LIST + search + paging
    @GetMapping
    public Page<CategoryDTO> list(
            @RequestParam Optional<String> kw,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<CategoryEntity> p = kw.filter(StringUtils::hasText)
                .map(k -> repo.findByNameContainingIgnoreCase(k, pageable))
                .orElse(repo.findAll(pageable));
        return p.map(CategoryApiController::toDTO);
    }

    // GET by id
    @GetMapping("{id}")
    public ResponseEntity<CategoryDTO> get(@PathVariable Long id){
        return repo.findById(id)
                .map(CategoryApiController::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ApiResponse<CategoryDTO>> create(@Valid @RequestBody CategoryDTO dto){
        if (repo.existsByNameIgnoreCase(dto.getName())){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ApiResponse<>(false, "Category name already exists", null));
        }
        CategoryEntity e = new CategoryEntity();
        apply(dto, e);
        e = repo.save(e);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Created", toDTO(e)));
    }

    // UPDATE
    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<CategoryDTO>> update(@PathVariable Long id,
                                                           @Valid @RequestBody CategoryDTO dto){
        return repo.findById(id)
                .map(e -> {
                    apply(dto, e);
                    repo.save(e);
                    return ResponseEntity.ok(new ApiResponse<>(true, "Updated", toDTO(e)));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ApiResponse<>(false, "Not found", null)));
    }

    // DELETE one
    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id){
        if (!repo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Not found", null));
        }
        repo.deleteById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Deleted", null));
    }

    // DELETE many (body: [1,2,3])
    @DeleteMapping
    public ApiResponse<Void> deleteMany(@RequestBody List<Long> ids){
        repo.deleteAllById(ids);
        return new ApiResponse<>(true, "Deleted " + ids.size() + " item(s)", null);
    }
}
