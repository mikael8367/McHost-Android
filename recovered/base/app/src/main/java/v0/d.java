package v0;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final c f33912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f33913p;

    public d(int i4, k kVar, kg.c cVar, kg.c cVar2, c cVar3) {
        super(i4, kVar, cVar, cVar2);
        this.f33912o = cVar3;
        cVar3.k();
    }

    @Override // v0.c, v0.g
    public final void c() {
        if (this.f33930c) {
            return;
        }
        super.c();
        if (this.f33913p) {
            return;
        }
        this.f33913p = true;
        this.f33912o.l();
    }

    @Override // v0.c
    public final s v() {
        c cVar = this.f33912o;
        if (cVar.f33908m || cVar.f33930c) {
            return new h();
        }
        n0.b bVar = this.f33904h;
        int i4 = this.f33929b;
        HashMap mapC = bVar != null ? m.c(cVar, this, cVar.e()) : null;
        Object obj = m.f33947b;
        synchronized (obj) {
            try {
                m.d(this);
                if (bVar == null || bVar.f28273a == 0) {
                    a();
                } else {
                    s sVarX = x(this.f33912o.d(), mapC, this.f33912o.e());
                    if (!sVarX.equals(i.f33932c)) {
                        return sVarX;
                    }
                    n0.b bVarW = this.f33912o.w();
                    if (bVarW != null) {
                        bVarW.a(bVar);
                    } else {
                        this.f33912o.z(bVar);
                        this.f33904h = null;
                    }
                }
                if (this.f33912o.d() < i4) {
                    this.f33912o.u();
                }
                c cVar2 = this.f33912o;
                cVar2.r(cVar2.e().d(i4).a(this.j));
                this.f33912o.y(i4);
                c cVar3 = this.f33912o;
                int i10 = this.f33931d;
                this.f33931d = -1;
                if (i10 >= 0) {
                    int[] iArr = cVar3.f33906k;
                    kotlin.jvm.internal.m.f(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i10;
                    cVar3.f33906k = iArrCopyOf;
                } else {
                    cVar3.getClass();
                }
                c cVar4 = this.f33912o;
                k kVar = this.j;
                cVar4.getClass();
                synchronized (obj) {
                    cVar4.j = cVar4.j.f(kVar);
                    c cVar5 = this.f33912o;
                    int[] iArr2 = this.f33906k;
                    cVar5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = cVar5.f33906k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            kotlin.jvm.internal.m.c(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        cVar5.f33906k = iArr2;
                    }
                }
                this.f33908m = true;
                if (!this.f33913p) {
                    this.f33913p = true;
                    this.f33912o.l();
                }
                return i.f33932c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
