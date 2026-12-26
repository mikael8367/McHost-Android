package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f26294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f26295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kg.e f26296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.o f26298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q.p f26299g;

    public i1(t tVar) {
        this.f26294b = tVar;
    }

    public final boolean a() {
        c cVar;
        return (this.f26294b == null || (cVar = this.f26295c) == null || cVar.f26240a == Integer.MIN_VALUE) ? false : true;
    }

    public final int b(Object obj) {
        int iP;
        t tVar = this.f26294b;
        if (tVar == null || (iP = tVar.p(this, obj)) == 0) {
            return 1;
        }
        return iP;
    }

    public final void c(boolean z2) {
        if (z2) {
            this.f26293a |= 32;
        } else {
            this.f26293a &= -33;
        }
    }

    public final void d(kg.e eVar) {
        this.f26296d = eVar;
    }
}
