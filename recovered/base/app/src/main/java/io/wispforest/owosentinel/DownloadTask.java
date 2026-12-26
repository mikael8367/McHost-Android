package io.wispforest.owosentinel;

import java.util.function.Consumer;
import javax.swing.SwingWorker;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/owo-sentinel-0.11.0+1.20.jar:io/wispforest/owosentinel/DownloadTask.class */
public class DownloadTask extends SwingWorker<Void, Void> {
    private final Runnable whenDone;
    private final Consumer<String> logger;

    public DownloadTask(Consumer<String> logger, Runnable whenDone) {
        this.logger = logger;
        this.whenDone = whenDone;
    }

    protected void done() {
        this.whenDone.run();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: doInBackground, reason: merged with bridge method [inline-methods] */
    public Void m325doInBackground() {
        try {
            OwoSentinel.downloadAndInstall(this.logger);
            return null;
        } catch (Exception e10) {
            this.logger.accept("Download failed!");
            OwoSentinel.LOGGER.error("Download failed", e10);
            return null;
        }
    }
}
