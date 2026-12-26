package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q6 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r6[] f11938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11939c;

    public q6(long j, r6[] r6VarArr, int i4) {
        this.f11937a = j;
        this.f11938b = r6VarArr;
        this.f11939c = i4;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        long j10;
        long j11;
        long j12;
        long jMin;
        int i4;
        long jMin2;
        int i10;
        a7 a7Var;
        long[] jArr;
        int iA;
        int iA2;
        int iB;
        r6[] r6VarArr = this.f11938b;
        int length = r6VarArr.length;
        d3 d3Var = d3.f7118c;
        if (length == 0) {
            return new b3(d3Var, d3Var);
        }
        int i11 = -1;
        int i12 = this.f11939c;
        if (i12 != -1) {
            a7 a7Var2 = r6VarArr[i12].f12326b;
            int iA3 = a7Var2.a(j);
            if (iA3 == -1) {
                iA3 = a7Var2.b(j);
            }
            if (iA3 == -1) {
                return new b3(d3Var, d3Var);
            }
            long[] jArr2 = a7Var2.f6156f;
            j11 = jArr2[iA3];
            long[] jArr3 = a7Var2.f6153c;
            j10 = jArr3[iA3];
            if (j11 < j && iA3 < a7Var2.f6152b - 1 && (iB = a7Var2.b(j)) != -1 && iB != iA3) {
                long j13 = jArr2[iB];
                jMin = jArr3[iB];
                j12 = j13;
            }
            i4 = 0;
            jMin2 = j10;
            while (i4 < r6VarArr.length) {
                if (i4 != i12) {
                    a7Var = r6VarArr[i4].f12326b;
                    jArr = a7Var.f6153c;
                    iA = a7Var.a(j11);
                    if (iA == i11) {
                        iA = a7Var.b(j11);
                    }
                    if (iA == i11) {
                        jMin2 = Math.min(jArr[iA], jMin2);
                    }
                    if (j12 != -9223372036854775807L) {
                        iA2 = a7Var.a(j12);
                        i10 = -1;
                        if (iA2 == -1) {
                            iA2 = a7Var.b(j12);
                        }
                        if (iA2 == -1) {
                            jMin = Math.min(jArr[iA2], jMin);
                        }
                    } else {
                        i10 = -1;
                    }
                } else {
                    i4 = i4;
                    i10 = i11;
                }
                i11 = i10;
                i4++;
                r6VarArr = r6VarArr;
            }
            d3 d3Var2 = new d3(j11, jMin2);
            return j12 == -9223372036854775807L ? new b3(d3Var2, d3Var2) : new b3(d3Var2, new d3(j12, jMin));
        }
        j10 = Long.MAX_VALUE;
        j11 = j;
        j12 = -9223372036854775807L;
        jMin = -1;
        i4 = 0;
        jMin2 = j10;
        while (i4 < r6VarArr.length) {
            if (i4 != i12) {
                a7Var = r6VarArr[i4].f12326b;
                jArr = a7Var.f6153c;
                iA = a7Var.a(j11);
                if (iA == i11) {
                    iA = a7Var.b(j11);
                }
                if (iA == i11) {
                    jMin2 = Math.min(jArr[iA], jMin2);
                }
                if (j12 != -9223372036854775807L) {
                    iA2 = a7Var.a(j12);
                    i10 = -1;
                    if (iA2 == -1) {
                        iA2 = a7Var.b(j12);
                    }
                    if (iA2 == -1) {
                        jMin = Math.min(jArr[iA2], jMin);
                    }
                } else {
                    i10 = -1;
                }
            } else {
                i4 = i4;
                i10 = i11;
            }
            i11 = i10;
            i4++;
            r6VarArr = r6VarArr;
        }
        d3 d3Var3 = new d3(j11, jMin2);
        if (j12 == -9223372036854775807L) {
        }
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f11937a;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }
}
