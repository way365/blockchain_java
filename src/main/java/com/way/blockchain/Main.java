package com.way.blockchain;

import com.way.blockchain.block.Block;
import com.way.blockchain.block.Blockchain;
import com.way.blockchain.pow.ProofOfWork;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author way
 * @create 2023-09-04 21:27
 */
public class Main {
    public static void main(String[] args) {
        Blockchain blockchain = Blockchain.newBlockchain();


        System.out.println("创世链的信息：");
        System.out.println("区块的长度：" + blockchain.getBlockList().size());

        //4.添加区块
        blockchain.addBlock("Send 1 BTC to way");
        blockchain.addBlock("Send 2 more BTC to ruby");
        blockchain.addBlock("Send 4 more BTC to 王二狗");

        for (int i = 0; i < blockchain.getBlockList().size(); i++) {
            Block block = blockchain.getBlockList().get(i);
            System.out.println("第" + block.getHeight() + "个区块信息：");
            System.out.println("\tprevBlockHash: " + block.getPrevBlockHash());
            System.out.println("\tData: " + block.getData());
            System.out.println("\tHash: " + block.getHash());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date2 = sdf.format(new Date(block.getTimeStamp() * 1000L));
            System.out.println("\ttimeStamp:" + date2);
        }
    }
}
