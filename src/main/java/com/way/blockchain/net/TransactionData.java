package com.way.blockchain.net;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author way
 * @create 2023-09-13 14:45
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransactionData {
    String addrFrom;
    byte[] txData;
}
