package ch.epfl.cs107.utils;

import ch.epfl.cs107.Helper;

/**
 * <b>Task 1.3: </b>Utility class to manipulate ARGB images
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 * @version 1.0.0
 * @since 1.0.0
 */
public final class Image {

    // DO NOT CHANGE THIS, MORE ON THAT ON WEEK 7
    private Image(){}

    // ============================================================================================
    // ==================================== PIXEL MANIPULATION ====================================
    // ============================================================================================

    /**
     * Build a given pixel value from its respective components
     *
     * @param alpha alpha component of the pixel
     * @param red red component of the pixel
     * @param green green component of the pixel
     * @param blue blue component of the pixel
     * @return packed value of the pixel
     */
    public static int argb(byte alpha, byte red, byte green, byte blue){
        return ((alpha & 0xFF) << 24) | ((red & 0xFF) << 16)  | ((green & 0xFF) << 8) | (blue & 0xFF);
    }

    /**
     * Extract the alpha component of a given pixel
     *
     * @param pixel packed value of the pixel
     * @return the alpha component of the pixel
     */
    public static byte alpha(int pixel){
        return (byte) (pixel>>>24);
    }

    /**
     * Extract the red component of a given pixel
     *
     * @param pixel packed value of the pixel
     * @return the red component of the pixel
     */
    public static byte red(int pixel){
        return (byte) ((pixel>>>16) & (0xFF));
    }

    /**
     * Extract the green component of a given pixel
     *
     * @param pixel packed value of the pixel
     * @return the green component of the pixel
     */
    public static byte green(int pixel){
        return (byte) ((pixel>>>8) & (0xFF));
    }

    /**
     * Extract the blue component of a given pixel
     *
     * @param pixel packed value of the pixel
     * @return the blue component of the pixel
     */
    public static byte blue(int pixel){
        return (byte) (pixel & 0xFF);


    }

    /**
     * Compute the gray scale of the given pixel
     *
     * @param pixel packed value of the pixel
     * @return gray scaling of the given pixel
     */
    public static int gray(int pixel){
        return (Byte.toUnsignedInt(blue(pixel))+Byte.toUnsignedInt(red(pixel))+Byte.toUnsignedInt(green(pixel)))/3;
    }

    /**
     * Compute the binary representation of a given pixel.
     *
     * @param gray gray scale value of the given pixel
     * @param threshold when to consider a pixel white
     * @return binary representation of a pixel
     */
    public static boolean binary(int gray, int threshold){
        assert ((gray>=0)&&(gray<=255));
        return gray>=threshold;
    }

    // ============================================================================================
    // =================================== IMAGE MANIPULATION =====================================
    // ============================================================================================

    /**
     * Build the gray scale version of an ARGB image
     *
     * @param image image in ARGB format
     * @return the gray scale version of the image
     */
    public static int[][] toGray(int[][] image){
        assert image != null;
        if (image.length == 0)
            return image;
        for (int i = 0; i < image.length; i++) {
            assert image[i] != null;
            assert image[i].length == image[0].length;
        }
        if(image[0].length == 0)
            return image;
        int [][] toG = new int [image.length][image[0].length];
        for ( int i=0; i<image.length; ++i){
            for ( int j=0; j<image[0].length;++j){
                toG[i][j]=gray(image[i][j]);
            }
        }
        return toG;
    }

    /**
     * Build the binary representation of an image from the gray scale version
     *Gra
     * @param image Image in gray scale representation
     * @param threshold Threshold to consider
     * @return binary representation of the image
     */
    public static boolean[][] toBinary(int[][] image, int threshold){
        assert image != null;
        if (image.length == 0)
            return new boolean[0][0];
        for (int i = 0; i < image.length; i++) {
            assert image[i] != null;
            assert image[i].length == image[0].length;
        }
        if(image[0].length == 0)
            return new boolean[image.length][0];
        boolean [][] bool= new boolean [image.length][image[0].length];
        for ( int i=0; i<image.length; ++i){
            for ( int j=0; j<image[0].length;++j){
                bool[i][j]= binary(image[i][j], threshold);
            }
        }
        return bool;
    }

    /**
     * Build an ARGB image from the gray-scaled image
     * @implNote The result of this method will a gray image, not the original image
     * @param image grayscale image representation
     * @return <b>gray ARGB</b> representation
     */
    public static int[][] fromGray(int[][] image){
        assert image != null;
        if (image.length == 0)
            return new int[0][0];
        for (int i = 0; i < image.length; i++) {
            assert image[i] != null;
            assert image[i].length == image[0].length;
        }
        if(image[0].length == 0)
            return new int[image.length][0];
        int [][] pix = new int [image.length][image[0].length];
        for (int i=0; i<image.length; ++i){
            for ( int j=0; j<image[0].length;++j){
                pix[i][j]= ((0xFF<<24)|(image[i][j]<<16)|(image[i][j]<<8)|(image[i][j]));
            }
        }
        return pix;
    }

    /**
     * Build an ARGB image from the binary image
     * @implNote The result of this method will a black and white image, not the original image
     * @param image binary image representation
     * @return <b>black and white ARGB</b> representation
     */
    public static int[][] fromBinary(boolean[][] image){
        assert image != null;
        if (image.length == 0)
            return new int[0][0];
        for (int i = 0; i < image.length; i++) {
            assert image[i] != null;
            assert image[i].length == image[0].length;
        }
        if(image[0].length == 0)
            return new int[image.length][0];
        int [][] grayApprox = new int [image.length][image[0].length];
        for ( int i=0; i<image.length;++i){
            for ( int j=0; j<image[0].length;++j){
                grayApprox[i][j]=0xff_00_00_00;
                if (image[i][j]){
                    grayApprox[i][j]=0xff_ff_ff_ff;
                }
            }
        }
        return grayApprox;
    }

}
