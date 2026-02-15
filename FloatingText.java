import java.awt.Color;

public class FloatingText {
    public double x, y, z; // posición en el mundo 3D
    public String text;
    public Color color;

    public FloatingText(double x, double y, double z, String text, Color color) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.text = text;
        this.color = color;
    }
}
