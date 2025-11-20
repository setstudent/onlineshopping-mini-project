# 模擬電商購物車小專案（Online Shopping Mini Project）

這是一個以 **Java Swing + MySQL** 實作的模擬電商小專案，  
包含會員登入、商品列表、購物車、結帳與訂單紀錄等功能，  
主要用來練習 **分層架構 + 資料庫操作 + Swing 介面設計**。

---

## 🧩 專案功能

- 會員管理
  - 會員註冊
  - 會員登入 / 登出
- 商品瀏覽
  - 顯示商品列表（名稱、價格、庫存、分類）
  - 點擊後可加入購物車、調整數量
- 購物車
  - 檢視已加入的商品（名稱、單價、數量、小計）
  - 修改數量、移除商品
  - 即時計算總金額
- 訂單與付款
  - 結帳產生訂單與訂單明細
  - 顯示歷史訂單紀錄
  - 付款視窗（模擬付款流程）
- 介面
  - Swing 視窗程式
  - 使用 CardLayout 切換「商品列表 / 購物車 / 訂單紀錄」
  - 右上角顯示登入會員名稱與時鐘

---

## 🏗 系統架構與分層

專案採用簡單的三層架構：

- `model`：資料模型
  - `Member`、`Product`、`Cart`、`Order`、`OrderDetail` 等
- `dao` / `dao.impl`：資料存取層
  - 透過 `DbConnection` 連線 MySQL，執行 CRUD
  - `MemberDaoImpl`、`ProductDaoImpl`、`CartDaoImpl`、`OrderDaoImpl`
- `service` / `service.impl`：商業邏輯
  - `MemberServiceImpl`、`ProductServiceImpl`、`CartServiceImpl`、`OrderServiceImpl`
- `controller`：控制流程與事件
  - `Login`、`AddMember`、`ProductController`、`CartController`、`OrderController` 等
- `view`：Swing 介面
  - `Login` 登入視窗
  - `ShoppingMain` 主畫面（商品列表 / 購物車 / 訂單紀錄）
  - `CartPanel`、`OrderPanel`、`ProductPanel`、`PaymentDialog`、`ReceiptDialog` 等
- `util`
  - `DbConnection`：統一管理 JDBC 連線資訊  
    - 預設連線字串：`jdbc:mysql://localhost:3306/onlineshopping`  
    - 預設帳號：`root` / 密碼：`1234`（可依環境修改）

---

## 🗄 資料庫設計

資料庫名稱：**`onlineshopping`**

專案根目錄提供數個 SQL 檔，可直接匯入 MySQL：

- `onlineshopping_member.sql`：會員資料表與範例資料
- `onlineshopping_product.sql`：商品資料表與範例資料
- `onlineshopping_cart.sql`：購物車相關表格
- `onlineshopping_orders.sql`：訂單主檔
- `onlineshopping_order_detail.sql`：訂單明細

> 建議流程：  
> 1. 在 MySQL 建立 `onlineshopping` 資料庫  
> 2. 依序執行上述 SQL 檔  
> 3. 確認表格與資料已建立

---

## 🚀 執行方式

1. **匯入專案**
   - 使用 Eclipse 或 IntelliJ  
   - 以「一般 Java 專案」匯入 `onlineshopping-mini-project` 資料夾  
2. **設定資料庫連線**
   - 開啟 `util/DbConnection.java`  
   - 依照自己 MySQL 環境修改：
     - URL：`jdbc:mysql://localhost:3306/onlineshopping`
     - USER、PASSWORD
3. **啟動程式**
   - 執行 `controller.Login` 的 `main` 方法
   - 成功登入後會進到 `ShoppingMain` 主畫面
4. **操作說明**
   - 先註冊會員 → 登入
   - 在「商品列表」加入商品到購物車
   - 進入「購物車」調整數量 / 刪除項目 → 按結帳
   - 在「訂單紀錄」查看歷史訂單

---

## ✅ 學習重點

- 使用 JDBC 連線 MySQL，實作基本 CRUD
- Maven 結構 / Eclipse 專案的 `model / dao / service / controller / view` 分層
- Swing 介面設計（CardLayout、多視窗切換、表格與按鈕操作）
- 模擬實際電商流程：會員 → 商品 → 購物車 → 訂單 → 付款
