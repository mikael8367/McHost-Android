package m5;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(int i4, String str) {
        Trace.beginAsyncSection(str, i4);
    }

    public static void b(int i4, String str) {
        Trace.endAsyncSection(str, i4);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}
