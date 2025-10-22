package ch.epfl.cs107.stegano;

import ch.epfl.cs107.Helper;
import ch.epfl.cs107.utils.Bit;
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
        assert cover != null;
        assert cover.length>0;
        assert message != null;
        for (int i = 0; i < cover.length; i++) {
            assert cover[i] != null;
            assert cover[i].length == cover[0].length;
        }
        if(message.length == 0)
            return cover;
        int[][] coverString = new int[cover.length][cover[0].length];
        for (int i = 0; i < cover.length; ++i) {
            for (int j = 0; j < cover[0].length; ++j) {
                coverString[i][j] = cover[i][j];
            }
        }
        int X = 0;
        for (int i = 0; i < cover.length; ++i) {
            for (int j = 0; j < cover[0].length; ++j) {
                coverString[i][j] = Bit.embedInLSB(coverString[i][j],message[X]);
                X++;
                if (X>=message.length){
                    return coverString;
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
        assert image != null;
        for (int i = 0; i < image.length; i++) {
            assert image[i] != null;
            assert image[i].length == image[0].length;
        }
        if(image.length == 0)
            return new boolean[0];
        if(image[0].length == 0)
            return new boolean[0];
        boolean[] Array = new boolean [image.length*image[0].length];
        for (int i=0; i<image.length;++i){
            for ( int j=0; j<image[0].length; ++j){
                Array[i* image[0].length+j]= Bit.getLSB(image[i][j]);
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
        assert (cover != null) && (message != null);
        return embedBitArray(cover,Bit.byteArrayToBitArray(message));
    }

    /**
     * Extract a String from an image
     * @param image Image to extract from
     * @return extracted message
     */

    public static byte[] revealText(int[][] image) {
        assert image != null;
        assert image.length>0;
        assert image[0] != null;
        assert image[0].length>0;
        return Bit.bitArrayToByteArray(revealBitArray(image));
    }

}
