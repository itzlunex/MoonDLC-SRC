package us.m0vy.moondlc.m0vyguard;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.gui.screen.Screen;

public class MenuSearchBar extends UiBounds implements ClientAccess {
    public static MenuSearchBar instance;
    private final HashMap map = new HashMap();
    private final List<SearchBarCharacter> characters = new ArrayList<>();
    private final SizedFont font;
    private String text2 = "";
    private String text = "";
    private final Animation animation = new Animation(300L, 0.0F, Easing.EASE_IN_OUT);
    private boolean focused;
    private final Animation animation2 = new Animation(300L, 0.0F, Easing.OVERSHOOT_STRONG);
    private int cursorPosition;
    private SearchBarSelection selection;
    private float target2 = 0.0F;
    private float target22 = 0.0F;
    private int cursorPosition2 = -1;
    private long lastTime = 0L;
    private int id_0208 = 0;
    private final Timer timer = new Timer();
    private String text3 = "";
    private String text4 = "";
    private Map<String, Object> map2 = new HashMap<>();
    private String text5 = "";
    private float id_0214;
    private final Timer timer2 = new Timer();
    private float alpha = 1.0F;
    private ClientColor black = ClientColor.BLACK;

    public MenuSearchBar(SizedFont font) {
        this.font = font;
    }

    public void insertText(String clipboard) {
        if (clipboard != null) {
            for (char character : clipboard.toCharArray()) {
                this.updateInstance(character);
            }
        }
    }

    private String getBuilder() {
        StringBuilder builder = new StringBuilder();
        boolean var2 = false;

        for (SearchBarCharacter searchBarCharacter : this.characters) {
            if (this.characters.indexOf(searchBarCharacter) == this.selection.getStart()) {
                var2 = true;
            }

            if (this.characters.indexOf(searchBarCharacter) == this.selection.getEnd()) {
                var2 = false;
            }

            if (var2) {
                builder.append(searchBarCharacter.character);
            }
        }

        return builder.toString();
    }

    private void deleteSelection() {
        if (this.selection != null) {
            for (SearchBarCharacter searchBarCharacter : this.getSearchBarCharacters()) {
                searchBarCharacter.id_0225 = true;
            }

            this.cursorPosition = this.selection.getStart();
            this.selection = null;
        }
    }

    private static boolean id_0226(SearchBarCharacter searchBarCharacter) {
        return searchBarCharacter.animation.getValue() == 0.0F && searchBarCharacter.id_0225;
    }

    public void updateInstance(char character) {
        this.deleteSelection();
        this.characters.add((int)MathHelper.clamp(this.cursorPosition, 0L, Math.max(0, this.characters.size())), new SearchBarCharacter(character));
        this.updateCursorPosition(1);
        instance = this;
    }

    @Override
    public void onMouseClicked(double mouseX, double mouseY, MouseButton button) {
        if (this.isHovered(mouseX, mouseY)) {
            if (button == MouseButton.LEFT) {
                long now = System.currentTimeMillis();
                if (now - this.lastTime < 500L) {
                    this.id_0208++;
                } else {
                    this.id_0208 = 1;
                }

                this.lastTime = now;
                this.focused = true;
                float var8 = 0.0F;
                int cursorPosition = this.characters.size();

                for (SearchBarCharacter searchBarCharacter : this.characters) {
                    String text = String.valueOf(searchBarCharacter.character);
                    if (mouseX < this.x + this.id_0214 + var8 + this.font.getWidth(text) + this.font.getWidth(text) / 2.0F) {
                        cursorPosition = this.characters.indexOf(searchBarCharacter);
                        break;
                    }

                    var8 += this.font.getWidth(text);
                }

                this.cursorPosition = cursorPosition;
                if (this.id_0208 == 2) {
                    this.id_0235();
                    this.cursorPosition2 = -1;
                } else {
                    this.selection = null;
                    this.cursorPosition2 = this.cursorPosition;
                }
            }
        } else {
            this.focused = false;
        }
    }

    public void setFocused(boolean focused) {
        this.focused = focused;
    }

    private void updateCursorPosition(int var1) {
        this.cursorPosition = MathHelper.clamp(this.cursorPosition + var1, 0, this.characters.size());
        this.timer.reset();
    }

    @Override
    protected void draw(UiDrawContext context) {
        float var2 = 0.0F;
        float target2 = 0.0F;
        float target = 0.0F;
        float var5 = this.height / 2.0F - this.font.getHeight() / 2.0F;
        float width = this.font.getHeight() / 8.0F;
        this.characters.removeIf(MenuSearchBar::id_0226);
        this.animation.animate(this.focused);
        if (this.selection != null && this.selection.getStart() == this.selection.getEnd()) {
            this.selection = null;
        }

        if (this.cursorPosition2 != -1) {
            this.timer.reset();
            int cursorPosition = -1;
            float var8 = 0.0F;

            for (SearchBarCharacter searchBarCharacter : this.characters) {
                String text = String.valueOf(searchBarCharacter.character);
                if (context.getMouseX() < this.x + this.id_0214 + var8 + this.font.getWidth(text) + this.font.getWidth(text) / 2.0F) {
                    cursorPosition = this.characters.indexOf(searchBarCharacter);
                    break;
                }

                var8 += this.font.getWidth(text);
            }

            if (cursorPosition == -1) {
                cursorPosition = this.characters.size();
            }

            if (cursorPosition != this.cursorPosition2) {
                this.selection = new SearchBarSelection(cursorPosition > this.cursorPosition2, Math.min(this.cursorPosition2, cursorPosition), Math.max(this.cursorPosition2, cursorPosition));
                this.cursorPosition = cursorPosition;
            } else {
                if (this.selection != null) {
                    this.cursorPosition = this.selection.getStart();
                }

                this.selection = null;
            }
        }

        if (this.isHovered(context)) {
            CursorManager.setCursor(CursorType.TEXT);
        }

        this.id_0243();
        ScissorStack.push(context.getContext(), this.x, this.y, this.width, this.height);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, this.alpha);
        context.drawRect(
            this.x + this.id_0214 + var5 + this.target2,
            this.y + var5 - 1.0F,
            this.target22 - this.target2,
            this.font.getHeight() + 2.0F,
            ClientColor.COLOR2.interpolate(new ClientColor(76.0F, 99.0F, 122.0F), 0.7F).withAlpha(255.0F * this.animation.getValue() * this.alpha)
        );
        this.target2 = 0.0F;
        this.target22 = 0.0F;
        MsdfTextBuffer msdfTextBuffer = new MsdfTextBuffer(VertexFormats.POSITION_TEXTURE_COLOR, this.font.getFont());
        if (this.characters.isEmpty()) {
            context.drawText(
                this.font, this.text3, this.x + var2 + var5, this.y + var5 - 2.0F * this.animation.getValue(), this.black.multiplyAlpha(0.75F * (1.0F - this.animation.getValue()) * this.alpha)
            );
        }

        if (!this.text5.isEmpty() && this.text5.toLowerCase().startsWith(this.text.toLowerCase()) && !this.text.isEmpty()) {
            context.drawText(
                this.font,
                this.text + this.text5.substring(this.text.length()),
                this.x + var2 + var5,
                this.y + var5,
                this.black.withAlpha(150.0F * this.animation.getValue() * this.alpha)
            );
        }

        for (SearchBarCharacter searchBarCharacter : this.characters) {
            String text = String.valueOf(searchBarCharacter.character);
            searchBarCharacter.animation.setDuration(200L);
            searchBarCharacter.animation.animate(!searchBarCharacter.id_0225);
            context.drawText(
                this.font,
                text,
                this.x + var2 + var5 + this.id_0214,
                this.y + var5 + 2.0F - 2.0F * searchBarCharacter.animation.getValue(),
                this.black.withAlpha(255.0F * searchBarCharacter.animation.getValue() * this.alpha)
            );
            var2 += this.font.getWidth(text) * searchBarCharacter.animation.getValue();
            target2 += this.font.getWidth(text);
            if (this.characters.indexOf(searchBarCharacter) == this.cursorPosition - 1) {
                target = target2;
            }

            if (this.selection != null) {
                if (this.characters.indexOf(searchBarCharacter) == this.selection.getStart() - 1) {
                    this.target2 = target2;
                }

                if (this.characters.indexOf(searchBarCharacter) == this.selection.getEnd() - 1) {
                    this.target22 = target2;
                }
            }
        }

        msdfTextBuffer.flush();
        target += this.cursorPosition == this.characters.size() ? 1.0F : 0.0F;
        if (this.timer2.hasElapsed(10L)) {
            for (SearchBarCharacter searchBarCharacter : this.characters) {
                String text = String.valueOf(searchBarCharacter.character);
                if (target + var5 + this.id_0214 > this.width - 5.0F) {
                    this.id_0214 = this.id_0214 - this.font.getWidth(text);
                    this.timer2.reset();
                    break;
                }

                if (target + var5 + this.id_0214 < 5.0F) {
                    this.id_0214 = this.id_0214 + this.font.getWidth(text);
                    this.timer2.reset();
                    break;
                }
            }

            if (this.font.getWidth(this.text) < this.width - 10.0F) {
                this.id_0214 = 0.0F;
            }
        }

        this.animation2.setEasing(Easing.OVERSHOOT_MEDIUM);
        this.animation2.animateTo(target);
        WorldRenderUtil.pushRotated(
            context.getContext(),
            this.x + var5 + this.id_0214 + this.animation2.getValue() + width / 2.0F,
            this.y + var5 - 1.0F,
            MathHelper.clamp(target - this.animation2.getValue(), -20.0F, 20.0F)
        );
        context.drawRect(
            this.x + var5 + this.animation2.getValue() + this.id_0214,
            this.y + var5 - 1.0F,
            width,
            this.font.getHeight() + 2.0F,
            this.black.withAlpha((float)(200.0F * this.animation.getValue() * this.alpha * (!this.timer.hasElapsed(300L) ? 3.0 : MathUtil.fastSin(System.currentTimeMillis() / 200.0) + 2.0) / 3.0))
        );
        WorldRenderUtil.pop(context.getContext());
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        ScissorStack.pop();
    }

    public String getText() {
        return this.text;
    }

    public void setText3(String text) {
        this.text3 = text;
    }

    public void setText4(String text) {
        this.text4 = text;
    }

    private void id_0235() {
        if (!this.characters.isEmpty()) {
            int cursorPosition = this.cursorPosition;
            int cursorPosition2 = this.cursorPosition;

            for (int i = this.cursorPosition - 1; i >= 0; cursorPosition = i--) {
                SearchBarCharacter characters = (SearchBarCharacter)this.characters.get(i);
                if (characters.id_0225 || characters.character == ' ' || !Character.isLetterOrDigit(characters.character)) {
                    break;
                }
            }

            for (int cursorPosition3 = this.cursorPosition; cursorPosition3 < this.characters.size(); cursorPosition3++) {
                SearchBarCharacter characters = (SearchBarCharacter)this.characters.get(cursorPosition3);
                if (characters.id_0225 || characters.character == ' ' || !Character.isLetterOrDigit(characters.character)) {
                    break;
                }

                cursorPosition2 = cursorPosition3 + 1;
            }

            if (cursorPosition != cursorPosition2) {
                this.selection = new SearchBarSelection(true, cursorPosition, cursorPosition2);
                this.cursorPosition = cursorPosition2;
            }
        }
    }

    @Override
    public boolean onCharTyped(char character, int modifiers) {
        if (!this.focused) {
            return false;
        }

        if (character == ' ') {
            UiSounds.uiSoundInstance5.play(0.3F, 0.8F);
        } else {
            if (!this.map.containsKey(character)) {
                this.map.put(character, MathUtil.random(0.8, 1.2));
            }

            UiSounds.uiSoundInstance5.play(0.3F, (Float)this.map.get(character));
        }

        this.updateInstance(character);
        return true;
    }

    public void setMap2(Map map) {
        this.map2 = map;
    }

    public void setBlack(ClientColor black) {
        this.black = black;
    }

    public boolean isFocused() {
        return this.focused;
    }

    public void setAlpha(float alpha) {
        this.alpha = alpha;
    }

    public void reset() {
        this.characters.clear();
        this.text = "";
    }

    @Override
    public void onKeyPressed(int keyCode, int scanCode, int modifiers) {
        if (this.focused) {
            if ((keyCode == 259 || keyCode == 261) && this.selection != null) {
                this.deleteSelection();
                UiSounds.uiSoundInstance5.play(0.3F, 1.2F);
                this.updateCursorPosition(0);
            } else if (keyCode == 259 && this.cursorPosition > 0) {
                int var13 = Screen.hasControlDown() ? Math.max(1, this.id_0269(false)) : 1;

                for (int i = 0; i < var13; i++) {
                    this.updateCursorPosition(-1);
                    SearchBarCharacter searchBarCharacter = null;

                    for (SearchBarCharacter searchBarCharacter2 : this.characters) {
                        if (!searchBarCharacter2.id_0225) {
                            searchBarCharacter = searchBarCharacter2;
                        }

                        if (this.characters.indexOf(searchBarCharacter2) == this.cursorPosition) {
                            break;
                        }
                    }

                    if (searchBarCharacter != null) {
                        searchBarCharacter.id_0225 = true;
                    }
                }

                UiSounds.uiSoundInstance5.play(0.3F, 1.2F);
            } else if (keyCode == 261 && this.cursorPosition < this.characters.size()) {
                int var12 = Screen.hasControlDown() ? Math.max(1, this.id_0269(true)) : 1;

                for (int i = 0; i < var12 && this.cursorPosition < this.characters.size(); i++) {
                    for (int cursorPosition = this.cursorPosition; cursorPosition < this.characters.size(); cursorPosition++) {
                        SearchBarCharacter characters = (SearchBarCharacter)this.characters.get(cursorPosition);
                        if (!characters.id_0225) {
                            characters.id_0225 = true;
                            break;
                        }
                    }
                }

                this.updateCursorPosition(0);
                UiSounds.uiSoundInstance5.play(0.3F, 1.2F);
            } else if (keyCode == 263) {
                UiSounds.uiSoundInstance5.play(0.3F, 1.3F);
                int var4 = Screen.hasControlDown() ? Math.max(1, this.id_0269(false)) : 1;
                if (Screen.hasShiftDown()) {
                    this.updateSelection(-var4);
                } else if (this.selection != null) {
                    this.cursorPosition = this.selection.getStart();
                    this.selection = null;
                    return;
                }

                this.updateCursorPosition(-var4);
            } else if (keyCode == 262) {
                UiSounds.uiSoundInstance5.play(0.3F, 1.3F);
                int var9 = Screen.hasControlDown() ? Math.max(1, this.id_0269(true)) : 1;
                if (Screen.hasShiftDown()) {
                    this.updateSelection(var9);
                } else if (this.selection != null) {
                    this.cursorPosition = this.selection.getEnd();
                    this.selection = null;
                    return;
                }

                this.updateCursorPosition(var9);
            } else if (Screen.isSelectAll(keyCode)) {
                this.selection = new SearchBarSelection(true, 0, this.characters.size());
            } else if (Screen.isCopy(keyCode)) {
                if (this.selection != null) {
                    mc.keyboard.setClipboard(this.getBuilder());
                    return;
                }

                mc.keyboard.setClipboard(this.text);
            } else if (Screen.isCut(keyCode)) {
                if (this.selection != null) {
                    mc.keyboard.setClipboard(this.getBuilder());
                    this.deleteSelection();
                    this.updateCursorPosition(0);
                    return;
                }

                mc.keyboard.setClipboard(this.text);

                for (SearchBarCharacter searchBarCharacter : this.characters) {
                    searchBarCharacter.id_0225 = true;
                }

                this.text = "";
            } else if (Screen.isPaste(keyCode)) {
                this.insertText(mc.keyboard.getClipboard());
            } else if (keyCode == 258 || keyCode == 257) {
                for (Entry entry : this.map2.entrySet()) {
                    if (((String)entry.getKey()).toLowerCase().startsWith(this.text.toLowerCase()) && !this.text.isEmpty() && entry.getValue() != null) {
                        this.reset();
                        if (keyCode == 257) {
                            ((PopupActions)entry.getValue()).getAction().run();
                        } else {
                            ((PopupActions)entry.getValue()).getAction2().run();
                        }

                        this.focused = false;
                        return;
                    }
                }

                if (keyCode == 257) {
                    this.focused = false;
                }
            } else if (keyCode == 259 && this.characters.isEmpty()) {
                this.focused = false;
            }
        }
    }

    @Override
    public void onMouseReleased(double mouseX, double mouseY, MouseButton button) {
        this.cursorPosition2 = -1;
    }

    private void id_0243() {
        this.text2 = this.text;
        StringBuilder builder = new StringBuilder();

        for (SearchBarCharacter searchBarCharacter : this.characters) {
            builder.append(searchBarCharacter.character);
        }

        this.text = builder.toString();
        if (!this.text2.equals(this.text)) {
            this.text5 = "";

            for (String text : this.map2.keySet()) {
                if (text.toLowerCase().startsWith(this.text.toLowerCase()) && !this.text.isEmpty()) {
                    this.text5 = text;
                }
            }
        }
    }

    private List<SearchBarCharacter> getSearchBarCharacters() {
        ArrayList list = new ArrayList();
        boolean var2 = false;

        for (SearchBarCharacter searchBarCharacter : this.characters) {
            if (this.characters.indexOf(searchBarCharacter) == this.selection.getStart()) {
                var2 = true;
            }

            if (this.characters.indexOf(searchBarCharacter) == this.selection.getEnd()) {
                var2 = false;
            }

            if (var2) {
                list.add(searchBarCharacter);
            }
        }

        return list;
    }

    private void updateSelection(int var1) {
        if (this.selection == null) {
            this.selection = new SearchBarSelection(var1 > 0, this.cursorPosition, this.cursorPosition);
        }

        if (!this.selection.id_0273) {
            this.selection.cursorPosition = MathHelper.clamp(this.selection.getStart() + var1, 0, this.characters.size());
        } else {
            this.selection.cursorPosition2 = MathHelper.clamp(this.selection.getEnd() + var1, 0, this.characters.size());
        }
    }

    public String getText3() {
        return this.text3;
    }

    public int id_0269(boolean var1) {
        int var2 = 0;
        if (var1) {
            for (int cursorPosition = this.cursorPosition; cursorPosition < this.characters.size(); cursorPosition++) {
                SearchBarCharacter characters = (SearchBarCharacter)this.characters.get(cursorPosition);
                if (characters.id_0225 || characters.character == ' ') {
                    break;
                }

                var2++;
            }
        } else {
            for (int i = this.cursorPosition - 1; i >= 0; i--) {
                SearchBarCharacter characters = (SearchBarCharacter)this.characters.get(i);
                if (characters.id_0225 || characters.character == ' ') {
                    break;
                }

                var2++;
            }
        }

        return var2;
    }

    public ClientColor getBlack() {
        return this.black;
    }

    public String getText4() {
        return this.text4;
    }

    public String getText5() {
        return this.text5;
    }
}
