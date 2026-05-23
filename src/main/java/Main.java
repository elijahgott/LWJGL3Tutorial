import engine.graphics.Mesh;
import engine.graphics.Renderer;
import engine.graphics.Vertex;
import engine.io.Input;
import engine.io.Window;
import engine.maths.Vector3f;
import org.lwjgl.glfw.GLFW;

public class Main implements Runnable {
    public Thread game;

    public Window window;
    public final int WIDTH = 1280, HEIGHT = 720;

    public Renderer renderer;

    public Mesh mesh = new Mesh(new Vertex[]{
            new Vertex(new Vector3f(-0.5f, 0.5f, 0.0f)), // top left
            new Vertex(new Vector3f(0.5f, 0.5f, 0.0f)), // top right
            new Vertex(new Vector3f(0.5f, -0.5f, 0.0f)), // bottom right
            new Vertex(new Vector3f(-0.5f, -0.5f, 0.0f)), // bottom left
    }, new int[]{
            0, 1, 2,
            0, 2, 3
    });

    public void start(){
        game = new Thread(this, "game");
        game.start();
    }

    public void init(){
        window = new Window(WIDTH, HEIGHT, "Game");
        window.setBackgroundColor(0.25F,  0.0F, 0.0F);
        window.create();

        renderer = new Renderer();

        mesh.create();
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
        renderer.renderMesh(mesh);
        window.render();
    }

    public static void main(String[] args) {
        new Main().start();
    }
}
