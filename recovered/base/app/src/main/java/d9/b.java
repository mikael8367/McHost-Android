package d9;

import android.content.Context;
import b4.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f19488b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f19489a;

    static {
        b bVar = new b();
        bVar.f19489a = null;
        f19488b = bVar;
    }

    public static n a(Context context) {
        n nVar;
        b bVar = f19488b;
        synchronized (bVar) {
            try {
                if (bVar.f19489a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f19489a = new n(context, 1);
                }
                nVar = bVar.f19489a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nVar;
    }
}
