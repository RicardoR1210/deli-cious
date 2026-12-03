package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ReceiptFileManager {
    public static void saveReceipt(Receipt receipt) {
        File folder = new File("receipts");
        try{
            if (!folder.exists()) {
                if (!folder.mkdir()) {
                    System.out.println("Error creating receipts folder.");
                    return;
                }
            }
            BufferedWriter bw = new BufferedWriter(new FileWriter("receipts/"+ receipt.getFileName()));
            bw.write(receipt.generateReceipt());
            bw.close();

        }
        catch (IOException e){
            System.out.println("Error saving receipt.");
        }
    }
}
