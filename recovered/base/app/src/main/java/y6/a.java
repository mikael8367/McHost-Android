package y6;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import c1.f;
import kb.a2;
import kotlin.jvm.internal.m;
import l0.a1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f36518a;

    public a(b bVar) {
        this.f36518a = bVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable d10) {
        m.f(d10, "d");
        b bVar = this.f36518a;
        a1 a1Var = bVar.C;
        a1Var.setValue(Integer.valueOf(((Number) a1Var.getValue()).intValue() + 1));
        Drawable drawable = bVar.f36519f;
        Object obj = d.f36521a;
        bVar.D.setValue(new f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? f.f2955c : a2.a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, vf.d] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable d10, Runnable what, long j) {
        m.f(d10, "d");
        m.f(what, "what");
        ((Handler) d.f36521a.getValue()).postAtTime(what, j);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, vf.d] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable d10, Runnable what) {
        m.f(d10, "d");
        m.f(what, "what");
        ((Handler) d.f36521a.getValue()).removeCallbacks(what);
    }
}
