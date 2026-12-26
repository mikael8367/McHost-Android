package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v61 f13378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13379b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteBuffer[] f13380c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13381d;

    public tz(v61 v61Var) {
        this.f13378a = v61Var;
        j00 j00Var = j00.f9233e;
        this.f13381d = false;
    }

    public final j00 a(j00 j00Var) throws t10 {
        j00 j00Var2 = j00.f9233e;
        if (j00Var.equals(j00Var2)) {
            throw new t10("Unhandled input format:", j00Var);
        }
        int i4 = 0;
        while (true) {
            v61 v61Var = this.f13378a;
            if (i4 >= v61Var.size()) {
                return j00Var;
            }
            f20 f20Var = (f20) v61Var.get(i4);
            j00 j00VarC = f20Var.c(j00Var);
            if (f20Var.zzc()) {
                iz.N(!j00VarC.equals(j00Var2));
                j00Var = j00VarC;
            }
            i4++;
        }
    }

    public final boolean b() {
        return !this.f13379b.isEmpty();
    }

    public final boolean c() {
        return this.f13381d && ((f20) this.f13379b.get(e())).zzg() && !this.f13380c[e()].hasRemaining();
    }

    public final void d(ByteBuffer byteBuffer) {
        boolean z2;
        do {
            z2 = false;
            for (int i4 = 0; i4 <= e(); i4++) {
                if (!this.f13380c[i4].hasRemaining()) {
                    ArrayList arrayList = this.f13379b;
                    f20 f20Var = (f20) arrayList.get(i4);
                    if (!f20Var.zzg()) {
                        ByteBuffer byteBuffer2 = i4 > 0 ? this.f13380c[i4 - 1] : byteBuffer.hasRemaining() ? byteBuffer : f20.f7832a;
                        long jRemaining = byteBuffer2.remaining();
                        f20Var.b(byteBuffer2);
                        this.f13380c[i4] = f20Var.zzf();
                        boolean z8 = true;
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.f13380c[i4].hasRemaining()) {
                            z8 = false;
                        }
                        z2 |= z8;
                    } else if (!this.f13380c[i4].hasRemaining() && i4 < e()) {
                        ((f20) arrayList.get(i4 + 1)).zze();
                    }
                }
            }
        } while (z2);
    }

    public final int e() {
        return this.f13380c.length - 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz)) {
            return false;
        }
        v61 v61Var = this.f13378a;
        int size = v61Var.size();
        v61 v61Var2 = ((tz) obj).f13378a;
        if (size != v61Var2.size()) {
            return false;
        }
        for (int i4 = 0; i4 < v61Var.size(); i4++) {
            if (v61Var.get(i4) != v61Var2.get(i4)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f13378a.hashCode();
    }
}
