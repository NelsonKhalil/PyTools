package org.nelli.pytools.util;

import javafx.stage.Stage;

public class WindowSettings {

    private double width;
    private double height;
    private String title;

    private boolean resizeable = true;
    private boolean fullscreen = false;
    private boolean alwaysOnTop = false;
    private boolean maximized = false;
    private double opacity = 1D;

    private Double maxWidth = null;
    private Double maxHeight = null;
    private Double minWidth = null;
    private Double minHeight = null;



    public WindowSettings(String title, double width, double height) {
        this.title = title;
        this.width = width;
        this.height = height;
    }

    public WindowSettings(Stage stage) {
        this.width = stage.getWidth();
        this.height = stage.getHeight();
        this.title = stage.getTitle();

        this.resizeable = stage.isResizable();
        this.fullscreen = stage.isFullScreen();
        this.alwaysOnTop = stage.isAlwaysOnTop();
        this.opacity = stage.getOpacity();

        this.maxWidth = stage.getMaxWidth();
        this.maxHeight = stage.getMaxHeight();
        this.minWidth = stage.getMinWidth();
        this.minHeight = stage.getMinHeight();
    }

    public void apply(Stage stage) {
        stage.setWidth(this.width);
        stage.setHeight(this.height);
        stage.setTitle(this.title);

        stage.setResizable(this.resizeable);
        stage.setFullScreen(this.fullscreen);
        stage.setAlwaysOnTop(this.alwaysOnTop);
        stage.setOpacity(this.opacity);

        if (this.maxWidth != null) stage.setMaxWidth(this.maxWidth);
        if (this.maxHeight != null) stage.setMaxHeight(this.maxHeight);
        if (this.minWidth != null) stage.setMinWidth(this.minWidth);
        if (this.minHeight != null) stage.setMaxHeight(this.minHeight);
    }

    public double getWidth() {
        return width;
    }

    public WindowSettings setWidth(double width) {
        this.width = width;
        return this;
    }

    public double getHeight() {
        return height;
    }

    public WindowSettings setHeight(double height) {
        this.height = height;
        return this;
    }

    public String getTitle() {
        return title;
    }

    public WindowSettings setTitle(String title) {
        this.title = title;
        return this;
    }





    public boolean isResizeable() {
        return resizeable;
    }

    public WindowSettings setResizeable(boolean resizeable) {
        this.resizeable = resizeable;
        return this;
    }

    public boolean isFullscreen() {
        return fullscreen;
    }

    public WindowSettings setFullscreen(boolean fullscreen) {
        this.fullscreen = fullscreen;
        return this;
    }

    public boolean isAlwaysOnTop() {
        return alwaysOnTop;
    }

    public WindowSettings setAlwaysOnTop(boolean alwaysOnTop) {
        this.alwaysOnTop = alwaysOnTop;
        return this;
    }

    public boolean isMaximized() {
        return maximized;
    }

    public WindowSettings setMaximized(boolean maximized) {
        this.maximized = maximized;
        return this;
    }

    public double getOpacity() {
        return opacity;
    }

    public WindowSettings setOpacity(double opacity) {
        this.opacity = opacity;
        return this;
    }

    public Double getMaxWidth() {
        return maxWidth;
    }

    public WindowSettings setMaxWidth(Double maxWidth) {
        this.maxWidth = maxWidth;
        return this;
    }

    public Double getMaxHeight() {
        return maxHeight;
    }

    public WindowSettings setMaxHeight(Double maxHeight) {
        this.maxHeight = maxHeight;
        return this;
    }

    public Double getMinWidth() {
        return minWidth;
    }

    public WindowSettings setMinWidth(Double minWidth) {
        this.minWidth = minWidth;
        return this;
    }

    public Double getMinHeight() {
        return minHeight;
    }

    public WindowSettings setMinHeight(Double minHeight) {
        this.minHeight = minHeight;
        return this;
    }
}
