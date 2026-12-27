package us.m0vy.moondlc.m0vyguard;

import java.util.List;
import net.minecraft.util.Identifier;

public class GifTexture {
    public final Identifier identifier;
    public final GifMetadata gifMetadata;
    public final int gifFrameCount;
    public final int nativeImageCount;
    public Identifier globalAnimationAtlasTexture;
    public List list;

    public GifTexture(Identifier identifier, GifMetadata gifMetadata, int gifFrameCount, int nativeImageCount, Identifier globalAnimationAtlasTexture) {
        this.identifier = identifier;
        this.gifMetadata = gifMetadata;
        this.gifFrameCount = gifFrameCount;
        this.nativeImageCount = nativeImageCount;
        this.globalAnimationAtlasTexture = globalAnimationAtlasTexture;
    }

    public TextureRegion computeTextureRegion(int frame) {
        return this.list != null && frame >= 0 && frame < this.list.size() ? (TextureRegion)this.list.get(frame) : null;
    }
}
