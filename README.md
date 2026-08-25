# BÀI 4: GIÁM SÁT CHI PHÍ & PHÂN TÍCH LATENCY VỚI LANGFUSE

## 📌 1. Phương Pháp Tính Chi Phí Token & Cấu Hình Custom Model Prices

### Công thức tính tổng chi phí (Total Cost USD):
$$\text{Total Cost} = \left(\frac{\text{Input Tokens}}{1000} \times \text{Price}_{\text{input}}\right) + \left(\frac{\text{Output Tokens}}{1000} \times \text{Price}_{\text{output}}\right)$$

### Hướng dẫn thiết lập bảng giá Custom Model trên Langfuse UI:
1. Đăng nhập Langfuse UI ➔ Truy cập **Settings** ➔ **Model Prices**.
2. Thêm mới Custom Model Name (ví dụ: `ollama-llama3-local`).
3. Khai báo đơn giá:
   - **Input Price**: `$0.00015 / 1k tokens`
   - **Output Price**: `$0.00060 / 1k tokens`
4. Langfuse sẽ tự động tính toán tổng chi phí (Calculated Cost) dựa trên số lượng Token được gửi lên qua SDK.

---

## 📌 2. Phân Tích Điểm Nghẽn Độ Trễ (Latency Bottleneck Analysis)

### Sơ đồ phân rã thời gian phản hồi Trace Latency Breakdown:
```
Total Latency (1970ms)
│
├── Vector Store Search (120ms - 6.1%) ──► [Hạ tầng Supabase pgvector hoạt động nhanh]
│
└── LLM Generation Time (1850ms - 93.9%) ──► [ĐIỂM NGHẼN CHÍNH: LLM sinh câu trả lời chậm]
```

### Phương pháp khắc phục:
- **Nghẽn tại DB (DB_VECTOR_SEARCH)**: Thêm chỉ mục HNSW/IVFFlat trong pgvector, giảm Top K từ 10 xuống 3.
- **Nghẽn tại LLM (LLM_GENERATION)**: Chuyển sang mô hình có tốc độ sinh Token nhanh hơn (GPT-4o-mini / Streaming Response SSE).
