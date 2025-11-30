# 📘 Device API — Error Code Registry

This document defines all standardized error codes used by the **Device API**.  
Error codes exist to ensure predictable and consistent error handling across clients, services, and environments.

---

# 🧱 1. Error Code Structure

Each error code follows the format:

```
DEV-XXX
```

Where:

- `DEV` — Component prefix (Device Service)
- `XXX` — Numeric code identifying the error

---

# 🧩 2. Error Categories

| Category | Range | Description |
|---------|--------|-------------|
| Validation Errors | DEV-100 → DEV-199 | Invalid or missing client input |
| Resource Errors | DEV-200 → DEV-299 | Entity not found / invalid operations |
| Business Rule Errors | DEV-300 → DEV-399 | Violations of domain rules |
| System Errors | DEV-500 → DEV-599 | Internal / unexpected failures |

---

# 🚨 3. Error Codes

## 🔵 **3.1 Validation Errors (4xx)**

### **DEV-100 — Missing Required Field**
```
message: "Missing required field: {fieldName}"
httpStatus: 400 Bad Request
```

### **DEV-101 — Invalid Device State**
```
message: "Invalid device state. Allowed values: AVAILABLE, IN_USE, INACTIVE."
httpStatus: 400 Bad Request
```

### **DEV-102 — Invalid Field Format**
```
message: "Invalid value for field: {fieldName}"
httpStatus: 400 Bad Request
```

---

## 🟠 **3.2 Resource Errors**

### **DEV-200 — Device Not Found**
```
message: "Device with id {id} not found."
httpStatus: 404 Not Found
```

### **DEV-201 — Resource Already Exists**
```
message: "Device with name '{name}' already exists."
httpStatus: 409 Conflict
```

---

## 🔴 **3.3 Business Logic Errors**

### **DEV-300 — State Transition Not Allowed**
```
message: "Device cannot transition from {fromState} to {toState}."
httpStatus: 409 Conflict
```

### **DEV-301 — Device Locked**
```
message: "Device {id} is locked and cannot be modified."
httpStatus: 423 Locked
```

---

## ⚫ **3.4 System Errors**

### **DEV-500 — Internal Server Error**
```
message: "An unexpected error occurred."
httpStatus: 500 Internal Server Error
```

### **DEV-501 — Database Failure**
```
message: "Database operation failed."
httpStatus: 500 Internal Server Error
```

---

# 📌 4. Error Format

All errors follow the standard JSON structure:

```json
{
  "timestamp": "2025-11-27T22:10:58Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid device state. Allowed values: AVAILABLE, IN_USE, INACTIVE.",
  "code": "DEV-101",
  "path": "/api/devices"
}
```

---

# 🛠 5. Adding New Error Codes

When adding a new error:

1. **Create unique code** within correct category
2. **Add definition here**
3. **Add exception class** in `exception/` package
4. **Add handler** in `GlobalExceptionHandler`
5. **Add tests** for the handler

---

# 🎉 6. Versioning

This file is versioned with the project.  
Update this file **whenever new error codes are added or modified**.

---

# 📎 End of API Error Code Registry
