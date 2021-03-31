package com.guilloches.application;

import org.json.JSONObject;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Scalar;

import com.utilities.Scan;
import com.utilities.ScanManager;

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
	protected Mat src;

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

	public Mat getMat() {
		return this.src;
	}

	public void borderingImage(Mat image) {
		Scalar test;
		if (this.getResult()) {
			test = new Scalar(0, 255, 0);
		} else {
			test = new Scalar(0, 0, 255);
		}
		Core.copyMakeBorder(image, image, 20, 20, 20, 20, Core.BORDER_CONSTANT, test);
	}

}
