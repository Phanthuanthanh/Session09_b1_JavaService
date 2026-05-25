package com.example.b1.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {

    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {
            if (code == null || code.isEmpty()) {
                throw new IllegalArgumentException("Mã giảm giá không hợp lệ");
            }
            logger.info("Thành công! Đã áp dụng mã {} cho user {}", code, userId);
        } catch (Exception e) {
            logger.error("Lỗi rồi! Xảy ra ngoại lệ khi áp mã {} cho user {}. Chi tiết: ", code, userId, e);
        }
    }
}