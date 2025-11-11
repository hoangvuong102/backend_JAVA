package com.example.LUANVAN_2025.service;

import com.example.LUANVAN_2025.DAO.LoginRequest;
import com.example.LUANVAN_2025.DAO.RegisterRequest;
import com.example.LUANVAN_2025.model.Kho;
import com.example.LUANVAN_2025.model.NguoiDung;
import com.example.LUANVAN_2025.repository.NguoiDungRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication; 
import org.springframework.context.annotation.Lazy;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {

    private final NguoiDungRepository nguoiDungRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(NguoiDungRepository nguoiDungRepository, PasswordEncoder passwordEncoder,
            @Lazy AuthenticationManager authenticationManager, JwtService jwtService) {
        this.nguoiDungRepository = nguoiDungRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager; // KHỞI TẠO
        this.jwtService = jwtService; // KHỞI TẠO
    }

    @Transactional
    public NguoiDung register(RegisterRequest request) {

        if (nguoiDungRepository.existsByEmail(request.getEmail())) {
            throw new IllegalStateException("Email đã được đăng ký!");
        }

        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setHoTen(request.getHoTen());
        nguoiDung.setSdt(request.getSdt());
        nguoiDung.setEmail(request.getEmail());

        nguoiDung.setMatKhau(passwordEncoder.encode(request.getMatKhau()));

        nguoiDung.setDiaChi(request.getDiaChi());
        nguoiDung.setVaiTro(request.getVaiTro() != null ? request.getVaiTro() : "USER");

        Kho khoMoi = new Kho();
        khoMoi.setGiaNhapKho(0.0);
        khoMoi.setSoLuong(0);
        khoMoi.setNgayNhapKho(LocalDateTime.now());

        khoMoi.setNguoiDung(nguoiDung);
        nguoiDung.setKho(khoMoi);

        return nguoiDungRepository.save(nguoiDung);
    }

    public Optional<NguoiDung> findByEmail(String email) {
        return nguoiDungRepository.findByEmail(email);
    }

    public String login(LoginRequest request) {
        // 1. Xác thực người dùng bằng email và mật khẩu
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getMatKhau()
            )
        );
        
        // 2. Lấy thông tin UserDetails từ đối tượng Authentication
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        
        // 3. Tạo JWT Token
        return jwtService.generateToken(userDetails);
    }
}