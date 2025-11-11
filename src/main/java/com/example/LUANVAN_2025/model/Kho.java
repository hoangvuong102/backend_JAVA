package com.example.LUANVAN_2025.model;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "kho")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Kho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ma_kho")
    private Long maKho;

    @Column(name = "ngay_nhap_kho", nullable = false)
    private LocalDateTime ngayNhapKho;

    @Column(name = "gia_nhap_kho", nullable = false)
    private Double giaNhapKho;

    @Column(name = "so_luong", nullable = false)
    private Integer soLuong;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ma_nguoi_dung", referencedColumnName = "ma_nguoi_dung")
    @JsonIgnore
    private NguoiDung nguoiDung;
}
