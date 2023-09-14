package com.way.blockchain.net;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author way
 * @create 2023-09-13 14:38
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BlockData {
    String addrFrom;
    byte[] blockData;
}
