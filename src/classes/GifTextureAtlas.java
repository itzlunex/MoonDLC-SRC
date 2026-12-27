package us.m0vy.moondlc.m0vyguard;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import org.slf4j.Logger;
import us.movy.moondlc.mixin.accessors.NativeImageAccessor;

public class GifTextureAtlas {
    private static Logger atlas = org.slf4j.LoggerFactory.getLogger("moondlc/atlas");
    private static List<GifTextureAtlas> gifTextureAtlases = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final Map<Identifier, GifTexture> gifTextureMap = new HashMap<>();
    private final List<GifFrame> gifFrames = new ArrayList<>();
    private Identifier globalAnimationAtlasTexture;
    private boolean id_1244 = false;
    private final int width;
    private final int height;

    private GifTextureAtlas(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public static GifTextureAtlas create(int width, int height) {
        for (GifTextureAtlas gifTextureAtlas : gifTextureAtlases) {
            if (gifTextureAtlas.width == width && gifTextureAtlas.height == height && !gifTextureAtlas.id_5557()) {
                return gifTextureAtlas;
            }
        }

        GifTextureAtlas gifTextureAtlas = new GifTextureAtlas(width, height);
        gifTextureAtlases.add(gifTextureAtlas);
        return gifTextureAtlas;
    }

    public void id_5558(Identifier id) {
        try {
            InputStream resourceAsStream = null;

            try {
                ResourceManager resourceManager = MinecraftClient.getInstance() != null ? MinecraftClient.getInstance().getResourceManager() : null;
                if (resourceManager != null) {
                    Optional resource = resourceManager.getResource(id);
                    if (resource.isPresent()) {
                        resourceAsStream = ((Resource)resource.get()).getInputStream();
                    }
                }
            } catch (Throwable throwable) {
            }

            if (resourceAsStream == null) {
                String text = "assets/" + id.getNamespace() + "/" + id.getPath();
                resourceAsStream = GifTextureAtlas.class.getClassLoader().getResourceAsStream(text);
                if (resourceAsStream == null) {
                    resourceAsStream = GifTextureAtlas.class.getResourceAsStream("/" + text);
                }

                if (resourceAsStream == null
                    && Thread.currentThread().getContextClassLoader()
                        != null) {
                    resourceAsStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(text);
                }
            }

            if (resourceAsStream == null) {
                throw new RuntimeException("File not found: " + id);
            }

            GifMetadata gifMetadata = null;
            ArrayList<NativeImage> nativeImages = new ArrayList<>();

            try (
                InputStream resourceAsStream2 = resourceAsStream;
                ZipInputStream zipInputStream = new ZipInputStream(resourceAsStream2);
            ) {
                TreeMap<String, byte[]> bytesMap = new TreeMap<>();

                ZipEntry nextEntry;
                while ((nextEntry = zipInputStream.getNextEntry()) != null) {
                    String name = nextEntry.getName();
                    if ("meta.json".equals(name)) {
                        ByteArrayOutputStream output = new ByteArrayOutputStream();
                        byte[] bytes = new byte[1024];

                        int var28;
                        while ((var28 = zipInputStream.read(bytes)) > 0) {
                            output.write(bytes, 0, var28);
                        }

                        String output2 = output.toString(StandardCharsets.UTF_8);
                        gifMetadata = GifMetadata.create(output2);
                    } else if (name.startsWith("frames/") && name.endsWith(".png")) {
                        ByteArrayOutputStream output = new ByteArrayOutputStream();
                        byte[] bytes = new byte[1024];

                        int var12;
                        while ((var12 = zipInputStream.read(bytes)) > 0) {
                            output.write(bytes, 0, var12);
                        }

                        bytesMap.put(name, output.toByteArray());
                    }

                    zipInputStream.closeEntry();
                }

                for (byte[] bytes : bytesMap.values()) {
                    NativeImage nativeImage = NativeImage.read(new ByteArrayInputStream(bytes));
                    nativeImages.add(nativeImage);
                }
            }

            if (gifMetadata == null) {
                throw new RuntimeException("meta.json not found in " + id);
            }

            if (nativeImages.isEmpty()) {
                throw new RuntimeException("No frames for animation " + id);
            }

            if (((NativeImage)nativeImages.get(0)).getWidth() == this.width && ((NativeImage)nativeImages.get(0)).getHeight() == this.height) {
                this.id_5559(id, gifMetadata, nativeImages);
            } else {
                throw new RuntimeException(
                    String.format(
                        "Frame size of animation %s (%dx%d) does not match the size of this atlas (%dx%d)",
                        id,
                        ((NativeImage)nativeImages.get(0)).getWidth(),
                        ((NativeImage)nativeImages.get(0)).getHeight(),
                        this.width,
                        this.height
                    )
                );
            }
        } catch (Exception exception) {
            throw new RuntimeException("Error loading animation from " + id, exception);
        }
    }

    public void updateGlobalAnimationAtlasTexture() {
        if (this.id_1244) {
            atlas.warn("Atlas is already built!");
        } else if (this.gifFrames.isEmpty()) {
            atlas.warn("No frames to build atlas!");
        } else {
            int gifFrameCount = this.gifFrames.size();
            int var2 = (int)Math.ceil(Math.sqrt(gifFrameCount));
            int var3 = (int)Math.ceil((double)gifFrameCount / var2);
            int width = var2 * this.width;
            int height = var3 * this.height;
            NativeImage nativeImage = new NativeImage(width, height, false);

            for (int i = 0; i < width; i++) {
                for (int j = 0; j < height; j++) {
                    ((NativeImageAccessor)(Object)nativeImage).invokeSetColor(i, j, 0);
                }
            }

            for (int i = 0; i < gifFrameCount; i++) {
                int var22 = i % var2;
                int var9 = i / var2;
                int var10 = var22 * this.width;
                int var11 = var9 * this.height;
                NativeImage nativeImage2 = ((GifFrame)this.gifFrames.get(i)).nativeImage;

                for (int j = 0; j < this.width; j++) {
                    for (int k = 0; k < this.height; k++) {
                        ((NativeImageAccessor)(Object)nativeImage).invokeSetColor(var10 + j, var11 + k, ((NativeImageAccessor)(Object)nativeImage2).invokeGetColor(j, k));
                    }
                }
            }

            this.globalAnimationAtlasTexture = Identifier.of("moondlc", "global_animation_atlas_" + this.width + "x" + this.height);
            NativeImageBackedTexture nativeImageBackedTexture = new NativeImageBackedTexture(nativeImage);
            MinecraftClient.getInstance().getTextureManager().registerTexture(this.globalAnimationAtlasTexture, nativeImageBackedTexture);

            for (GifTexture gifTexture : this.gifTextureMap.values()) {
                gifTexture.globalAnimationAtlasTexture = this.globalAnimationAtlasTexture;
                ArrayList list = new ArrayList();

                for (int i = 0; i < gifTexture.nativeImageCount; i++) {
                    int var27 = gifTexture.gifFrameCount + i;
                    int var28 = var27 % var2;
                    int var29 = var27 / var2;
                    float u = (float)var28 / var2;
                    float v = (float)var29 / var3;
                    float u2 = (float)(var28 + 1) / var2;
                    float v2 = (float)(var29 + 1) / var3;
                    TextureRegion textureRegion = new TextureRegion(this.globalAnimationAtlasTexture, u, v, u2, v2, this.width, this.height);
                    list.add(textureRegion);
                }

                gifTexture.list = list;
            }

            this.id_1244 = true;
            atlas.info("Atlas {}x{} built with {} animations and {} frames", new Object[]{this.width, this.height, this.gifTextureMap.size(), gifFrameCount});
        }
    }

    public void id_5559(Identifier id, GifMetadata gifMetadata, List<NativeImage> nativeImages) {
        if (this.id_1244) {
            throw new RuntimeException("Atlas is already built! Register animations before calling buildAtlas()");
        }

        if (nativeImages.isEmpty()) {
            atlas.warn("Empty animation: {}", id);
        } else {
            for (NativeImage nativeImage : nativeImages) {
                if (nativeImage.getWidth() != this.width || nativeImage.getHeight() != this.height) {
                    throw new RuntimeException(
                        String.format(
                            "Frame size of animation %s (%dx%d) does not match the size of this atlas (%dx%d)",
                            id,
                            nativeImage.getWidth(),
                            nativeImage.getHeight(),
                            this.width,
                            this.height
                        )
                    );
                }
            }

            int gifFrameCount = this.gifFrames.size();

            for (int i = 0; i < nativeImages.size(); i++) {
                this.gifFrames.add(new GifFrame(id, i, (NativeImage)nativeImages.get(i)));
            }

            GifTexture gifTexture = new GifTexture(id, gifMetadata, gifFrameCount, nativeImages.size(), null);
            this.gifTextureMap.put(id, gifTexture);
            atlas.info("Registered animation {} with {} frames in atlas {}x{}", new Object[]{id, nativeImages.size(), this.width, this.height});
        }
    }

    public boolean id_5557() {
        return this.id_1244;
    }

    public static GifTexture findGifTexture(Identifier identifier) {
        for (GifTextureAtlas gifTextureAtlas : gifTextureAtlases) {
            GifTexture gifTextureMap = (GifTexture)gifTextureAtlas.gifTextureMap.get(identifier);
            if (gifTextureMap != null) {
                return gifTextureMap;
            }
        }

        return null;
    }

    public Identifier getGlobalAnimationAtlasTexture() {
        return this.globalAnimationAtlasTexture;
    }

    public void id_5567() {
        if (this.globalAnimationAtlasTexture != null) {
            MinecraftClient.getInstance().getTextureManager().destroyTexture(this.globalAnimationAtlasTexture);
        }

        for (GifFrame gifFrame : this.gifFrames) {
            try {
                gifFrame.nativeImage.close();
            } catch (Exception exception) {
            }
        }

        this.gifTextureMap.clear();
        this.gifFrames.clear();
        this.id_1244 = false;
    }

    public static void id_5568() {
        for (GifTextureAtlas gifTextureAtlas : gifTextureAtlases) {
            gifTextureAtlas.id_5567();
        }

        gifTextureAtlases.clear();
    }
}
