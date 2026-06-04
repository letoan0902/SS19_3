# Phân tích Refresh Token

RefreshTokenService hiện cần chịu trách nhiệm tạo refresh token, gắn token với người dùng và xử lý thu hồi token khi đăng xuất. RefreshTokenRepository cần cung cấp các truy vấn xóa token theo từng phiên, theo toàn bộ người dùng và theo thời gian hết hạn.

Cơ chế chỉ xóa một refresh token cụ thể khi logout chưa đủ linh hoạt cho hệ thống có nhiều thiết bị. Nếu người dùng đăng nhập ở nhiều nơi, việc đăng xuất một thiết bị chỉ làm mất phiên hiện tại, còn các phiên khác vẫn tiếp tục hoạt động. Điều này phù hợp khi người dùng chỉ muốn thoát một thiết bị, nhưng chưa giải quyết được trường hợp cần khóa toàn bộ phiên để giảm rủi ro bảo mật.

Hạn chế chính của hệ thống cũ là refresh token chưa được định danh theo thiết bị, chưa có API đăng xuất toàn bộ thiết bị và chưa có cơ chế dọn token hết hạn. Vì thiếu deviceId, hệ thống khó xác định token nào thuộc đúng phiên cần thu hồi. Vì thiếu xóa theo userId, người dùng không thể chủ động vô hiệu hóa toàn bộ phiên. Vì thiếu dọn dẹp token hết hạn, cơ sở dữ liệu sẽ tích tụ dữ liệu không còn giá trị.

Phương án cải tiến là thêm deviceId vào RefreshToken để mỗi token gắn với một thiết bị hoặc phiên cụ thể. Khi tạo refresh token, service nhận deviceId từ client hoặc tự sinh UUID nếu client không gửi. Endpoint /api/auth/logout nhận userId và deviceId để xóa token của phiên hiện tại. Endpoint /api/auth/logoutAllDevices nhận userId để xóa toàn bộ refresh token của người dùng. RefreshTokenService bổ sung removeExpiredRefreshTokens để xóa các token có expiryDate nhỏ hơn thời điểm hiện tại, sau này có thể được gọi bởi một tác vụ định kỳ.
