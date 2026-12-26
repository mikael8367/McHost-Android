package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u81 extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f13507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13509c;

    public u81(int i4, int i10, int[] iArr) {
        this.f13507a = iArr;
        this.f13508b = i4;
        this.f13509c = i10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i4 = this.f13508b;
        while (i4 < this.f13509c) {
            if (this.f13507a[i4] == iIntValue) {
                if (i4 != -1) {
                    return true;
                }
                return false;
            }
            i4++;
        }
        i4 = -1;
        if (i4 != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u81)) {
            return super.equals(obj);
        }
        u81 u81Var = (u81) obj;
        int i4 = u81Var.f13509c;
        int i10 = u81Var.f13508b;
        int i11 = i4 - i10;
        int i12 = this.f13509c;
        int i13 = this.f13508b;
        int i14 = i12 - i13;
        if (i11 != i14) {
            return false;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.f13507a[i13 + i15] != u81Var.f13507a[i10 + i15]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i4) {
        int i10 = this.f13509c;
        int i11 = this.f13508b;
        iz.U(i4, i10 - i11);
        return Integer.valueOf(this.f13507a[i11 + i4]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashCode = 1;
        for (int i4 = this.f13508b; i4 < this.f13509c; i4++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.f13507a[i4]);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i4 = this.f13508b;
            int i10 = i4;
            while (i10 < this.f13509c) {
                if (this.f13507a[i10] != iIntValue) {
                    i10++;
                } else if (i10 >= 0) {
                    return i10 - i4;
                }
            }
            i10 = -1;
            if (i10 >= 0) {
                return i10 - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i4;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i10 = this.f13509c - 1;
            while (true) {
                i4 = this.f13508b;
                if (i10 < i4) {
                    i10 = -1;
                    break;
                }
                if (this.f13507a[i10] == iIntValue) {
                    break;
                }
                i10--;
            }
            if (i10 >= 0) {
                return i10 - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        int i10 = this.f13509c;
        int i11 = this.f13508b;
        Integer num = (Integer) obj;
        iz.U(i4, i10 - i11);
        int i12 = i11 + i4;
        int[] iArr = this.f13507a;
        int i13 = iArr[i12];
        num.getClass();
        iArr[i12] = num.intValue();
        return Integer.valueOf(i13);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f13509c - this.f13508b;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.spliterator(this.f13507a, this.f13508b, this.f13509c, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i10) {
        int i11 = this.f13509c;
        int i12 = this.f13508b;
        iz.X(i4, i10, i11 - i12);
        return i4 == i10 ? Collections.EMPTY_LIST : new u81(i4 + i12, i12 + i10, this.f13507a);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        int i4 = this.f13509c;
        int i10 = this.f13508b;
        StringBuilder sb2 = new StringBuilder((i4 - i10) * 5);
        sb2.append('[');
        int[] iArr = this.f13507a;
        sb2.append(iArr[i10]);
        while (true) {
            i10++;
            if (i10 >= i4) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(iArr[i10]);
        }
    }
}
