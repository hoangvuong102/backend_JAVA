package com.example.LUANVAN_2025.service;

import java.util.ArrayList;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.LUANVAN_2025.model.NguoiDung;
import com.example.LUANVAN_2025.repository.NguoiDungRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    private final NguoiDungRepository nguoiDungRepository;

    public UserDetailsServiceImpl(NguoiDungRepository nguoiDungRepository) {
        this.nguoiDungRepository = nguoiDungRepository;
    }

    /**
     * Tải thông tin người dùng bằng Email (được sử dụng làm username)
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        NguoiDung nguoiDung = nguoiDungRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng với email: " + email));

        // Trả về đối tượng UserDetails của Spring Security
        // Lưu ý: Password phải là mật khẩu đã mã hóa (hashed)
        return new org.springframework.security.core.userdetails.User(
                nguoiDung.getEmail(),
                nguoiDung.getMatKhau(),
                new ArrayList<>() // Danh sách quyền (Roles/Authorities)
        );
    }
}
