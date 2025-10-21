package ch.epfl.cs107.stegano;

import ch.epfl.cs107.Helper;
import ch.epfl.cs107.utils.Text;

import java.nio.charset.StandardCharsets;

import static ch.epfl.cs107.utils.Text.*;
import static ch.epfl.cs107.utils.Image.*;
import static ch.epfl.cs107.utils.Bit.*;
import static ch.epfl.cs107.stegano.ImageSteganography.*;
import static ch.epfl.cs107.stegano.TextSteganography.*;
import static ch.epfl.cs107.crypto.Encrypt.*;
import static ch.epfl.cs107.crypto.Decrypt.*;
import static ch.epfl.cs107.Main.*;

/**
 * <b>Task 3.2: </b>Utility class to perform Text Steganography
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 * @version 1.0.0
 * @since 1.0.0
 */
public class TextSteganography {

    // DO NOT CHANGE THIS, MORE ON THAT ON WEEK 7
    private TextSteganography(){}

    // ============================================================================================
    // =================================== EMBEDDING BIT ARRAY ====================================
    // ============================================================================================

    /**
     * Embed a bitmap message in an ARGB image
     * @param cover Cover image
     * @param message Embedded message
     * @return ARGB image with the message embedded
     */
    public static int[][] embedBitArray(int[][] cover, boolean[] message) {
        assert cover.length>0;
        int[][] coverString = new int[cover.length][cover[0].length];
        for (int i = 0; i < cover.length; ++i) {
            for (int j = 0; j < cover[0].length; ++j) {
                coverString[i][j] = cover[i][j];
            }
        }

        int X = 0;
        for (int i = 0; i < cover.length; ++i) {
            for (int j = 0; j < cover[0].length; ++j) {
                X+=1;
                if (X>message.length-1){
                    return coverString;
                }
                coverString[i][j] = (coverString[i][j] & ~0b1);
                if (message[X-1]) {
                    coverString[i][j] = (coverString[i][j] | 0b1);
                }

            }
        }
        return coverString;
    }
    /**
     * Extract a bitmap from an image
     * @param image Image to extract from
     * @return extracted message
     */
    public static boolean[] revealBitArray(int[][] image) {
        assert image.length>0;

        boolean[] Array = new boolean [image.length*image[0].length];
        for (int i=0; i<image.length;++i){
            for ( int j=0; j<image[0].length; ++j){
            Array[i* image.length+j]= ((image[i][j] & 0b1) ==1);
            }
        }
        return Array;
    }



    // ============================================================================================
    // ===================================== EMBEDDING STRING =====================================
    // ============================================================================================

    /**
     * Embed a String message in an ARGB image
     * @param cover Cover image
     * @param message Embedded message
     * @return ARGB image with the message embedded
     */
    public static int[][] embedText(int[][] cover, byte[] message) {
        assert cover.length>0;
        boolean [] stringBool= toBitArray(new String(message, StandardCharsets.UTF_8));
        int X=0;
        int[][] coverCopy = new int[cover.length][cover[0].length];
        for (int i = 0; i < cover.length; ++i) {
            for (int j = 0; j < cover[0].length; ++j) {
                coverCopy[i][j] = cover[i][j];
            }
        }
        for (int i = 0; i < cover.length; ++i) {
            for (int j = 0; j < cover[0].length; ++j) {
                X += 1;
                if (X > stringBool.length - 1) {
                    return coverCopy;
                }
                coverCopy[i][j] = (coverCopy[i][j] & ~0b1);
                if (stringBool[X - 1]) {
                    coverCopy[i][j] = (coverCopy[i][j] | 0b1);
                }

            }
        }
        return coverCopy;
    }

    /**
     * Extract a String from an image
     * @param image Image to extract from
     * @return extracted message
     */
    public static byte[] revealText(int[][] image) {
        assert image.length>0;
        boolean[] coverBool = new boolean[image.length*image[0].length];
        for (int i=0; i<image.length;++i){
            for(int j=0; j<image[0].length;++j){
                coverBool[i*image[0].length+j]= ((image[i][j] & 0b1) == 1);
            }
        }
        return toBytes((Text.toString(coverBool)));
    }

}
