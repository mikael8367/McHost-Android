package o4;

import ab.g;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.v;
import r8.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f28534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public v f28535m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g f28536n;

    public a(d dVar) {
        this.f28534l = dVar;
        if (dVar.f31498a != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        dVar.f31498a = this;
    }

    @Override // androidx.lifecycle.e0
    public final void e() {
        d dVar = this.f28534l;
        dVar.f31499b = true;
        dVar.f31501d = false;
        dVar.f31500c = false;
        dVar.f31506i.drainPermits();
        dVar.c();
    }

    @Override // androidx.lifecycle.e0
    public final void f() {
        this.f28534l.f31499b = false;
    }

    @Override // androidx.lifecycle.e0
    public final void h(f0 f0Var) {
        super.h(f0Var);
        this.f28535m = null;
        this.f28536n = null;
    }

    public final void j() {
        v vVar = this.f28535m;
        g gVar = this.f28536n;
        if (vVar == null || gVar == null) {
            return;
        }
        super.h(gVar);
        d(vVar, gVar);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("LoaderInfo{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" #0 : ");
        Class<?> cls = this.f28534l.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
