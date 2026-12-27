package us.m0vy.moondlc.m0vyguard;

import net.minecraft.util.Identifier;

public enum ParticleTexture {
    id_2752(Identifier.of("moondlc", "images/particles/star.png")),
    Cls_739(Identifier.of("moondlc", "images/particles/heart.png")),
    id_2753(Identifier.of("moondlc", "images/particles/bloom.png")),
    id_2754(Identifier.of("moondlc", "images/particles/snowflake.png")),
    id_2755(Identifier.of("moondlc", "images/particles/spark.png")),
    id_2756(Identifier.of("moondlc", "images/particles/rhombus.png")),
    id_0737(Identifier.of("moondlc", "images/particles/glow.png"));

    public final Identifier identifier;
    private static final ParticleTexture[] VALUES = $values();

    ParticleTexture(Identifier identifier) {
        this.identifier = identifier;
    }

    private static ParticleTexture[] $values() {
        ParticleTexture[] particleTextures = new ParticleTexture[7];
        particleTextures[0] = id_2752;
        particleTextures[1] = Cls_739;
        particleTextures[2] = id_2753;
        particleTextures[3] = id_2754;
        particleTextures[4] = id_2755;
        particleTextures[5] = id_2756;
        particleTextures[6] = id_0737;
        return particleTextures;
    }
}
