package us.m0vy.moondlc.m0vyguard;

public final class Macro {
    private final String arguments2;
    public final String content;
    private final int keyCode;

    public String getName() {
        return this.arguments2;
    }

    public Macro(String arguments2, String content, int keyCode) {
        this.arguments2 = arguments2;
        this.content = content;
        this.keyCode = keyCode;
    }

    public boolean id_11374(Object object) {
        if (object == this) {
            return true;
        } else if (!(object instanceof Macro macro)) {
            return false;
        } else if (this.getKeyCode() != macro.getKeyCode()) {
            return false;
        } else {
            String name = this.getName();
            String name2 = macro.getName();
            if (name == null ? name2 == null : name.equals(name2)) {
                String content = this.getContent();
                String content2 = macro.getContent();
                return content == null ? content2 == null : content.equals(content2);
            } else {
                return false;
            }
        }
    }

    public String getContent() {
        return this.content;
    }

    public int id_11005() {
        int var2 = 1;
        var2 = var2 * 59 + this.getKeyCode();
        String name = this.getName();
        var2 = var2 * 59 + (name == null ? 43 : name.hashCode());
        String content = this.getContent();
        return var2 * 59 + (content == null ? 43 : content.hashCode());
    }

    public String id_6509() {
        return "MacroManager.Macro(name=" + this.getName() + ", message=" + this.getContent() + ", key=" + this.getKeyCode() + ")";
    }

    public int getKeyCode() {
        return this.keyCode;
    }
}
