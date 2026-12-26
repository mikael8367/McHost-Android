package wc;

import com.google.protobuf.GeneratedMessageLite;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends GeneratedMessageLite.Builder implements g0 {
    @Override // wc.g0
    public final boolean b() {
        return ((f0) this.instance).b();
    }

    @Override // wc.g0
    public final boolean c() {
        return ((f0) this.instance).c();
    }

    @Override // wc.g0
    public final r0 d() {
        return ((f0) this.instance).d();
    }

    @Override // wc.g0
    public final boolean e() {
        return ((f0) this.instance).e();
    }

    @Override // wc.g0
    public final c0 f() {
        return ((f0) this.instance).f();
    }

    @Override // wc.g0
    public final u g() {
        return ((f0) this.instance).g();
    }

    public final void h(h hVar) {
        copyOnWrite();
        f0.h((f0) this.instance, (j) hVar.build());
    }

    public final void i(u uVar) {
        copyOnWrite();
        f0.i((f0) this.instance, uVar);
    }

    public final void j(c0 c0Var) {
        copyOnWrite();
        f0.k((f0) this.instance, c0Var);
    }

    public final void l(r0 r0Var) {
        copyOnWrite();
        f0.j((f0) this.instance, r0Var);
    }
}
