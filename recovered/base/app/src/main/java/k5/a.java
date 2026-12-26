package k5;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f25426e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f25428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f25429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileChannel f25430d;

    public a(String str, File file, boolean z2) {
        Lock lock;
        this.f25427a = z2;
        this.f25428b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f25426e;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f25429c = lock;
    }

    public final void a(boolean z2) {
        this.f25429c.lock();
        if (z2) {
            File file = this.f25428b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f25430d = channel;
            } catch (IOException e10) {
                this.f25430d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e10);
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f25430d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f25429c.unlock();
    }
}
