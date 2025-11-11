package com.example.LUANVAN_2025.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "nguoi_dung")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NguoiDung {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_nguoi_dung")
    private Long maNguoiDung;

    @Column(name = "ho_ten", nullable = false)
    private String hoTen;

    @Column(name = "sdt", nullable = false)
    private String sdt;

    @Column(name = "email", nullable = false, unique = true) 
    private String email;

    @Column(name = "mat_khau", nullable = false)
    private String matKhau; 

    @Column(name = "dia_chi", nullable = false)
    private String diaChi;

    @Column(name = "vai_tro", nullable = false)
    private String vaiTro; 

    
    @OneToOne(mappedBy = "nguoiDung", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Kho kho;
}
