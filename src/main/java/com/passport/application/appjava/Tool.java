package com.passport.application.appjava;

import org.json.JSONObject;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfByte;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tool {

    private Tool() {
    }

    static JLabel getJLabel(JLabel frame, Mat mask) throws IOException {
        BufferedImage bufImage = matToBufferedImage(mask);
        frame.setIcon(new ImageIcon(bufImage));
        frame.setName("Image");
        return frame;

    }

    static BufferedImage matToBufferedImage(Mat matrix) throws IOException {
        MatOfByte mob = new MatOfByte();
        Imgcodecs.imencode(".bmp", matrix, mob);
        return ImageIO.read(new ByteArrayInputStream(mob.toArray()));
    }

    static Mat bufferedImageToMat(BufferedImage image) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ImageIO.write(image, "bmp", byteArrayOutputStream);
        byteArrayOutputStream.flush();
        return Imgcodecs.imdecode(new MatOfByte(byteArrayOutputStream.toByteArray()), Imgcodecs.IMREAD_UNCHANGED);
    }

    static Mat convertMat(Mat src) {
        Mat out = new Mat(src.rows(), src.cols(), CvType.CV_8UC1);
        Imgproc.cvtColor(src, out, Imgproc.COLOR_RGB2GRAY);
        return out;
    }

    static Map<String, List<Integer>> readFile(String nameFile) {

        //read the json file
        File file = new File(nameFile);
        String contenu;
        Map ret = new HashMap();
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            StringBuilder sb = new StringBuilder();
            while ((contenu = reader.readLine()) != null) {
                sb.append(contenu.trim());
            }

            contenu = sb.toString();
            //create the json object from the string
            JSONObject json = (JSONObject) new JSONObject(contenu).getJSONArray("Document").get(0);

            //create the resulting map
            List tmp;
            for (String key : json.keySet()) {
                tmp = new ArrayList();
                json.getJSONArray(key).iterator().forEachRemaining(tmp::add);
                ret.put(key, tmp);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return ret;
    }
}
