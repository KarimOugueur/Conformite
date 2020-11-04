/*
package source.mains;

import source.detection.types.Picture;

import java.awt.*;
import java.io.IOException;

public class Main3 {

    public static void main(String[] args) throws IOException {
        Picture picture = new Picture("D:\\temp\\noir.jpg");


        int width = picture.width();
        int height = picture.height();

        // create three empy pictures of the same dimension
        Picture pictureR = new Picture(width, height);


        // separate colors
        for (int col = 0; col < width; col++) {
            for (int row = 0; row < height; row++) {
                Color color = picture.get(col, row);
                int r = color.getRed();
                int g = color.getGreen();
                int b = color.getBlue();


                pictureR.set(col, row, new Color(0, 0, 0));

                float[] hsb = new float[3];
                Color.RGBtoHSB(r, g, b, hsb);
                float deg = hsb[0] * 360;
                if (col == 100 && row == 32) {
                    System.out.println(deg);
                }
                if (deg >= 150 && deg < 210) {
                    pictureR.set(col, row, new Color(255, 255, 255));
                }
            }
        }

        // display  picture in its own window
        pictureR.show();
    }
}

 */
