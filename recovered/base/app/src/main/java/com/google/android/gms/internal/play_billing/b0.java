package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient e0 f17890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f17891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f17892e;

    public b0(e0 e0Var, Object[] objArr, int i4) {
        this.f17890c = e0Var;
        this.f17891d = objArr;
        this.f17892e = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.s
    public final int a(Object[] objArr) {
        return e().a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f17890c.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.y
    public final v h() {
        return new a0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return e().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f17892e;
    }
}
