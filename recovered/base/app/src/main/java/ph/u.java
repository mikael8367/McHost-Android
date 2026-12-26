package ph;

import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class u extends n {
    @Override // ph.n
    public final f0 a(y file) {
        kotlin.jvm.internal.m.f(file, "file");
        File file2 = file.toFile();
        Logger logger = w.f30039a;
        return new c(1, new FileOutputStream(file2, true), new j0());
    }

    @Override // ph.n
    public void b(y source, y target) throws IOException {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(target, "target");
        if (source.toFile().renameTo(target.toFile())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // ph.n
    public final void c(y yVar) throws IOException {
        if (yVar.toFile().mkdir()) {
            return;
        }
        hb.v vVarI = i(yVar);
        if (vVarI == null || !vVarI.f23347c) {
            throw new IOException("failed to create directory: " + yVar);
        }
    }

    @Override // ph.n
    public final void d(y path) throws IOException {
        kotlin.jvm.internal.m.f(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = path.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        throw new IOException("failed to delete " + path);
    }

    @Override // ph.n
    public final List g(y yVar) throws IOException {
        File file = yVar.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                throw new IOException("failed to list " + yVar);
            }
            throw new FileNotFoundException("no such file: " + yVar);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            kotlin.jvm.internal.m.c(str);
            arrayList.add(yVar.d(str));
        }
        wf.q.W(arrayList);
        return arrayList;
    }

    @Override // ph.n
    public hb.v i(y path) {
        kotlin.jvm.internal.m.f(path, "path");
        File file = path.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new hb.v(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // ph.n
    public final t j(y yVar) {
        return new t(new RandomAccessFile(yVar.toFile(), AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ));
    }

    @Override // ph.n
    public final f0 k(y file) {
        kotlin.jvm.internal.m.f(file, "file");
        File file2 = file.toFile();
        Logger logger = w.f30039a;
        return new c(1, new FileOutputStream(file2, false), new j0());
    }

    @Override // ph.n
    public final h0 l(y file) {
        kotlin.jvm.internal.m.f(file, "file");
        return b.i(file.toFile());
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
