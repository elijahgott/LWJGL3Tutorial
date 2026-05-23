import engine.io.Input;
import engine.io.Window;
import org.lwjgl.glfw.GLFW;

public class Main implements Runnable {
    public Thread game;

    public Window window;
    public final int WIDTH = 1280, HEIGHT = 720;

    public void start(){
        game = new Thread(this, "game");
        game.start();
    }

    public void init(){
        // set up game objects
        System.out.println("init game");
        window = new Window(WIDTH, HEIGHT, "Game");
        window.setBackgroundColor(1.0F,  1.0F, 1.0F);
        window.create();
    }

    public void run(){
        init();

        // game loop
        while(! window.shouldClose()){
            update();
            render();
        }

        window.destroy();

    }

    private void update(){
//        System.out.println("update game");
        window.update();

        // close on ESC
        if(Input.isKeyDown(GLFW.GLFW_KEY_ESCAPE)){
            GLFW.glfwSetWindowShouldClose(window.getWindow(), true);
            return;
        }

        // toggle full screen on F11
        if(Input.isKeyDown(GLFW.GLFW_KEY_F11)){
            window.setFullScreen(!window.getIsFullScreen());
        }

        // print mouse position
        if(Input.isMouseButtonDown(GLFW.GLFW_MOUSE_BUTTON_LEFT)){
            System.out.println("(" + window.input.getMouseX() + ", " + window.input.getMouseY() + ")");
        }
    }

    private void render(){
//        System.out.println("render game");
        window.render();
    }

    public static void main(String[] args) {
        new Main().start();
    }
}
