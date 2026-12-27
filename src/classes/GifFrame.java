package us.m0vy.moondlc.m0vyguard;

import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;

public class GifFrame {
    public final Identifier identifier;
    public final int i;
    public final NativeImage nativeImage;

    public GifFrame(Identifier identifier, int i, NativeImage nativeImage) {
        this.identifier = identifier;
        this.i = i;
        this.nativeImage = nativeImage;
    }
}
