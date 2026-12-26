package ph;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f30044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f30045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f30046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f30049f;

    public z(j jVar) {
        this.f30044a = jVar;
        h hVarC = jVar.c();
        this.f30045b = hVarC;
        c0 c0Var = hVarC.f30002a;
        this.f30046c = c0Var;
        this.f30047d = c0Var != null ? c0Var.f29974b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f30048e = true;
    }

    @Override // ph.h0
    public final j0 d() {
        return this.f30044a.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.f29974b) goto L15;
     */
    @Override // ph.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long y(long r9, ph.h r11) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.m.f(r11, r0)
            r0 = 0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 < 0) goto L6b
            boolean r3 = r8.f30048e
            if (r3 != 0) goto L63
            ph.c0 r3 = r8.f30046c
            ph.h r4 = r8.f30045b
            if (r3 == 0) goto L2b
            ph.c0 r5 = r4.f30002a
            if (r3 != r5) goto L23
            int r3 = r8.f30047d
            kotlin.jvm.internal.m.c(r5)
            int r5 = r5.f29974b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.f30049f
            r2 = 1
            long r0 = r0 + r2
            ph.j r2 = r8.f30044a
            boolean r0 = r2.T(r0)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            ph.c0 r0 = r8.f30046c
            if (r0 != 0) goto L4c
            ph.c0 r0 = r4.f30002a
            if (r0 == 0) goto L4c
            r8.f30046c = r0
            int r0 = r0.f29974b
            r8.f30047d = r0
        L4c:
            long r0 = r4.f30003b
            long r2 = r8.f30049f
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r9, r0)
            ph.h r2 = r8.f30045b
            long r4 = r8.f30049f
            r3 = r11
            r2.l0(r3, r4, r6)
            long r9 = r8.f30049f
            long r9 = r9 + r6
            r8.f30049f = r9
            return r6
        L63:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L6b:
            java.lang.String r11 = "byteCount < 0: "
            java.lang.String r9 = com.google.android.recaptcha.internal.a.j(r9, r11)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ph.z.y(long, ph.h):long");
    }
}
