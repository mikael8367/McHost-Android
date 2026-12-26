package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class t2 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13039c;

    public /* synthetic */ t2(Object obj, int i4, long j) {
        this.f13037a = i4;
        this.f13039c = obj;
        this.f13038b = j;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        int i4 = this.f13037a;
        int i10 = 1;
        Object obj = this.f13039c;
        switch (i4) {
            case 0:
                u2 u2Var = (u2) obj;
                zu zuVar = u2Var.f13425k;
                zuVar.getClass();
                String str = zr0.f15760a;
                long jMax = Math.max(0L, Math.min((((long) u2Var.f13420e) * j) / 1000000, u2Var.j - 1));
                long[] jArr = (long[]) zuVar.f15778a;
                int iS = zr0.s(jArr, jMax, false);
                long j10 = iS == -1 ? 0L : jArr[iS];
                long[] jArr2 = (long[]) zuVar.f15779b;
                long j11 = iS != -1 ? jArr2[iS] : 0L;
                int i11 = u2Var.f13420e;
                long j12 = (j10 * 1000000) / ((long) i11);
                long j13 = this.f13038b;
                d3 d3Var = new d3(j12, j11 + j13);
                if (j12 == j || iS == jArr.length - 1) {
                    return new b3(d3Var, d3Var);
                }
                int i12 = iS + 1;
                return new b3(d3Var, new d3((jArr[i12] * 1000000) / ((long) i11), j13 + jArr2[i12]));
            case 1:
                return (b3) obj;
            default:
                r3 r3Var = (r3) obj;
                b3 b3VarA = r3Var.f12283i[0].a(j);
                while (true) {
                    u3[] u3VarArr = r3Var.f12283i;
                    if (i10 >= u3VarArr.length) {
                        return b3VarA;
                    }
                    b3 b3VarA2 = u3VarArr[i10].a(j);
                    if (b3VarA2.f6418a.f7120b < b3VarA.f6418a.f7120b) {
                        b3VarA = b3VarA2;
                    }
                    i10++;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        switch (this.f13037a) {
            case 0:
                return ((u2) this.f13039c).a();
            case 1:
                return this.f13038b;
            default:
                return this.f13038b;
        }
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        switch (this.f13037a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    public t2(long j, long j10) {
        this.f13037a = 1;
        this.f13038b = j;
        d3 d3Var = j10 == 0 ? d3.f7118c : new d3(0L, j10);
        this.f13039c = new b3(d3Var, d3Var);
    }
}
