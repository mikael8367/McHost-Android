package z4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f36919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f36920d;

    public h(int i4, int i10, long j, long j10) {
        this.f36917a = i4;
        this.f36918b = i10;
        this.f36919c = j;
        this.f36920d = j10;
    }

    public static h a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            h hVar = new h(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return hVar;
        } catch (Throwable th2) {
            try {
                dataInputStream.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f36917a);
            dataOutputStream.writeInt(this.f36918b);
            dataOutputStream.writeLong(this.f36919c);
            dataOutputStream.writeLong(this.f36920d);
            dataOutputStream.close();
        } catch (Throwable th2) {
            try {
                dataOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof h)) {
            h hVar = (h) obj;
            if (this.f36918b == hVar.f36918b && this.f36919c == hVar.f36919c && this.f36917a == hVar.f36917a && this.f36920d == hVar.f36920d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f36918b), Long.valueOf(this.f36919c), Integer.valueOf(this.f36917a), Long.valueOf(this.f36920d));
    }
}
