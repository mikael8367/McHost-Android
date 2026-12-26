package bi;

import df.d1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2898c;

    public c(int i4) {
        this.f2896a = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public synchronized d1 a(c cVar, kg.c cVar2, kg.c cVar3) {
        d1 d1Var;
        if (cVar != this) {
            return null;
        }
        try {
            d1 d1Var2 = (d1) this.f2898c;
            if (d1Var2 != null) {
                return d1Var2;
            }
            int iIntValue = ((Number) cVar2.invoke(Integer.valueOf(this.f2896a))).intValue();
            boolean z2 = iIntValue == Integer.MIN_VALUE && ((Boolean) cVar3.invoke(Integer.valueOf(this.f2896a))).booleanValue();
            if (iIntValue != Integer.MIN_VALUE) {
                d1Var = new d1(true, Integer.valueOf(iIntValue));
            } else {
                d1Var = !z2 ? new d1(true, null) : new d1(false, null);
            }
            if (d1Var.f19806a) {
                this.f2898c = d1Var;
            }
            return d1Var;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
