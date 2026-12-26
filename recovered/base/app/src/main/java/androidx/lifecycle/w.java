package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f1511b;

    public final void a(v vVar, n nVar) {
        o oVarA = nVar.a();
        o state1 = this.f1510a;
        kotlin.jvm.internal.m.f(state1, "state1");
        if (oVarA.compareTo(state1) < 0) {
            state1 = oVarA;
        }
        this.f1510a = state1;
        this.f1511b.onStateChanged(vVar, nVar);
        this.f1510a = oVarA;
    }
}
