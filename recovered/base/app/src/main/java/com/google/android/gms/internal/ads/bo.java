package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bo f6624b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v61 f6625a;

    static {
        s61 s61Var = v61.f13811b;
        f6624b = new bo(r71.f12346e);
        String str = zr0.f15760a;
        Integer.toString(0, 36);
    }

    public bo(r71 r71Var) {
        this.f6625a = v61.n(r71Var);
    }

    public final boolean a(int i4) {
        int i10 = 0;
        while (true) {
            v61 v61Var = this.f6625a;
            if (i10 >= v61Var.size()) {
                return false;
            }
            kn knVar = (kn) v61Var.get(i10);
            for (boolean z2 : knVar.f9871e) {
                if (z2) {
                    if (knVar.f9868b.f9063c != i4) {
                        break;
                    }
                    return true;
                }
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bo.class != obj.getClass()) {
            return false;
        }
        return this.f6625a.equals(((bo) obj).f6625a);
    }

    public final int hashCode() {
        return this.f6625a.hashCode();
    }
}
