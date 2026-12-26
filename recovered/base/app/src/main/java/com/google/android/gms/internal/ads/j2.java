package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j2 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f9251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f9252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f9253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9254f;

    public j2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f9250b = iArr;
        this.f9251c = jArr;
        this.f9252d = jArr2;
        this.f9253e = jArr3;
        int length = iArr.length;
        this.f9249a = length;
        if (length <= 0) {
            this.f9254f = 0L;
        } else {
            int i4 = length - 1;
            this.f9254f = jArr2[i4] + jArr3[i4];
        }
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        long[] jArr = this.f9253e;
        int iS = zr0.s(jArr, j, true);
        long j10 = jArr[iS];
        long[] jArr2 = this.f9251c;
        d3 d3Var = new d3(j10, jArr2[iS]);
        if (j10 >= j || iS == this.f9249a - 1) {
            return new b3(d3Var, d3Var);
        }
        int i4 = iS + 1;
        return new b3(d3Var, new d3(jArr[i4], jArr2[i4]));
    }

    public final String toString() {
        String string = Arrays.toString(this.f9250b);
        String string2 = Arrays.toString(this.f9251c);
        String string3 = Arrays.toString(this.f9253e);
        String string4 = Arrays.toString(this.f9252d);
        int i4 = this.f9249a;
        int length = String.valueOf(i4).length();
        int length2 = String.valueOf(string).length();
        int length3 = String.valueOf(string2).length();
        StringBuilder sb2 = new StringBuilder(length + 26 + length2 + 10 + length3 + 9 + String.valueOf(string3).length() + 14 + String.valueOf(string4).length() + 1);
        sb2.append("ChunkIndex(length=");
        sb2.append(i4);
        sb2.append(", sizes=");
        sb2.append(string);
        a4.a.u(sb2, ", offsets=", string2, ", timeUs=", string3);
        return a4.a.j(sb2, ", durationsUs=", string4, ")");
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f9254f;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        return true;
    }
}
