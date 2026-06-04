Sơ đồ luồng dữ liệu
1.Kiến trúc tổng thể
-Luồng xác thựcClient

│
│ Login(username,password)
▼
AuthController
│
▼
AuthenticationManager
│
▼
UserDetailsService
│
▼
Database(User)

Nếu đúng:
│
├── Generate Access Token
├── Generate Refresh Token
└── Save Refresh Token DB

2.Sequence Diagram — Login cấp cặp Token
*Kịch bản 1
-Đăng nhập

Employee
│
│ POST /api/auth/login
│ username + password
▼
AuthController
│
▼
AuthenticationManager
│
│ verify username/password
▼
Database (User)
│
│ valid
▼
JwtService
│
├── create Access Token
└── create Refresh Token
│
▼
save refresh token
into database
│
▼
Response
│
├── accessToken
└── refreshToken

*Logic
-Step 1: Verify
+username/password
-Step 2 
+Tạo:Access Token
+TTL: 15 phút
+Step 3
-Tạo
+Refresh Token
TTL: 7 ngày
-Step 4
+Lưu DB:refresh_token
3.Sequence Diagram — Refresh Token đổi Access Token
*Kịch bản 2 
-Access token hết hạn 
Client: không cần login lại mà dùng refresh token.
Client
│
│ POST /api/auth/refresh
│ refreshToken
▼
AuthController
│
▼
RefreshTokenService
│
├── token exists?
├── expired?
├── revoked?
▼
Database
│
│ valid
▼
JwtService
│
└── create NEW access token
▼
Response 

-Business Logic
+Kiểm tra: Token tồn tại không .Nếu không thì 401 Unauthorized. Nếu Token hết hạn thì delete khỏi DB.
4.Sequence Diagram — Panic Button (Revoke)
*Kịch bản 3
-Nhân viên nghỉ việc hoặc bị khóa tài khoản
+Admin bấm Revoke
Admin
│
│ POST /api/auth/revoke
│ userId
▼
AuthController
│
▼
RefreshTokenService
│
▼
Database
│
└── update all refresh_token
revoked=true
▼
Success

5.Chiến lược lưu trạng thái Revoke
Thiết kế được chọn
Lưu trong Database

Table:

refresh_tokens

Thêm cột:

revoked

kiểu:

BOOLEAN
Entity
private boolean revoked;

*Alternative Production Design
-Nếu hệ thống 10 triệu user
+Ta dùng Redis blacklist để O(1) lookup revoke.
+Nhưng với bài tập DB approach đủ tốt và dễ giải thích.