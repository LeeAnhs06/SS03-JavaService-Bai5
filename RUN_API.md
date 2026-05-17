# 📚 Library Book Management System API

## Chạy ứng dụng

### 1. Build dự án
```bash
./gradlew clean build
```

### 2. Chạy ứng dụng
```bash
./gradlew bootRun
```

Ứng dụng sẽ chạy tại: `http://localhost:8080`

## Các Endpoint

### 1. Get All Books
```
GET /api/books
```
**Response:** Status 200 - Danh sách tất cả sách

### 2. Get Book by ID
```
GET /api/books/{id}
```
**Example:** `GET /api/books/1`  
**Response:** Status 200 - Chi tiết sách  
**Error:** Status 404 - Sách không tìm thấy

### 3. Add New Book
```
POST /api/books
Content-Type: application/json

{
  "title": "Book Title",
  "author": "Author Name",
  "year": 2024,
  "available": true
}
```
**Response:** Status 201 - Sách được tạo  
**Error:** Status 400 - Dữ liệu không hợp lệ  
**Error:** Status 409 - Sách đã tồn tại

### 4. Update Book (Full Update - PUT)
```
PUT /api/books/{id}
Content-Type: application/json

{
  "title": "New Title",
  "author": "New Author",
  "year": 2024,
  "available": true
}
```
**Response:** Status 200 - Cập nhật thành công

### 5. Partial Update Book (PATCH)
```
PATCH /api/books/{id}
Content-Type: application/json

{
  "available": false
}
```
**Response:** Status 200 - Cập nhật thành công

### 6. Delete Book
```
DELETE /api/books/{id}
```
**Response:** Status 204 - Xóa thành công  
**Error:** Status 404 - Sách không tìm thấy

### 7. Search Books by Author
```
GET /api/books/search?author=J.R.R. Tolkien
```
**Response:** Status 200 - Danh sách sách của tác giả  
**Empty result:** Status 200 - Mảng rỗng []

## Test với Postman

### Example 1: Thêm sách mới
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Harry Potter",
    "author": "J.K. Rowling",
    "year": 1997,
    "available": true
  }'
```
**Response (201 Created):**
```json
{
  "status": "success",
  "message": "Book added successfully",
  "data": {
    "id": 6,
    "title": "Harry Potter",
    "author": "J.K. Rowling",
    "year": 1997,
    "available": true
  }
}
```

### Example 2: Tìm sách theo tác giả (không có kết quả)
```bash
curl -X GET "http://localhost:8080/api/books/search?author=Stephen King"
```
**Response (200 OK):**
```json
{
  "status": "success",
  "message": "No books found for the specified author",
  "data": []
}
```

## Sample Books (tự động thêm vào)

1. The Lord of the Rings - J.R.R. Tolkien (1954)
2. The Hobbit - J.R.R. Tolkien (1937)
3. Harry Potter and the Philosopher's Stone - J.K. Rowling (1997)
4. 1984 - George Orwell (1949)
5. Pride and Prejudice - Jane Austen (1813)

## Database

- **Type:** H2 (In-memory)
- **Console:** http://localhost:8080/h2-console
- **JDBC URL:** jdbc:h2:mem:testdb
- **Username:** sa
- **Password:** (trống)

## File cấu hình

- `application.properties` - Cấu hình Spring Boot
- `BookController.java` - REST API endpoints
- `BookService.java` - Business logic
- `BookRepository.java` - Database access
- `DataInitializer.java` - Load sample data
- `GlobalExceptionHandler.java` - Exception handling

## API Response Format

### Success Response
```json
{
  "status": "success",
  "message": "Operation description",
  "data": {...}
}
```

### Error Response
```json
{
  "status": "error",
  "message": "Error description",
  "data": null
}
```

## HTTP Status Codes

- **200 OK** - Thành công
- **201 Created** - Tạo mới thành công
- **204 No Content** - Xóa thành công
- **400 Bad Request** - Dữ liệu không hợp lệ
- **404 Not Found** - Không tìm thấy
- **409 Conflict** - Xung đột (trùng dữ liệu)
- **500 Internal Server Error** - Lỗi server

## Yêu cầu

- Java 17+
- Spring Boot 4.0.6
- Gradle

## Phát triển thêm

Các tính năng có thể thêm:
- Authentication (JWT)
- Pagination
- Filtering & Sorting
- Caching
- Rate Limiting
- API Versioning

