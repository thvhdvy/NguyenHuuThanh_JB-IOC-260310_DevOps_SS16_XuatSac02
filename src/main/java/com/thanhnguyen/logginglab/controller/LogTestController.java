package com.thanhnguyen.logginglab.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class LogTestController {

    private static final Logger log = LoggerFactory.getLogger(LogTestController.class);

    @GetMapping("/error")
    public ResponseEntity<String> triggerError(@RequestParam(defaultValue = "order-999") String orderId) {
        try {
            throw new IllegalStateException("Lỗi xử lý đơn hàng: " + orderId);
        } catch (Exception ex) {
            log.error("Exception khi xử lý orderId={}", orderId, ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Đã ghi log JSON cho orderId: " + orderId);
        }
    }
}
