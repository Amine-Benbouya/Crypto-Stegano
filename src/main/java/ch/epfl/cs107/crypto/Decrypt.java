package ch.epfl.cs107.crypto;

import ch.epfl.cs107.utils.Text;

/**
 * <b>Task 2: </b>Utility class to decrypt a given cipher text.
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 * @version 1.0.0
 * @since 1.0.0
 */
public final class Decrypt {

    // DO NOT CHANGE THIS, MORE ON THAT ON WEEK 7
    private Decrypt(){}

    // ============================================================================================
    // ================================== CAESAR'S ENCRYPTION =====================================
    // ============================================================================================

    /**
     * Method to decode a byte array message using a single character key
     * <p>
     * @param cipher Cipher message to decode
     * @param key Key to decode with
     * @return decoded message
     */
    public static byte[] caesar(byte[] cipher, byte key) {

        return Encrypt.caesar(cipher,(byte) -key);
    }

    // ============================================================================================
    // =============================== VIGENERE'S ENCRYPTION ======================================
    // ============================================================================================

    /**
     * Method to encode a byte array using a byte array keyword
     * @param cipher Cipher message to decode
     * @param keyword Key to decode with
     * @return decoded message
     */
    public static byte[] vigenere(byte[] cipher, byte[] keyword) {
        assert cipher != null;
        assert keyword != null;
        assert keyword.length >0;
        byte[] plainText = new byte[cipher.length];
        for(int i = 0; i < cipher.length; ++i){
            plainText[i] = (byte) (cipher[i] - keyword[i% keyword.length]);
        }
        return plainText;
    }

    // ============================================================================================
    // =================================== CBC'S ENCRYPTION =======================================
    // ============================================================================================

    /**
     * Method to decode cbc-encrypted ciphers
     * @param cipher message to decode
     * @param iv the pad of size BLOCKSIZE we use to start the chain encoding
     * @return decoded message
     */
    public static byte[] cbc(byte[] cipher, byte[] iv) {
        assert cipher != null;
        assert iv != null;
        assert iv.length >0;
        if (iv.length>cipher.length){
            byte[] ivCast = new byte [cipher.length];
            for ( int i=0; i<cipher.length;++i){
                ivCast[i]=iv[i];
            }
            return cbci(cipher, ivCast);
        }
        return cbci(cipher, iv);
    }
    public static byte[] cbci(byte[] cipher, byte[] iv){
        byte[] plainText = new byte[cipher.length];
        int blockCount = cipher.length/iv.length; // block count is the number of blocks that are the size of iv
        byte[] cipherBlock = new byte[iv.length];
        byte[] previousCipherBlock = iv.clone();
        byte[] plainTextBlock;
        for(int i = 0; i<blockCount; ++i){ // decrypts each block and adds it to the plainText
            for (int j = 0; j < iv.length; j++) { // copies the elements of the i-th block from cipher
                cipherBlock[j] = cipher[i*iv.length+j];
            }
            plainTextBlock = oneTimePad(cipherBlock, previousCipherBlock);
            previousCipherBlock = cipherBlock.clone();
            for (int j = 0; j < iv.length; j++) { // copies the decrypted result of the block in plainText
                plainText[i*iv.length+j] = plainTextBlock[j];
            }
        }
        byte[] lastBlock = new byte[cipher.length % iv.length];
        for (int i = 0; i < lastBlock.length; i++) {//copies the last block from cipher
            lastBlock[i]= cipher[blockCount*iv.length+i];
        }
        byte[] lastBlockPad = new byte[plainText.length % iv.length];
        for (int i = 0; i < lastBlock.length; i++) {//copies the last block from the last block's cipher
            lastBlockPad[i]= previousCipherBlock[blockCount*iv.length+i];
        }
        lastBlock = oneTimePad(lastBlock, lastBlockPad);
        for (int i = 0; i < lastBlock.length; i++) { // copies the decrypted result of the last block in plainText
            plainText[blockCount*iv.length+i] = lastBlock[i];
        }
        return plainText;
    }

    // ============================================================================================
    // =================================== XOR'S ENCRYPTION =======================================
    // ============================================================================================

    /**
     * Method to decode xor-encrypted ciphers
     * @param cipher text to decode
     * @param key the byte we will use to XOR
     * @return decoded message
     */
    public static byte[] xor(byte[] cipher, byte key) {

        return Encrypt.xor(cipher,key);
    }

    // ============================================================================================
    // =================================== ONETIME'S PAD ENCRYPTION ===============================
    // ============================================================================================

    /**
     * Method to decode otp-encrypted ciphers
     * @param cipher text to decode
     * @param pad the one-time pad to use
     * @return decoded message
     */
    public static byte[] oneTimePad(byte[] cipher, byte[] pad) {
        assert (pad != null) && (cipher != null);
        return Encrypt.oneTimePad(cipher,pad);
    }

}