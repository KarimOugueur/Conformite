package com.passport.application.appjava;

import org.json.JSONObject;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfByte;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import javax.imageio.ImageIO;
import javax.swing.*;
<<<<<<< Updated upstream

=======
>>>>>>> Stashed changes
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tool {

    private Tool() {
    }
    

    public static BufferedImage scale(BufferedImage src, int w, int h)
    {
        BufferedImage img = 
                new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        int x, y;
        int ww = src.getWidth();
        int hh = src.getHeight();
        int[] ys = new int[h];
        for (y = 0; y < h; y++)
            ys[y] = y * hh / h;
        for (x = 0; x < w; x++) {
            int newX = x * ww / w;
            for (y = 0; y < h; y++) {
                int col = src.getRGB(newX, ys[y]);
                img.setRGB(x, y, col);
            }
        }
        return img;
    }

    static JLabel getJLabel(JLabel frame, Mat mask) throws IOException {
        BufferedImage bufImage = scale(matToBufferedImage(mask), 1080, 720);
        frame.setIcon(new ImageIcon(bufImage));
        frame.setName("Image");
        frame.addMouseListener(new MouseListener() {

<<<<<<< Updated upstream
			@Override
			public void mouseClicked(MouseEvent e) {
				int x=e.getX();
				int y=e.getY();
				System.out.println("x = "+x+", y = "+y);
			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}
        	
=======
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                System.out.println("x = " + x + ", y = " + y);
            }

            @Override
            public void mousePressed(MouseEvent e) {
            // TODO Auto-generated method stub
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            // TODO Auto-generated method stub
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            // TODO Auto-generated method stub
            }

            @Override
            public void mouseExited(MouseEvent e) {
            // TODO Auto-generated method stub
            }
>>>>>>> Stashed changes
        });
        return frame;

    }


    public static BufferedImage scale(BufferedImage src, int w, int h) {
        BufferedImage img =
                new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        int x, y;
        int ww = src.getWidth();
        int hh = src.getHeight();
        int[] ys = new int[h];
        for (y = 0; y < h; y++)
            ys[y] = y * hh / h;
        for (x = 0; x < w; x++) {
            int newX = x * ww / w;
            for (y = 0; y < h; y++) {
                int col = src.getRGB(newX, ys[y]);
                img.setRGB(x, y, col);
            }
        }
        return img;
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
