package hb;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f23274d = new g(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b2.j f23275e = new b2.j(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nb.c f23276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23277b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23278c = null;

    public h(nb.c cVar) {
        this.f23276a = cVar;
    }

    public static void a(nb.c cVar, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            cVar.h(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e10) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e10);
        }
    }
}
