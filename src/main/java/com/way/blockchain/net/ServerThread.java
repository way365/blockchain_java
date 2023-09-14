package com.way.blockchain.net;

import com.way.blockchain.block.Blockchain;
import com.way.blockchain.util.ByteUtils;
import com.way.blockchain.util.CommandUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.Arrays;

/**
 * @author way
 * @create 2023-09-13 14:48
 */
@Slf4j
@AllArgsConstructor
public class ServerThread implements Runnable{
    private Socket socket;
    private Blockchain bc;


    @Override
    public void run() {
        InputStream inputStream = null;
        try {
            inputStream = socket.getInputStream();
            byte[] commandData = new byte[CommandUtils.MESSAGE_TYPE_DATA_LENGTH];
            // 消息数据长度 byte array
            byte[] dataLen = new byte[4];
            System.out.println("-------------------------");
            System.out.println(Arrays.toString(dataLen));
            if (inputStream.read(commandData) != CommandUtils.MESSAGE_TYPE_DATA_LENGTH) {
                throw new IOException("EOF in PeerMessage constructor: command");
            }

            if (inputStream.read(dataLen) != 4) {
                throw new IOException("EOF in PeerMessage constructor: dataLen");
            }

            int len = ByteUtils.toInt(dataLen);
            System.out.println("data的长度是：" + len);
            byte[] data = new byte[len];

            if (inputStream.read(data) != len) {
                throw new IOException("EOF in PeerMessage constructor: Unexpected message data length");
            }

            String command = CommandUtils.bytesToCommand(commandData);
            System.out.printf("Receive a Message:%s\n", command);

            switch (command) {
                case ServerConst.COMMAND_VERSION:
                    ServerHandle.handleVersion(data, bc);
                    break;
                case ServerConst.COMMAND_GETBLOCKS:
                    ServerHandle.handleGetblocks(data, bc);
                    break;
                case ServerConst.COMMAND_INV:
                    ServerHandle.handleInv(data, bc);
                    break;
                case ServerConst.COMMAND_GETDATA:
                    ServerHandle.handleGetData(data, bc);
                    break;
                case ServerConst.COMMAND_BLOCK:
                    ServerHandle.handleBlock(data, bc);
                    break;
                case ServerConst.COMMAND_TX:
                    ServerHandle.handleTx(data, bc);
                    break;
                default:
                    log.info("Unknown command!");
            }


        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
