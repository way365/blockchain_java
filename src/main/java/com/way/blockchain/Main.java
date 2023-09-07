package com.way.blockchain;

import com.way.blockchain.cli.CLI;

/**
 * @author way
 * @create 2023-09-04 21:27
 */
public class Main {
    public static void main(String[] args) {
        CLI cli = new CLI(args);
        cli.run();
    }
}
