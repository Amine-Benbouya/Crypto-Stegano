package ch.epfl.cs107;

import ch.epfl.cs107.crypto.Decrypt;
import ch.epfl.cs107.crypto.Encrypt;
import ch.epfl.cs107.stegano.ImageSteganography;
import ch.epfl.cs107.stegano.TextSteganography;
import ch.epfl.cs107.utils.Text;

import java.io.File;
import java.lang.reflect.Array;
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
        int[][] image = Helper.readImage("challenge" + File.separator + "image1.png");
        byte[] byteArray = TextSteganography.revealText(image);
        byte[] iv1 = Arrays.copyOfRange(byteArray,120,137);
        byteArray = Decrypt.vigenere(byteArray,Text.toBytes("c4Ptur37hEfL46"));
        byte[] iv3 = Decrypt.vigenere(iv1,Text.toBytes("c4Ptur37hEfL46"));
        byte[] iv2 = Arrays.copyOfRange(byteArray,120,137);
        String str1 = Text.toString(iv1);
        String str2 = Text.toString(iv2);
        String str3 = Text.toString(iv3);
        System.out.println("IV 1: " + str1 + "\n IV2 : " + str2 + "\n IV3 : " + str3);


    }
}
