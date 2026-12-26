package com.google.android.gms.internal.measurement;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yh extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f17834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f17835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f17836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17837e;

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    public yh(h hVar, h hVar2) {
        this.f17834b = hVar;
        this.f17835c = hVar2;
        int iA = hVar2.a();
        if (!(iA <= 28)) {
            throw new IllegalArgumentException("metadata size too large");
        }
        int[] iArr = new int[iA];
        this.f17836d = iArr;
        long j = 0;
        int i4 = 0;
        int i10 = 0;
        while (i4 < iA) {
            eh ehVarD = d(i4);
            long j10 = ehVarD.f17162e | j;
            if (j10 == j) {
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        i11 = -1;
                        break;
                    } else if (ehVarD.equals(d(iArr[i11] & 31))) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 != -1) {
                    iArr[i11] = ehVarD.f17160c ? iArr[i11] | (1 << (i4 + 4)) : i4;
                } else {
                    iArr[i10] = i4;
                    i10++;
                }
            } else {
                iArr[i10] = i4;
                i10++;
            }
            i4++;
            j = j10;
        }
        this.f17837e = i10;
    }

    @Override // com.google.android.gms.internal.measurement.c
    public final void a(vh vhVar, qh qhVar) {
        for (int i4 = 0; i4 < this.f17837e; i4++) {
            int i10 = this.f17836d[i4];
            eh ehVarD = d(i10 & 31);
            if (ehVarD.f17160c) {
                vhVar.b(ehVarD, new xh(this, ehVarD, i10), qhVar);
            } else {
                h hVar = this.f17834b;
                int iA = hVar.a();
                if (i10 >= iA) {
                    hVar = this.f17835c;
                    i10 -= iA;
                }
                vhVar.a(ehVarD, ehVarD.f17159b.cast(hVar.i(i10)), qhVar);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.c
    public final int b() {
        return this.f17837e;
    }

    @Override // com.google.android.gms.internal.measurement.c
    public final Set c() {
        return new androidx.datastore.preferences.protobuf.c1(this, 4);
    }

    public final eh d(int i4) {
        h hVar = this.f17834b;
        int iA = hVar.a();
        return i4 >= iA ? this.f17835c.h(i4 - iA) : hVar.h(i4);
    }
}
