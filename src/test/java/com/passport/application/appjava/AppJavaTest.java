package com.passport.application.appjava;
import org.assertj.swing.edt.FailOnThreadViolationRepaintManager;
import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.finder.JOptionPaneFinder;
import org.assertj.swing.fixture.FrameFixture;
import static java.awt.event.KeyEvent.*;

import org.assertj.swing.fixture.JOptionPaneFixture;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.io.File;

/**
 * Lancement de l'application
 * @author 
 *
 */
public class AppJavaTest {

    private FrameFixture window;

    /**
     * 
     */
    @BeforeClass
    public static void setUpOnce() {
        FailOnThreadViolationRepaintManager.install();
    }

    @Before
    public void setUp() {
        Window frame = GuiActionRunner.execute(Window::new);
        window = new FrameFixture(frame);
    }
    
    /**
     * Test de lancement de l'application
     */
    @Test
    public void lancement() {
    	Assert.assertEquals(AppJava.run(), new Window());
    }
    
}
