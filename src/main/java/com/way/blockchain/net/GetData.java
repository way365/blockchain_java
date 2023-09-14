package com.way.blockchain.net;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author way
 * @create 2023-09-13 14:42
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class GetData {
    //用于某个块或交易的请求，它可以仅包含一个块或交易的 ID。
    String addrFrom;
    String type;
    String hash;
}
