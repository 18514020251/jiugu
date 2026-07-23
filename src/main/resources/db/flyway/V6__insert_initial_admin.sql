-- 初始管理员账号 admin / 密码 admin123
-- BCrypt 重新生成，标准 60 字符
INSERT IGNORE INTO sys_admin (username, password_hash, nickname, status) VALUES
('admin', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', '超级管理员', 1);