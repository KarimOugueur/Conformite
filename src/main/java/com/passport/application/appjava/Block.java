package com.passport.application.appjava;

import java.awt.Point;

public class Block {

	private Point leftUp;
	private Point rightDown;
	
	public Block(Point leftUp, Point rightDown) {
		super();
		this.leftUp = leftUp;
		this.rightDown = rightDown;
	}
	
	public Point getLeftUp() {
		return leftUp;
	}
	
	public Point getRightDown() {
		return rightDown;
	}
	
}
