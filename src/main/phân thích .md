Tính năng 1: Lọc theo category + status

Input

category: String

Output

List<Product>

Giải pháp

Dùng Method Query:
List<Product> findByCategoryAndStatusTrue(String category);



Tính năng 2: Paging + Sort giá giảm dần

Input

page: int
size: int

Output

Page<Product>

Giải pháp

Dùng @Query + Pageable




Tính năng 3: Projection (API Mobile)

Input

Không đặc biệt

Output

List<ProductView>

DTO dạng interface

public interface ProductView {
String getProductName();
Double getPrice();
}



Tính năng 4: Dynamic Search (Specification)

Input

keyword (optional)
minPrice (optional)
maxPrice (optional)

Output

List<Product>




Flow xử lý (mô tả)

Nhận request
Validate:
page >= 0
min <= max
Build query (Specification hoặc Pageable)
Gọi Repository
Trả response