package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y extends ag.a implements ag.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f33621a = new x(ag.d.f964a, new ue.u(1));

    public y() {
        super(ag.d.f964a);
    }

    @Override // ag.a, ag.h
    public final ag.f get(ag.g key) {
        ag.f fVar;
        kotlin.jvm.internal.m.f(key, "key");
        if (key instanceof x) {
            x xVar = (x) key;
            ag.g key2 = getKey();
            kotlin.jvm.internal.m.f(key2, "key");
            if ((key2 == xVar || xVar.f33618b == key2) && (fVar = (ag.f) xVar.f33617a.invoke(this)) != null) {
                return fVar;
            }
        } else if (ag.d.f964a == key) {
            return this;
        }
        return null;
    }

    public abstract void l0(ag.h hVar, Runnable runnable);

    public void m0(ag.h hVar, Runnable runnable) {
        zg.b.i(this, hVar, runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (((ag.f) r3.f33617a.invoke(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (ag.d.f964a == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        return ag.i.f965a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        return r2;
     */
    @Override // ag.a, ag.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ag.h minusKey(ag.g r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.m.f(r3, r0)
            boolean r1 = r3 instanceof ug.x
            if (r1 == 0) goto L25
            ug.x r3 = (ug.x) r3
            ag.g r1 = r2.getKey()
            kotlin.jvm.internal.m.f(r1, r0)
            if (r1 == r3) goto L1a
            ag.g r0 = r3.f33618b
            if (r0 != r1) goto L19
            goto L1a
        L19:
            return r2
        L1a:
            kg.c r3 = r3.f33617a
            java.lang.Object r3 = r3.invoke(r2)
            ag.f r3 = (ag.f) r3
            if (r3 == 0) goto L2c
            goto L29
        L25:
            ag.d r0 = ag.d.f964a
            if (r0 != r3) goto L2c
        L29:
            ag.i r3 = ag.i.f965a
            return r3
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ug.y.minusKey(ag.g):ag.h");
    }

    public boolean n0(ag.h hVar) {
        return !(this instanceof i2);
    }

    public y o0(int i4) {
        zg.b.a(i4);
        return new zg.h(this, i4);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + e0.t(this);
    }
}
