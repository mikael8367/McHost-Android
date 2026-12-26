package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c[] f33521a;

    public d(c[] cVarArr) {
        this.f33521a = cVarArr;
    }

    public final void a() {
        for (c cVar : this.f33521a) {
            r0 r0Var = cVar.f33519f;
            if (r0Var == null) {
                kotlin.jvm.internal.m.l("handle");
                throw null;
            }
            r0Var.a();
        }
    }

    @Override // ug.k
    public final void b(Throwable th2) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f33521a + ']';
    }
}
