package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends n0 {
    public static final Object[] D;
    public static final q0 E;
    public final transient int C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f16069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f16070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f16071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f16072f;

    static {
        Object[] objArr = new Object[0];
        D = objArr;
        E = new q0(0, 0, 0, objArr, objArr);
    }

    public q0(int i4, int i10, int i11, Object[] objArr, Object[] objArr2) {
        this.f16069c = objArr;
        this.f16070d = i4;
        this.f16071e = objArr2;
        this.f16072f = i10;
        this.C = i11;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f16069c;
        int i4 = this.C;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int b() {
        return this.C;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f16071e;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i4 = iRotateLeft & this.f16072f;
            Object obj2 = objArr[i4];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i4 + 1;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.j0
    public final Object[] e() {
        return this.f16069c;
    }

    @Override // com.google.android.gms.internal.consent_sdk.n0, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f16070d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        m0 p0Var = this.f16036b;
        if (p0Var == null) {
            k0 k0Var = m0.f16019b;
            int i4 = this.C;
            p0Var = i4 == 0 ? p0.f16055e : new p0(this.f16069c, i4);
            this.f16036b = p0Var;
        }
        return p0Var.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.C;
    }
}
