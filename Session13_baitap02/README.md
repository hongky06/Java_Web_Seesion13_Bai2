# Phần 1 – Phân tích Entity Medicine

## Vì sao Hibernate bắt buộc phải có @Id?

Hibernate yêu cầu mỗi Entity phải có một khóa chính (@Id) vì:

- Dùng để định danh duy nhất mỗi bản ghi trong bảng
- Quản lý trạng thái object (insert, update, delete)
- Mapping giữa object Java và row trong database

Nếu không có @Id:
→ Hibernate không biết phân biệt các bản ghi → báo lỗi: "No identifier specified for entity"

---

## Cách đổi tên bảng khác với tên class

Sử dụng annotation:

```java
@Table(name = "medicines")