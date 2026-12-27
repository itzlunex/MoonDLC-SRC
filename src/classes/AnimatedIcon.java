package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public class AnimatedIcon {
    private final GifTexture gifTexture;
    private final Timer timer;
    private int frame = 0;
    private boolean id_6087 = true;
    private boolean id_3960 = false;
    private boolean id_6088 = false;

    public AnimatedIcon(Identifier identifier) {
        if (!identifier.getPath().startsWith("textures/")) {
            identifier = Identifier.of(identifier.getNamespace(), "textures/" + identifier.getPath());
        }

        this.gifTexture = GifTextureAtlas.findGifTexture(identifier);
        this.timer = new Timer();
    }

    public Identifier getIdentifier() {
        return this.gifTexture != null ? this.gifTexture.globalAnimationAtlasTexture : null;
    }

    public void id_2536() {
        if (this.gifTexture != null && this.id_6087 && !this.id_3960) {
            long milliseconds = this.gifTexture.gifMetadata.id_6090();
            if (this.timer.hasElapsed(milliseconds)) {
                this.id_6091();
                this.timer.reset();
            }
        }
    }

    public void id_6092() {
        this.id_6087 = false;
        this.frame = 0;
        this.id_3960 = false;
        this.id_6088 = false;
        this.timer.reset();
    }

    public GifMetadata getGifMetadata() {
        return this.gifTexture != null ? this.gifTexture.gifMetadata : null;
    }

    public boolean Cls_611() {
        return this.id_6087;
    }

    public void id_6094() {
        this.frame = 0;
        this.id_6087 = true;
        this.id_3960 = false;
        this.id_6088 = true;
        this.timer.reset();
    }

    public void updateFrame(int frame) {
        if (this.gifTexture != null && frame >= 0 && frame < this.gifTexture.nativeImageCount) {
            this.frame = frame;
            this.id_3960 = false;
        }
    }

    private void id_6091() {
        if (this.gifTexture == null) {
            return;
        }
        this.frame++;
        if (this.frame >= this.gifTexture.nativeImageCount) {
            if (this.id_6088) {
                this.frame = this.gifTexture.nativeImageCount - 1;
                this.id_3960 = true;
                this.id_6088 = false;
            } else if (this.gifTexture.gifMetadata.id_6095()) {
                this.frame = 0;
            } else {
                this.frame = this.gifTexture.nativeImageCount - 1;
                this.id_3960 = true;
            }
        }
    }

    public void id_6096() {
        this.id_6087 = false;
    }

    public boolean id_6097() {
        return this.id_3960;
    }

    public int getFrame() {
        return this.frame;
    }

    public void reset() {
        this.id_6087 = true;
        this.id_3960 = false;
        this.id_6088 = false;
    }

    public TextureRegion getTextureRegion() {
        if (this.gifTexture == null) {
            return null;
        }
        if (this.id_6087 && !this.id_3960) {
            this.id_2536();
            return this.gifTexture.computeTextureRegion(this.frame);
        } else {
            return this.gifTexture.computeTextureRegion(this.frame);
        }
    }
}
