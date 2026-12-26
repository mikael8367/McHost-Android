package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kw1 implements Comparator, Parcelable {
    public static final Parcelable.Creator<kw1> CREATOR = new hj(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iw1[] f9941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9944d;

    public kw1(Parcel parcel) {
        this.f9943c = parcel.readString();
        iw1[] iw1VarArr = (iw1[]) parcel.createTypedArray(iw1.CREATOR);
        String str = zr0.f15760a;
        this.f9941a = iw1VarArr;
        this.f9944d = iw1VarArr.length;
    }

    public final kw1 a(String str) {
        return Objects.equals(this.f9943c, str) ? this : new kw1(str, false, this.f9941a);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        iw1 iw1Var = (iw1) obj2;
        UUID uuid = lw0.f10361a;
        UUID uuid2 = ((iw1) obj).f9191b;
        if (uuid.equals(uuid2)) {
            return !uuid.equals(iw1Var.f9191b) ? 1 : 0;
        }
        return uuid2.compareTo(iw1Var.f9191b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kw1.class == obj.getClass()) {
            kw1 kw1Var = (kw1) obj;
            if (Objects.equals(this.f9943c, kw1Var.f9943c) && Arrays.equals(this.f9941a, kw1Var.f9941a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f9942b;
        if (i4 != 0) {
            return i4;
        }
        String str = this.f9943c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f9941a);
        this.f9942b = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f9943c);
        parcel.writeTypedArray(this.f9941a, 0);
    }

    public kw1(String str, boolean z2, iw1... iw1VarArr) {
        this.f9943c = str;
        iw1VarArr = z2 ? (iw1[]) iw1VarArr.clone() : iw1VarArr;
        this.f9941a = iw1VarArr;
        this.f9944d = iw1VarArr.length;
        Arrays.sort(iw1VarArr, this);
    }
}
