/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import pkg.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] messages = {
            "6v lvp u5vuy5 y1z5 qpsqy5r",
            "sv8vq17r 1r q25 85rq",
            "q25 z5l qv wpx85s f 1r gg",
            "z8r8v 6yzzc 64r8 oys sx z8r8v 6y4z6 ty 18t oys 9yqz",
            "29y4 v4 v2q9w1r 05sr5l wpx85s 1r z5l qv d",
            "a8 1oy 92 1kx rxdj in 4",
            "549q94u8 q3t sxys0u3 q7u 2e vqb47y9u bq7yqr1u 3q2u8",
            "lvpo5 rp775rr4pyyl 7vxuy5q56 q25 41srq r57q1vw"
        };

        System.out.println("Decoded 1-8:");
        for (int i = 0; i < messages.length; i++) {
            String decoded = Cipher.encode(messages[i]);  // decode using encode method
            System.out.println("Decoded " + (i + 1) + ": " + decoded);
        }

        // The two hard ones to decode with keys 0-35
        String hard1 = "amlb mfhp7fcj jlgq fo tap s9a bjlslql aflipa lb hlg9b 210z t9ct";
        String hard2 = "u4y i1e i5 i6ita5c 314c1i66e1 i5f by6i5 hea5c zbi58 u4y";

        System.out.println("\nDecoded Hard 1:");
        decodeWithKeys(hard1);

        System.out.println("Decoded Hard 2:");
        decodeWithKeys(hard2);

        // Prompt user input to encode a message (you can add encoding logic here)
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter a message to encode: ");
        String input = scanner.nextLine();

        // Example: encode with key 0 (or choose any key)
        String encodedInput = Cipher.keyedEncode(input, 0);
        System.out.println("Encoded message (key=0): " + encodedInput);
    }

    // Try all keys from 0 to 35 and print decoded output
    private static void decodeWithKeys(String encoded) {
        for (int key = 0; key < 36; key++) {
            String decoded = Cipher.keyedEncode(encoded, key);
            System.out.println("Key " + key + ": " + decoded);
        }
        System.out.println();
		

	}
}
