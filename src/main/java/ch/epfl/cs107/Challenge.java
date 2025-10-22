package ch.epfl.cs107;

import ch.epfl.cs107.crypto.Decrypt;
import ch.epfl.cs107.utils.Text;

import java.io.File;
import java.nio.charset.StandardCharsets;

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
        String hint2;
        byte[] byteArray = Helper.read("challenge"+ File.separator +"hint2.txt");
        hint2 = Text.toString(byteArray);
        for (int i = 0; i < 256; i++) {
            System.out.println("xor with " + i + " : \n" + Text.toString(Decrypt.xor(byteArray,(byte)i)));
            System.out.println("caeser with " + i + " : \n" + Text.toString(Decrypt.caesar(byteArray,(byte)i)));
        }
        System.out.println(hint2);
    }
}
