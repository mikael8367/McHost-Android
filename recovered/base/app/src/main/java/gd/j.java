package gd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f22258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f22259b;

    public j(n localOverrideSettings, n remoteSettings) {
        kotlin.jvm.internal.m.f(localOverrideSettings, "localOverrideSettings");
        kotlin.jvm.internal.m.f(remoteSettings, "remoteSettings");
        this.f22258a = localOverrideSettings;
        this.f22259b = remoteSettings;
    }

    public final double a() {
        Double dC = this.f22258a.c();
        if (dC != null) {
            double dDoubleValue = dC.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        Double dC2 = this.f22259b.c();
        if (dC2 != null) {
            double dDoubleValue2 = dC2.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r5.f22259b.d(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(cg.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof gd.i
            if (r0 == 0) goto L13
            r0 = r6
            gd.i r0 = (gd.i) r0
            int r1 = r0.f22257c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f22257c = r1
            goto L18
        L13:
            gd.i r0 = new gd.i
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f22255a
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f22257c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            cf.n5.y(r6)
            goto L4f
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            cf.n5.y(r6)
            goto L44
        L36:
            cf.n5.y(r6)
            r0.f22257c = r4
            gd.n r6 = r5.f22258a
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L44
            goto L4e
        L44:
            r0.f22257c = r3
            gd.n r6 = r5.f22259b
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L4f
        L4e:
            return r1
        L4f:
            vf.r r6 = vf.r.f34459a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: gd.j.b(cg.c):java.lang.Object");
    }
}
