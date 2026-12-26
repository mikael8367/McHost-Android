package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a71 extends p61 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f6164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6165e;

    @Override // com.google.android.gms.internal.ads.p61
    public final /* bridge */ /* synthetic */ p61 c(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        if (this.f6164d != null) {
            int iJ = b71.j(this.f11544b);
            Object[] objArr = this.f6164d;
            if (iJ <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iA = tt.a(iHashCode);
                while (true) {
                    int i4 = iA & length;
                    Object[] objArr2 = this.f6164d;
                    Object obj2 = objArr2[i4];
                    if (obj2 == null) {
                        objArr2[i4] = obj;
                        this.f6165e += iHashCode;
                        a(obj);
                        return;
                    } else if (obj2.equals(obj)) {
                        return;
                    } else {
                        iA = i4 + 1;
                    }
                }
            }
        }
        this.f6164d = null;
        a(obj);
    }

    public final void g(Iterable iterable) {
        iterable.getClass();
        if (this.f6164d == null) {
            b(iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
    }

    public final b71 h() {
        b71 b71VarN;
        int i4 = this.f11544b;
        if (i4 == 0) {
            return x71.F;
        }
        if (i4 == 1) {
            Object obj = this.f11543a[0];
            Objects.requireNonNull(obj);
            return new c71(obj);
        }
        if (this.f6164d == null || b71.j(i4) != this.f6164d.length) {
            b71VarN = b71.n(this.f11543a, this.f11544b);
            this.f11544b = b71VarN.size();
        } else {
            int i10 = this.f11544b;
            Object[] objArrCopyOf = this.f11543a;
            int length = objArrCopyOf.length;
            if (i10 < (length >> 1) + (length >> 2)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i10);
            }
            int i11 = this.f6165e;
            Object[] objArr = this.f6164d;
            b71VarN = new x71(i11, objArr.length - 1, this.f11544b, objArrCopyOf, objArr);
        }
        this.f11545c = true;
        this.f6164d = null;
        return b71VarN;
    }
}
