package t6;

import android.os.SystemClock;
import cf.t5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f32853a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h6.g f32854b;

    @Override // t6.h
    public boolean b() {
        boolean z2;
        synchronized (g.f32843a) {
            try {
                int i4 = g.f32845c;
                g.f32845c = i4 + 1;
                if (i4 >= 30 || SystemClock.uptimeMillis() > g.f32846d + ((long) 30000)) {
                    g.f32845c = 0;
                    g.f32846d = SystemClock.uptimeMillis();
                    String[] list = g.f32844b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    g.f32847e = list.length < 800;
                }
                z2 = g.f32847e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z2;
    }

    @Override // t6.h
    public boolean c(q6.g gVar) {
        t5 t5Var = gVar.f30363a;
        if ((t5Var instanceof q6.a ? ((q6.a) t5Var).f30352h : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        t5 t5Var2 = gVar.f30364b;
        return (t5Var2 instanceof q6.a ? ((q6.a) t5Var2).f30352h : Integer.MAX_VALUE) > 100;
    }
}
