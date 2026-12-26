package com.google.protobuf;

import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n2 extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LazyStringArrayList f18541b;

    public /* synthetic */ n2(LazyStringArrayList lazyStringArrayList, int i4) {
        this.f18540a = i4;
        this.f18541b = lazyStringArrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        switch (this.f18540a) {
            case 0:
                this.f18541b.add(i4, (byte[]) obj);
                ((AbstractList) this).modCount++;
                break;
            default:
                this.f18541b.add(i4, (ByteString) obj);
                ((AbstractList) this).modCount++;
                break;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        switch (this.f18540a) {
            case 0:
                return this.f18541b.getByteArray(i4);
            default:
                return this.f18541b.getByteString(i4);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        switch (this.f18540a) {
            case 0:
                String strRemove = this.f18541b.remove(i4);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteArray(strRemove);
            default:
                String strRemove2 = this.f18541b.remove(i4);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteString(strRemove2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        switch (this.f18540a) {
            case 0:
                Object andReturn = this.f18541b.setAndReturn(i4, (byte[]) obj);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteArray(andReturn);
            default:
                Object andReturn2 = this.f18541b.setAndReturn(i4, (ByteString) obj);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteString(andReturn2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f18540a) {
            case 0:
                break;
        }
        return this.f18541b.size();
    }
}
