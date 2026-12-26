package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pf extends pa.r {
    public v7.n D;
    public final int E;

    public pf(v7.n nVar, int i4) {
        this.D = nVar;
        this.E = i4;
    }

    @Override // pa.r
    public final void d() {
        AtomicLong atomicLong;
        long j;
        int i4;
        int i10;
        boolean z2;
        v7.n nVar = this.D;
        this.D = null;
        if (nVar == null) {
            return;
        }
        AtomicReference atomicReference = (AtomicReference) nVar.f34145c;
        do {
            atomicLong = (AtomicLong) nVar.f34144b;
            j = atomicLong.get();
            i4 = (int) j;
            long j10 = j >>> 32;
            if (i4 == Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 13);
                sb2.append("Refcount is: ");
                sb2.append(j);
                throw new AssertionError(sb2.toString());
            }
            i10 = (int) j10;
            z2 = i4 == -2147483647;
            if (z2) {
                i10++;
            }
        } while (!atomicLong.compareAndSet(j, (((long) i10) << 32) | (4294967295L & ((long) (i4 - 1)))));
        if (z2) {
            while (true) {
                qf qfVar = (qf) atomicReference.get();
                if (qfVar != null) {
                    if (qfVar.D <= this.E) {
                        qfVar.cancel(true);
                        while (!atomicReference.compareAndSet(qfVar, null)) {
                            if (atomicReference.get() != qfVar) {
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // pa.r
    public final String l() {
        pa.y yVar;
        v7.n nVar = this.D;
        if (nVar == null || (yVar = (pa.y) ((nd) nVar.f34143a).f17491b) == null) {
            return null;
        }
        String string = yVar.toString();
        String strJ = a4.a.j(new StringBuilder(string.length() + 11), "callable=[", string, "]");
        qf qfVar = (qf) ((AtomicReference) this.D.f34145c).get();
        if (qfVar == null) {
            return strJ;
        }
        int length = strJ.length();
        String string2 = qfVar.toString();
        return s.f0.q(new StringBuilder(string2.length() + length + 9 + 1), strJ, ", trial=[", string2, "]");
    }
}
