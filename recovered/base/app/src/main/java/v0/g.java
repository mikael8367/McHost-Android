package v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f33928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33931d;

    public g(int i4, k kVar) {
        int iB;
        int iA;
        this.f33928a = kVar;
        this.f33929b = i4;
        if (i4 != 0) {
            k kVarE = e();
            ze.f fVar = m.f33946a;
            int i10 = kVarE.f33941c;
            int[] iArr = kVarE.f33942d;
            if (iArr != null) {
                i4 = iArr[0];
            } else {
                long j = kVarE.f33940b;
                if (j != 0) {
                    iA = s.a(j);
                } else {
                    long j10 = kVarE.f33939a;
                    if (j10 != 0) {
                        i10 += 64;
                        iA = s.a(j10);
                    }
                }
                i4 = iA + i10;
            }
            synchronized (m.f33947b) {
                iB = m.f33950e.b(i4);
            }
        } else {
            iB = -1;
        }
        this.f33931d = iB;
    }

    public static void p(g gVar) {
        m.f33946a.w(gVar);
    }

    public final void a() {
        synchronized (m.f33947b) {
            b();
            o();
        }
    }

    public void b() {
        m.f33948c = m.f33948c.d(d());
    }

    public abstract void c();

    public int d() {
        return this.f33929b;
    }

    public k e() {
        return this.f33928a;
    }

    public abstract kg.c f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract kg.c i();

    public final g j() {
        ze.f fVar = m.f33946a;
        g gVar = (g) fVar.l();
        fVar.w(this);
        return gVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(z zVar);

    public void o() {
        int i4 = this.f33931d;
        if (i4 >= 0) {
            m.t(i4);
            this.f33931d = -1;
        }
    }

    public void q(int i4) {
        this.f33929b = i4;
    }

    public void r(k kVar) {
        this.f33928a = kVar;
    }

    public void s(int i4) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract g t(kg.c cVar);
}
