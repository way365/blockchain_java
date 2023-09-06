package com.way.blockchain.pow;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author way
 * @create 2023-09-06 10:13
 */
@Data
@AllArgsConstructor
public class PowResult {
    /**
     * 计数器
     */
    private long nonce;
    /**
     * hash值
     */
    private String hash;
}