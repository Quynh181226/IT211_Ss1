package com.ss2.Ex5;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WishHistory {
    private String wishType;
    private String status;
    private String detail;
}
