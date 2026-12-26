package jb;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f24944c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f24945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f24946b;

    public m(File file) {
        this.f24945a = file;
    }

    @Override // jb.d
    public final void a() {
        hb.f.b(this.f24946b, "There was a problem closing the Crashlytics log file.");
        this.f24946b = null;
    }

    public final void b() {
        File file = this.f24945a;
        if (this.f24946b == null) {
            try {
                this.f24946b = new l(file);
            } catch (IOException e10) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @Override // jb.d
    public final String c() {
        fe.a aVar;
        byte[] bArr;
        if (this.f24945a.exists()) {
            b();
            l lVar = this.f24946b;
            if (lVar == null) {
                aVar = null;
            } else {
                int[] iArr = {0};
                byte[] bArr2 = new byte[lVar.q0()];
                try {
                    this.f24946b.Q(new f(bArr2, iArr));
                } catch (IOException e10) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e10);
                }
                aVar = new fe.a(bArr2, iArr[0]);
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            bArr = null;
        } else {
            int i4 = aVar.f21713b;
            bArr = new byte[i4];
            System.arraycopy(aVar.f21712a, 0, bArr, 0, i4);
        }
        if (bArr != null) {
            return new String(bArr, f24944c);
        }
        return null;
    }

    @Override // jb.d
    public final void i(long j, String str) {
        b();
        if (this.f24946b == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "..." + str.substring(str.length() - 16384);
            }
            this.f24946b.k(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f24944c));
            while (!this.f24946b.X() && this.f24946b.q0() > 65536) {
                this.f24946b.n0();
            }
        } catch (IOException e10) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e10);
        }
    }
}
