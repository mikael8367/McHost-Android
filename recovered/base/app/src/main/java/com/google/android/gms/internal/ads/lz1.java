package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lz1 implements t02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r71 f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10404b;

    public lz1(List list, List list2) {
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        iz.l(list.size() == list2.size());
        int i10 = 0;
        while (i4 < list.size()) {
            kz1 kz1Var = new kz1((t02) list.get(i4), (List) list2.get(i4));
            int length = objArrCopyOf.length;
            int i11 = i10 + 1;
            int iD = p61.d(length, i11);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i10] = kz1Var;
            i4++;
            i10 = i11;
        }
        this.f10403a = v61.p(objArrCopyOf, i10);
        this.f10404b = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final void a(long j) {
        int i4 = 0;
        while (true) {
            r71 r71Var = this.f10403a;
            if (i4 >= r71Var.f12348d) {
                return;
            }
            ((kz1) r71Var.get(i4)).a(j);
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean h(hv1 hv1Var) {
        boolean zH;
        boolean z2 = false;
        do {
            long jZzc = zzc();
            if (jZzc == Long.MIN_VALUE) {
                break;
            }
            int i4 = 0;
            zH = false;
            while (true) {
                r71 r71Var = this.f10403a;
                if (i4 >= r71Var.f12348d) {
                    break;
                }
                long jZzc2 = ((kz1) r71Var.get(i4)).f9989a.zzc();
                boolean z8 = jZzc2 != Long.MIN_VALUE && jZzc2 <= hv1Var.f8808a;
                if (jZzc2 == jZzc || z8) {
                    zH |= ((kz1) r71Var.get(i4)).f9989a.h(hv1Var);
                }
                i4++;
            }
            z2 |= zH;
        } while (zH);
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzb() {
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            r71 r71Var = this.f10403a;
            if (i4 >= r71Var.f12348d) {
                break;
            }
            kz1 kz1Var = (kz1) r71Var.get(i4);
            long jZzb = kz1Var.f9989a.zzb();
            v61 v61Var = kz1Var.f9990b;
            if ((v61Var.contains(1) || v61Var.contains(2) || v61Var.contains(4)) && jZzb != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzb);
            }
            if (jZzb != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jZzb);
            }
            i4++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.f10404b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.f10404b;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzc() {
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            r71 r71Var = this.f10403a;
            if (i4 >= r71Var.f12348d) {
                break;
            }
            long jZzc = ((kz1) r71Var.get(i4)).f9989a.zzc();
            if (jZzc != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jZzc);
            }
            i4++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean zze() {
        int i4 = 0;
        while (true) {
            r71 r71Var = this.f10403a;
            if (i4 >= r71Var.f12348d) {
                return false;
            }
            if (((kz1) r71Var.get(i4)).f9989a.zze()) {
                return true;
            }
            i4++;
        }
    }
}
