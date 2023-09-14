package com.way.blockchain.net;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 来向其他节点展示当前节点有什么块和交易,它没有包含完整的区块链和交易，仅仅是哈希而已
 *
 * @author way
 * @create 2023-09-13 14:44
 */
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Inv {
    String addrFrom; //自己的地址
    String type; //类型 block or tx
    List<String> items; //hash的列表
}
