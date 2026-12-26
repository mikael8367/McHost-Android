package d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f18961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f18962b;

    public z(a0 a0Var, r onBackPressedCallback) {
        kotlin.jvm.internal.m.f(onBackPressedCallback, "onBackPressedCallback");
        this.f18962b = a0Var;
        this.f18961a = onBackPressedCallback;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kg.a, kotlin.jvm.internal.k] */
    @Override // d.c
    public final void cancel() {
        a0 a0Var = this.f18962b;
        wf.k kVar = a0Var.f18902b;
        r rVar = this.f18961a;
        kVar.remove(rVar);
        if (kotlin.jvm.internal.m.a(a0Var.f18903c, rVar)) {
            rVar.getClass();
            a0Var.f18903c = null;
        }
        rVar.f18943b.remove(this);
        ?? r7 = rVar.f18944c;
        if (r7 != 0) {
            r7.invoke();
        }
        rVar.f18944c = null;
    }
}
