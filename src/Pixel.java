/*
* The Pixel class represents an RGB pixel.
* We use `int` as the data type to back up every
* color channel.
*/
public class Pixel {
    private int r;
    private int g;
    private int b;

public Pixel(int r, int g, int b) {
    this.r = r;
    this.g = g;
    this.b = b;
}

public int getR() {
    return this.r;

}

public int getG() {
    return this.g;

}

public int getB() {
    return this.b;

}


}

