package us.m0vy.moondlc.m0vyguard;

import java.io.File;

public abstract class ClientFile {
    public final ClientFileInfo annotation = this.getClass().getAnnotation(ClientFileInfo.class);
    public final File file = new File(FileManager.FILE, this.annotation.name() + "." + this.annotation.fileType());

    public ClientFileInfo getAnnotation() {
        return this.annotation;
    }

    public File getFile() {
        return this.file;
    }

    public abstract void save();

    public abstract void load();
}
