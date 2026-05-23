package engine.graphics;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;

public class Renderer {
    public void renderMesh(Mesh mesh) {
        // bind and unbind vao
        GL30.glBindVertexArray(mesh.getVAO());
        GL30.glEnableVertexAttribArray(0);
        // bind and unbind ibo
        GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, mesh.getIBO());
        GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);

        // draw
        GL11.glDrawElements(GL11.GL_TRIANGLES, mesh.getIndices().length, GL11.GL_UNSIGNED_INT, 0);

        // kill.
        GL30.glDisableVertexAttribArray(0);
        GL30.glBindVertexArray(0);
    }
}
