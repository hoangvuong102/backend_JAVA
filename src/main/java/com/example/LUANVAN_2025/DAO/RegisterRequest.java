package com.example.LUANVAN_2025.DAO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    private String hoTen;
    private String sdt;
    private String email;
    private String matKhau;
    private String diaChi;
    private String vaiTro;
}
