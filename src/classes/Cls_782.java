package us.m0vy.moondlc.m0vyguard;

import com.google.gson.annotations.SerializedName;
import java.io.InputStream;

public final class Cls_782 {
    @SerializedName("unicode1")
    private int leftChar;
    @SerializedName("unicode2")
    private int rightChar;
    private float advance;



    public float advance() {
        return this.advance;
    }

    public int rightChar() {
        return this.rightChar;
    }

    public int leftChar() {
        return this.leftChar;
    }
}
