package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements v {
    public static final k0 E = new k0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1466b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f1469e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1467c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1468d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f1470f = new x(this);
    public final h0 C = new h0(this, 0);
    public final r8.i D = new r8.i(this);

    public final void a() {
        int i4 = this.f1466b + 1;
        this.f1466b = i4;
        if (i4 == 1) {
            if (this.f1467c) {
                this.f1470f.f(n.ON_RESUME);
                this.f1467c = false;
            } else {
                Handler handler = this.f1469e;
                kotlin.jvm.internal.m.c(handler);
                handler.removeCallbacks(this.C);
            }
        }
    }

    @Override // androidx.lifecycle.v
    public final p getLifecycle() {
        return this.f1470f;
    }
}
