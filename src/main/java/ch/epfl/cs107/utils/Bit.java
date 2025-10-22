package ch.epfl.cs107.utils;

/**
 * <b>Task 1.1: </b>Utility class to manipulate bits
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 * @version 1.0.0
 * @since 1.0.0
 */
public final class Bit {

    // DO NOT CHANGE THIS, MORE ON THAT ON WEEK 7
    private Bit(){}

    // ============================================================================================
    // ==================================== BIT MANIPULATION ======================================
    // ============================================================================================

    /**
     * Embed a bit in a given integer bits
     * <p>
     * @param value value to embed in
     * @param m <code>true</code> to embed 1, <code>false</code> to embed 0
     * @param pos position of the bit to change
     * @return embedded value
     */
    public static int embedInXthBit(int value, boolean m, int pos) {
        assert pos>=0 && pos <32;
        if (m) {
            return value | (1 << pos);   // Met le bit à 1
        } else {
            return value & ~(1 << pos);  // Met le bit à 0
        }
    }


    /**
     * Embed a bit in the "least significant bit" (LSB)
     * <p>
     * @param value value to embed in
     * @param m <code>true</code> to embed 1, <code>false</code> to embed 0
     * @return embedded value
     */
    public static int embedInLSB(int value, boolean m){
        return embedInXthBit(value, m, 0);
    }

    /**
     * Extract a bit in a given position from a given value
     * <p>
     * @param value value to extract from
     * @param pos position of the bit to extract
     * @return <code>true</code> if the bit is '1' and <code>false</code> otherwise
     */
    public static boolean getXthBit(int value, int pos) {
        assert pos>=0 && pos <32;
        return ((value >> pos) & 1) != 0;
    }

    /**
     * Extract the 'least significant bit' from a given value
     * <p>
     * @param value value to extract from
     * @return <code>true</code> if the bit is '1' and <code>false</code> otherwise
     */
    public static boolean getLSB(int value) {
        return getXthBit(value, 0);
    }

    // ============================================================================================
    // ==================================== BYTE MANIPULATION =====================================
    // ============================================================================================

    /**
     * Convert a byte value to the bit array representation.
     * <p>
     * Suppose we have the following input <b><code>0b00_11_01_10</code></b>. We can expect this function
     * to return the following array :
     * <b>[<code>false</code>,
     *     <code>false</code>,
     *     <code>true</code>,
     *     <code>true</code>,
     *     <code>false</code>,
     *     <code>true</code>,
     *     <code>true</code>,
     *     <code>false</code>]</b>
     * @param value byte representation of the value
     * @return bit array representation of the value
     */
    public static boolean[] toBitArray(byte value){
        boolean[] array = new boolean[8];
        for ( int i=0; i<8;++i){
            array[7-i]= ((value >> i) & 0b1) != 0; // sets (7-i)th value to true if and only if ith bit is non-zero
        }

        return array;
    }


    /**
     * Convert a boolean array to a byte
     * <p>
     * Suppose we have the following input :
     * <b>[<code>false</code>,
     *     <code>false</code>,
     *     <code>true</code>,
     *     <code>true</code>,
     *     <code>false</code>,
     *     <code>true</code>,
     *     <code>true</code>,
     *     <code>false</code>]</b>
     * We can expect this function to return the following byte : <b><code>0b00_11_01_10</code></b>.
     * @param bitArray bit array representation to convert
     * @return the byte representation of the bit array
     */
    public static byte toByte(boolean[] bitArray){
        assert bitArray.length == 8;
        int value =-1;
        for (int i=0; i<8; ++i){
            value = (value <<1);
            if (bitArray[i])
                value = (value |0b1); //sets ith bit to 1
        }
        return (byte) value;
    }


    /**
     * Convert a byte array to the bit array representation.
     * @param byteArray byte array that should be converted
     * @return bit array representation of the byte array
     */
    public static boolean[] byteArrayToBitArray(byte[] byteArray){
        boolean[] result = new boolean[Byte.SIZE * byteArray.length];
        for(int i = 0; i<byteArray.length; ++i){ // Iterates over every byte
            boolean[] byteBitArray = Bit.toBitArray(byteArray[i]);
            for (int j = 0; j < byteBitArray.length; j++) { // Copies the byte to its target position in result
                result[Byte.SIZE*i+j] = byteBitArray[j];
            }
        }
        return result;
    }

    /**
     * Convert a bit array to the byte array representation.
     * @param bitArray bit array that should be converted
     * @return bit array representation of the byte array
     */
    public static byte[] bitArrayToByteArray(boolean[] bitArray){
        assert bitArray.length % Byte.SIZE == 0;
        byte[] byteArray = new byte[bitArray.length/Byte.SIZE];
        boolean[] byteBitArray = new boolean[Byte.SIZE]; // Intermediate bit array that holds one byte at a time
        for (int i = 0; i < bitArray.length/Byte.SIZE; ++i) { // Converts the bit array to a byte array
            for(int j = 0; j<Byte.SIZE; ++j){ // sets byteBit Array to a slice of bitArray that holds a byte
                byteBitArray[j] = bitArray[i*Byte.SIZE + j];
            }
            byteArray[i] = Bit.toByte(byteBitArray);
        }
        return byteArray;
    }
}
