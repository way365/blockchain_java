package com.way.blockchain;

import com.way.blockchain.block.Block;
import com.way.blockchain.block.Blockchain;
import com.way.blockchain.pow.ProofOfWork;
import com.way.blockchain.store.RocksDBUtils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author way
 * @create 2023-09-04 21:27
 */
public class Main {
    public static void main(String[] args) {
        Blockchain blockchain = Blockchain.newBlockchain();
        System.out.println(blockchain);
        try {
            blockchain.addBlock("Send 1 BTC to way");
            blockchain.addBlock("Send 2 more BTC to Lx");
            blockchain.addBlock("Send 4 more BTC to 路兴");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            RocksDBUtils.getInstance().closeDB();
        }

        Blockchain.BlockchainIterator iterator = blockchain.getBlockchainIterator();
        long index = 0;
        while (iterator.hashNext()) {
            Block block = iterator.next();
            System.out.println("第" + block.getHeight() + "个区块信息：");
            System.out.println("\tprevBlockHash: " + block.getPrevBlockHash());
            System.out.println("\tData: " + block.getData());
            System.out.println("\tHash: " + block.getHash());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date = sdf.format(new Date(block.getTimeStamp() * 1000L));
            System.out.println("\ttimeStamp:" + date);
            System.out.println();
        }
        RocksDBUtils.getInstance().closeDB();
    }
}
