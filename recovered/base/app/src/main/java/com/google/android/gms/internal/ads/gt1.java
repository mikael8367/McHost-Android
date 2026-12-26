package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gt1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8381b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractCollection f8382c;

    public /* synthetic */ gt1(AbstractCollection abstractCollection, int i4) {
        this.f8380a = i4;
        this.f8382c = abstractCollection;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8380a) {
            case 0:
                int i4 = this.f8381b;
                ht1 ht1Var = (ht1) this.f8382c;
                return i4 < ht1Var.f8791a.size() || ht1Var.f8792b.hasNext();
            case 1:
                int i10 = this.f8381b;
                com.google.android.gms.internal.measurement.u uVar = (com.google.android.gms.internal.measurement.u) this.f8382c;
                return i10 < uVar.b() - uVar.a();
            default:
                return this.f8381b < ((com.google.android.gms.internal.measurement.yh) ((androidx.datastore.preferences.protobuf.c1) this.f8382c).f1275b).f17837e;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f8380a) {
            case 0:
                int i4 = this.f8381b;
                ht1 ht1Var = (ht1) this.f8382c;
                List list = ht1Var.f8791a;
                if (i4 >= list.size()) {
                    list.add(ht1Var.f8792b.next());
                    return next();
                }
                int i10 = this.f8381b;
                this.f8381b = i10 + 1;
                return list.get(i10);
            case 1:
                int i11 = this.f8381b;
                com.google.android.gms.internal.measurement.u uVar = (com.google.android.gms.internal.measurement.u) this.f8382c;
                if (i11 >= uVar.b() - uVar.a()) {
                    throw new NoSuchElementException();
                }
                com.google.android.gms.internal.measurement.v vVar = uVar.f17674b;
                Object obj = vVar.f17691a[uVar.a() + i11];
                this.f8381b = i11 + 1;
                return obj;
            default:
                int i12 = this.f8381b;
                this.f8381b = i12 + 1;
                com.google.android.gms.internal.measurement.yh yhVar = (com.google.android.gms.internal.measurement.yh) ((androidx.datastore.preferences.protobuf.c1) this.f8382c).f1275b;
                return yhVar.d(yhVar.f17836d[i12] & 31);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8380a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
