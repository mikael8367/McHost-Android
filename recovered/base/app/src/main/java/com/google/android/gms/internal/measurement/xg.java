package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xg extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f17803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17804f;

    @Override // com.google.android.gms.internal.measurement.h
    public final int a() {
        return this.f17804f;
    }

    @Override // com.google.android.gms.internal.measurement.h
    public final eh h(int i4) {
        if (i4 < this.f17804f) {
            return (eh) this.f17803e[i4 + i4];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.h
    public final Object i(int i4) {
        if (i4 < this.f17804f) {
            return this.f17803e[i4 + i4 + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // com.google.android.gms.internal.measurement.h
    public final Object j(eh ehVar) {
        int iL = l(ehVar);
        if (iL == -1) {
            return null;
        }
        return ehVar.f17159b.cast(this.f17803e[iL + iL + 1]);
    }

    public final void k(eh ehVar, Object obj) {
        int iL;
        if (!ehVar.f17160c && (iL = l(ehVar)) != -1) {
            za.b(obj, "metadata value");
            this.f17803e[iL + iL + 1] = obj;
            return;
        }
        int i4 = this.f17804f + 1;
        Object[] objArr = this.f17803e;
        int length = objArr.length;
        if (i4 + i4 > length) {
            this.f17803e = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.f17803e;
        int i10 = this.f17804f;
        int i11 = i10 + i10;
        objArr2[i11] = ehVar;
        za.b(obj, "metadata value");
        objArr2[i11 + 1] = obj;
        this.f17804f++;
    }

    public final int l(eh ehVar) {
        for (int i4 = 0; i4 < this.f17804f; i4++) {
            if (this.f17803e[i4 + i4].equals(ehVar)) {
                return i4;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata{");
        for (int i4 = 0; i4 < this.f17804f; i4++) {
            sb2.append(" '");
            sb2.append(h(i4));
            sb2.append("': ");
            sb2.append(i(i4));
        }
        sb2.append(" }");
        return sb2.toString();
    }
}
