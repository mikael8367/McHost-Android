package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t71 extends b71 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient w71 f13152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f13153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f13154f;

    public t71(w71 w71Var, Object[] objArr, int i4) {
        this.f13152d = w71Var;
        this.f13153e = objArr;
        this.f13154f = i4;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final e81 a() {
        return f().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.q61, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.f13152d.get(key));
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final int h(Object[] objArr, int i4) {
        return f().h(objArr, i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.b71
    public final v61 l() {
        return new s71(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f13154f;
    }
}
