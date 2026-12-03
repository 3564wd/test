package com.zhihao.metest.data;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@lombok.Data
@NoArgsConstructor
@AllArgsConstructor
public class Data {
    private Integer id;
    private String name;
    private LocalDateTime create_time;
    private LocalDateTime update_time;
}
