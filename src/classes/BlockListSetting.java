package us.m0vy.moondlc.m0vyguard;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

public class BlockListSetting extends AbstractSetting {
    private final List<String> strings = new ArrayList<>();
    private final List list = new ArrayList();

    public BlockListSetting(SettingContainer container, String text) {
        super(container, text);
    }

    public BlockListSetting(SettingContainer container, String text, BooleanSupplier condition) {
        super(container, text, condition);
    }

    @Override
    public void load(JsonElement json) {
        this.strings.clear();
        this.list.clear();
        if (json.isJsonArray()) {
            for (JsonElement jsonElement : json.getAsJsonArray()) {
                String id = jsonElement.getAsString();
                this.strings.add(id);
                Block block = (Block)Registries.BLOCK.get(Identifier.of(id));
                if (block != null) {
                    this.list.add(block);
                }
            }
        }
    }

    @Override
    public JsonElement save() {
        JsonArray jsonArray = new JsonArray();

        for (String string : this.strings) {
            jsonArray.add(new JsonPrimitive(string));
        }

        return jsonArray;
    }

    public BlockListSetting findBlockListSetting(Block... blocks) {
        for (Block block : blocks) {
            this.add(block);
        }

        return this;
    }

    public void remove(Block block) {
        String id = Registries.BLOCK.getId(block).toString();
        this.strings.remove(id);
        this.list.remove(block);
    }

    public List getBlocks() {
        if (this.list.isEmpty() && !this.strings.isEmpty()) {
            for (String id : this.strings) {
                Block block = (Block)Registries.BLOCK.get(Identifier.of(id));
                if (block != null && !this.list.contains(block)) {
                    this.list.add(block);
                }
            }
        }

        return this.list;
    }

    public void add(Block block) {
        String id = Registries.BLOCK.getId(block).toString();
        if (!this.strings.contains(id)) {
            this.strings.add(id);
            this.list.add(block);
        }
    }

    public boolean contains(Block block) {
        String id = Registries.BLOCK.getId(block).toString();
        return this.strings.contains(id);
    }
}
