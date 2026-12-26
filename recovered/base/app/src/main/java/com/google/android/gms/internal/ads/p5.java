package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p5 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j2 f11523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f11524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11526d;

    public p5(SparseArray sparseArray, long j, int i4, long j10, long j11) {
        int i10;
        this.f11524b = sparseArray;
        this.f11525c = j;
        this.f11526d = i4;
        List list = (List) sparseArray.get(i4);
        j2 j2Var = null;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            int[] iArrCopyOf = new int[size];
            long[] jArrCopyOf = new long[size];
            long[] jArrCopyOf2 = new long[size];
            long[] jArrCopyOf3 = new long[size];
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                o5 o5Var = (o5) list.get(i12);
                jArrCopyOf3[i12] = o5Var.f11180a;
                jArrCopyOf[i12] = o5Var.f11181b;
            }
            while (true) {
                i10 = size - 1;
                if (i11 >= i10) {
                    break;
                }
                int i13 = i11 + 1;
                iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
                jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
                i11 = i13;
            }
            int i14 = i10;
            while (i14 > 0 && jArrCopyOf3[i14] >= j) {
                i14--;
            }
            iArrCopyOf[i14] = (int) ((j10 + j11) - jArrCopyOf[i14]);
            jArrCopyOf2[i14] = j - jArrCopyOf3[i14];
            if (i14 < i10) {
                yv0.A("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i15 = i14 + 1;
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i15);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i15);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i15);
            }
            j2Var = new j2(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }
        this.f11523a = j2Var;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        j2 j2Var = this.f11523a;
        if (j2Var != null) {
            return j2Var.a(j);
        }
        d3 d3Var = d3.f7118c;
        return new b3(d3Var, d3Var);
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final long zza() {
        return this.f11525c;
    }

    @Override // com.google.android.gms.internal.ads.c3
    public final boolean zzb() {
        List list = (List) this.f11524b.get(this.f11526d);
        return (list == null || list.isEmpty()) ? false : true;
    }
}
