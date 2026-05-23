package engine.io;

import engine.maths.Vector3f;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.glfw.GLFWWindowSizeCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;

public class Window {
    private String title;
    private int width, height;
    private long window;
    private int[] windowPosX = new int[1];
    private int[] windowPosY = new int[1];

    public Input input;

    // opengl colors
    private Vector3f backgroundColor = new  Vector3f(0.0f, 0.0f, 0.0f);

    // window callback
    private GLFWWindowSizeCallback windowSizeCallback;
    private boolean isResized = false;
    private boolean isFullScreen = false;

    // count fps
    private static int frames;
    private static long time;

    public Window(int width, int height, String title){
        this.title = title;

        this.width = width;
        this.height = height;
    }

    public void create(){
        if(! GLFW.glfwInit()){
            System.err.println("ERROR: GLFW failed to initialize!");
            return;
        }
        input = new Input();

        window = GLFW.glfwCreateWindow(width, height, title, isFullScreen ? GLFW.glfwGetPrimaryMonitor() : 0, 0);
        if(window == 0){
            System.err.println("ERROR: Failed to create window!");
            return;
        }

        GLFWVidMode videoMode = GLFW.glfwGetVideoMode(GLFW.glfwGetPrimaryMonitor());
        windowPosX[0] = (videoMode.width() - width) / 2;
        windowPosY[0] = (videoMode.height() - height) / 2;
        GLFW.glfwSetWindowPos(window, windowPosX[0], windowPosY[0]);
        GLFW.glfwMakeContextCurrent(window); // glfw edits window
        GL.createCapabilities();

        // depth test for 3d
        GL11.glEnable(GL11.GL_DEPTH_TEST);

        createCallbacks();

        GLFW.glfwShowWindow(window);

        GLFW.glfwSwapInterval(1); // vsync?

        time = System.currentTimeMillis();
    }

    private void createCallbacks(){
        windowSizeCallback = new GLFWWindowSizeCallback() {
            @Override
            public void invoke(long window, int w, int h) {
                width = w;
                height = h;
                isResized = true;
            }
        };

        // set input callbacks
        GLFW.glfwSetKeyCallback(window, input.getKeyCallback());
        GLFW.glfwSetCursorPosCallback(window, input.getCursorPosCallback());
        GLFW.glfwSetMouseButtonCallback(window, input.getMouseButtonCallback());
        GLFW.glfwSetScrollCallback(window, input.getScrollCallback());
        GLFW.glfwSetWindowSizeCallback(window, windowSizeCallback);
    }

    public void update(){
        if(isResized){
            GL11.glViewport(0, 0, width, height);
            isResized = false;
        }

        // background color
        GL11.glClearColor(backgroundColor.getX(), backgroundColor.getY(), backgroundColor.getZ(), 1.0F);
        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);

        GLFW.glfwPollEvents(); // get all callbacks connected to window

        // print fps
        frames++;
        if(System.currentTimeMillis() > time + 1000){
            GLFW.glfwSetWindowTitle(window, title + " | " + frames + " FPS");
            time = System.currentTimeMillis();
            frames = 0;
        }
    }

    public void render(){
        GLFW.glfwSwapBuffers(window);
    }

    public boolean shouldClose(){
        return GLFW.glfwWindowShouldClose(window);
    }

    public void destroy(){
        input.destroy();
        windowSizeCallback.free();
        GLFW.glfwWindowShouldClose(window);
        GLFW.glfwDestroyWindow(window);
        GLFW.glfwTerminate();
    }

    public long getWindow(){
        return window;
    }

    public void setBackgroundColor(float red, float green, float blue){
        backgroundColor.set(red, green, blue);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWindow(long window) {
        this.window = window;
    }

    public boolean getIsFullScreen() {
        return isFullScreen;
    }

    public void setFullScreen(boolean fullScreen) {
        isFullScreen = fullScreen;
        isResized = true;

        // fullscreen
        if(isFullScreen){
            GLFW.glfwGetWindowPos(window, windowPosX, windowPosY);
            GLFW.glfwSetWindowMonitor(window, GLFW.glfwGetPrimaryMonitor(), 0, 0, width, height, 0);
        }
        else{
            // not fullscreen
            GLFW.glfwSetWindowMonitor(window, 0, windowPosX[0], windowPosY[0], width, height, 0);
        }
    }

    public boolean getIsResized() {
        return isResized;
    }

    public void setResized(boolean resized) {
        isResized = resized;
    }
}
