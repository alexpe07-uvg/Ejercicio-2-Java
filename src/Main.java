public class Main {
    public static void main(String[] args) {
        // cargar imagen
        Image image = ImageUtils.load("data/input.png");

        // Apply requested filter
        ImageEditor editor = new ImageEditor(image);
        Image negative = editor.negative();
        Image grayscale = editor.grayscale();
        Image keepOnlyChannel =editor.keepOnlyChannel(0);
        Image keepOnlyChannel1 =editor.keepOnlyChannel(1);
        Image keepOnlyChannel2 =editor.keepOnlyChannel(2);
        Image brightness_NoClamp = editor.brightness(50);
        Image brightness_ClampBrighter = editor.brightness(290);
        Image brightness_ClampDarker = editor.brightness(-290);
        Image black_and_white128 = editor.blackAndWhite(128);
        Image black_and_white60 = editor.blackAndWhite(60);
        Image black_and_white200 = editor.blackAndWhite(200);
        Image mirrorHorizontal = editor.mirrorHorizontal();
        Image rotate =  editor.rotate90();



        // Save transformed image.
        ImageUtils.save(negative, "data/negative.png");
        ImageUtils.save(grayscale, "data/grayscale.png");
        ImageUtils.save(keepOnlyChannel, "data/keepOnlyChannel0.png");
        ImageUtils.save(keepOnlyChannel1, "data/keepOnlyChannel1.png");
        ImageUtils.save(keepOnlyChannel2, "data/keepOnlyChannel2.png");
        ImageUtils.save(brightness_NoClamp, "data/brightness_NoClamp.png");
        ImageUtils.save(brightness_ClampBrighter, "data/brightness_ClampBrighter.png");
        ImageUtils.save(brightness_ClampDarker, "data/brightness_ClampDarker.png");
        ImageUtils.save(black_and_white128, "data/black_and_white128.png");
        ImageUtils.save(black_and_white60, "data/black_and_white60.png");
        ImageUtils.save(black_and_white200, "data/black_and_white200.png");
        ImageUtils.save(mirrorHorizontal, "data/mirrorHorizontal.png");
        ImageUtils.save(rotate, "data/rotate90.png");
      
    }
}
