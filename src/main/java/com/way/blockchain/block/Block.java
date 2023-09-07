package com.way.blockchain.block;

import com.way.blockchain.pow.PowResult;
import com.way.blockchain.pow.ProofOfWork;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.codec.binary.Hex;

import java.time.Instant;

/**
 * @author way
 * @create 2023-09-06 9:16
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Block {
    /**
     * 区块hash值
     */
    private String hash;
    /**
     * 前一个区块的hash值
     */
    private String prevBlockHash;
    /**
     * 区块包含的交易
     */
    private String data;
    /**
     * 时间戳
     */
    private long timeStamp;
    /**
     * 区块高度
     */
    private long height;
    /**
     * 工作量证明计数器
     */
    private long nonce;

    /**
     * 创建新的区块
     * @param prevBlockHash
     * @param data
     * @param height
     * @return
     */
    public static Block newBlock(String prevBlockHash, String data, long height) {
        Block block = new Block("", prevBlockHash, data, Instant.now().getEpochSecond(), height, 0L);
        ProofOfWork proofOfWork = ProofOfWork.newProofOfWork(block);
        PowResult powResult = proofOfWork.run();
        block.setHash(powResult.getHash());
        block.setNonce(powResult.getNonce());
        return block;
    }


    private static final String ZERO_HASH = Hex.encodeHexString(new byte[32]);

    /**
     * 创建创世区块
     * @return
     */
    public static Block newGenesisBlock() {
        return Block.newBlock(ZERO_HASH, "Genesis Block",0);
    }
}
