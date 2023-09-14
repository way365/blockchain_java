package com.way.blockchain.net;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author way
 * @create 2023-09-13 14:45
 */
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Version {
    /**
     * 版本
     */
    public  int version ;
    /**
     * 当前节点区块的高度
     */
    private long bestHeight;
    /**
     * 当前节点的地址
     */
    private String nodeAddress;
}
