/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.Scanner;
import java.util.Random;

public class BaseClass {
	int example = 0;

	public BaseClass() {
        String[] lyrics = new String[10];

        // Assign each element a lyric line
        lyrics[0] = "Hands down, I'm too proud for love";
        lyrics[1] = "But with eyes shut, it's you I'm thinkin' of";
        lyrics[2] = "But how we move from A to B, it can't be up to me";
        lyrics[3] = "Cause you don't know who I was before you";
        lyrics[4] = "Basically, to see a change in me, I'd be losin'";
        lyrics[5] = "So I just a little bit, little bit, little bit in love with you";
        lyrics[6] = "But only if you're a little bit, little bit, little bit in love with me";
        lyrics[7] = "Oh, oh, oh, oh";
        lyrics[8] = "Oh, oh, oh, oh";
        lyrics[9] = "And I'll be fine, if we stay all mine";

        for (int i = 0; i < lyrics.length; i++) {
            System.out.println(lyrics[i]);
        }
	}
}
