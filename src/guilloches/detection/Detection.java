package guilloches.detection;

import org.json.JSONObject;

import guilloches.utilities.ScanManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public abstract class Detection {

    private BufferedImage buffer;
    private int width;
    private int height;
    private boolean result;
    private Scan scan;
    private JSONObject response;
    private String resultPath;
    File file;

    public Detection() {

    }

    public Detection(File file) {
        this.result = false;
        this.response = new JSONObject();
        try {
            this.buffer = ImageIO.read(file);
            this.file = file;
            this.width = this.buffer.getWidth();
            this.height = this.buffer.getHeight();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public Color get(int col, int row) {
        return new Color(buffer.getRGB(col, row));
    }

    public void set(int col, int row, Color color) {
        buffer.setRGB(col, row, color.getRGB());
    }

    public BufferedImage getBuffer() {
        return buffer;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public File getFile() {
        return file;
    }

    public void execution() {
        this.scan = ScanManager.saveFile(this.getFile());
        this.response.put("resultPath", this.scan.getPath());
    }

    
    public Scan getScan() {
        return scan;
    }
    

    public JSONObject getResponse() {
        return response;
    }

    public boolean getResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public String toString() {
        return "Carte d'identité française";
    }

}
