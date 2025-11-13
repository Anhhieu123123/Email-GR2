INSERT INTO t2404e.products (name, description, price) VALUES
  ('Sản phẩm A', 'Mô tả sản phẩm A', 1500000),
  ('Sản phẩm B', 'Mô tả sản phẩm B', 2500000),
  ('Sản phẩm C', 'Mô tả sản phẩm C', 3500000);

INSERT INTO t2404e.email_templates (name, subject, message, is_active, created_at)
VALUES
  ('Khuyến mãi tháng 11', 'Ưu đãi đặc biệt tháng 11', 'Anstay xin gửi tới anh/chị chương trình ưu đãi tháng 11 với nhiều sản phẩm hấp dẫn.', true, NOW()),
  ('Cảm ơn đã đặt phòng', 'Cảm ơn anh/chị đã lựa chọn dịch vụ của chúng tôi', 'Anstay chân thành cảm ơn anh/chị đã tin tưởng và sử dụng dịch vụ.', true, NOW());
