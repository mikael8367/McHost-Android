package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30181b;

    public /* synthetic */ e0(Object obj, int i4) {
        this.f30180a = i4;
        this.f30181b = obj;
    }

    @Override // q1.p0
    public final m2.l a() {
        switch (this.f30180a) {
            case 0:
                return ((s1.o0) this.f30181b).getLayoutDirection();
            default:
                return ((t1.s) this.f30181b).getLayoutDirection();
        }
    }

    @Override // q1.p0
    public final int b() {
        switch (this.f30180a) {
            case 0:
                return ((s1.o0) this.f30181b).a0();
            default:
                return ((t1.s) this.f30181b).getRoot().T.f31872o.f30208a;
        }
    }
}
