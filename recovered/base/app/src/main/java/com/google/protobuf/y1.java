package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends b implements Internal.FloatList, RandomAccess, p3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y1 f18665c = new y1(new float[0], 0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f18666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18667b;

    public y1(float[] fArr, int i4, boolean z2) {
        super(z2);
        this.f18666a = fArr;
        this.f18667b = i4;
    }

    public final void a(int i4) {
        if (i4 < 0 || i4 >= this.f18667b) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18667b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        int i10;
        float fFloatValue = ((Float) obj).floatValue();
        ensureIsMutable();
        if (i4 < 0 || i4 > (i10 = this.f18667b)) {
            StringBuilder sbD = x8.b.d("Index:", i4, ", Size:");
            sbD.append(this.f18667b);
            throw new IndexOutOfBoundsException(sbD.toString());
        }
        float[] fArr = this.f18666a;
        if (i10 < fArr.length) {
            System.arraycopy(fArr, i4, fArr, i4 + 1, i10 - i4);
        } else {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i4);
            System.arraycopy(this.f18666a, i4, fArr2, i4 + 1, this.f18667b - i4);
            this.f18666a = fArr2;
        }
        this.f18666a[i4] = fFloatValue;
        this.f18667b++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        ensureIsMutable();
        Internal.checkNotNull(collection);
        if (!(collection instanceof y1)) {
            return super.addAll(collection);
        }
        y1 y1Var = (y1) collection;
        int i4 = y1Var.f18667b;
        if (i4 == 0) {
            return false;
        }
        int i10 = this.f18667b;
        if (Integer.MAX_VALUE - i10 < i4) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i4;
        float[] fArr = this.f18666a;
        if (i11 > fArr.length) {
            this.f18666a = Arrays.copyOf(fArr, i11);
        }
        System.arraycopy(y1Var.f18666a, 0, this.f18666a, this.f18667b, y1Var.f18667b);
        this.f18667b = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.Internal.FloatList
    public final void addFloat(float f10) {
        ensureIsMutable();
        int i4 = this.f18667b;
        float[] fArr = this.f18666a;
        if (i4 == fArr.length) {
            float[] fArr2 = new float[((i4 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i4);
            this.f18666a = fArr2;
        }
        float[] fArr3 = this.f18666a;
        int i10 = this.f18667b;
        this.f18667b = i10 + 1;
        fArr3[i10] = f10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return super.equals(obj);
        }
        y1 y1Var = (y1) obj;
        if (this.f18667b != y1Var.f18667b) {
            return false;
        }
        float[] fArr = y1Var.f18666a;
        for (int i4 = 0; i4 < this.f18667b; i4++) {
            if (Float.floatToIntBits(this.f18666a[i4]) != Float.floatToIntBits(fArr[i4])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return Float.valueOf(getFloat(i4));
    }

    @Override // com.google.protobuf.Internal.FloatList
    public final float getFloat(int i4) {
        a(i4);
        return this.f18666a[i4];
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i4 = 0; i4 < this.f18667b; i4++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f18666a[i4]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i4 = this.f18667b;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f18666a[i10] == fFloatValue) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        ensureIsMutable();
        a(i4);
        float[] fArr = this.f18666a;
        float f10 = fArr[i4];
        int i10 = this.f18667b;
        if (i4 < i10 - 1) {
            System.arraycopy(fArr, i4 + 1, fArr, i4, (i10 - i4) - 1);
        }
        this.f18667b--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i10) {
        ensureIsMutable();
        if (i10 < i4) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f18666a;
        System.arraycopy(fArr, i10, fArr, i4, this.f18667b - i10);
        this.f18667b -= i10 - i4;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        return Float.valueOf(setFloat(i4, ((Float) obj).floatValue()));
    }

    @Override // com.google.protobuf.Internal.FloatList
    public final float setFloat(int i4, float f10) {
        ensureIsMutable();
        a(i4);
        float[] fArr = this.f18666a;
        float f11 = fArr[i4];
        fArr[i4] = f10;
        return f11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18667b;
    }

    @Override // com.google.protobuf.Internal.ProtobufList
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public final Internal.ProtobufList<Float> mutableCopyWithCapacity2(int i4) {
        if (i4 >= this.f18667b) {
            return new y1(Arrays.copyOf(this.f18666a, i4), this.f18667b, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addFloat(((Float) obj).floatValue());
        return true;
    }
}
