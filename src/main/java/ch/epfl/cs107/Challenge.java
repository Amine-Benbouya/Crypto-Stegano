package ch.epfl.cs107;

import ch.epfl.cs107.crypto.Decrypt;
import ch.epfl.cs107.crypto.Encrypt;
import ch.epfl.cs107.stegano.ImageSteganography;
import ch.epfl.cs107.stegano.TextSteganography;
import ch.epfl.cs107.utils.Image;
import ch.epfl.cs107.utils.Text;

import java.io.File;
import java.util.Arrays;

/**
 * <b>06</b> Provided for you to attempt the challenge in
 *
 * @author Mehdi ALAOUI (mehdi.alaoui@epfl.ch)
 * @version 1.0.0
 * @since 1.0.0
 */
public class Challenge {

    // DO NOT CHANGE THIS, MORE ON THAT ON WEEK 7
    private Challenge(){}

    // ============================================================================================
    // ======================================== CHALLENGE =========================================
    // ============================================================================================

    /**
     * Solves the challenge
     *
     * @return the flag in the format FLAG{********}
     */
    public static String challenge(){
        String flag = "";
        hint2();
        return "FLAG{" + flag + "}";
    }
    public static void hint2(){
        int[][] image = Helper.readImage("challenge" + File.separator + "image2.png");
        byte[] byteArray = TextSteganography.revealText(image);
//        byteArray = Decrypt.caesar(byteArray,(byte)107);
//        byteArray = Decrypt.xor(byteArray,(byte)0x37);
//        byteArray = Decrypt.vigenere(byteArray,Text.toBytes("c4Ptur37hEfL46"));
//        byteArray = Arrays.copyOfRange(byteArray,120,137);
        byteArray = Decrypt.cbc(byteArray,Text.toBytes("uV9L2k!dA4rT0N"));
        String str = Text.toString(byteArray);
        System.out.println(str);


    }
}
