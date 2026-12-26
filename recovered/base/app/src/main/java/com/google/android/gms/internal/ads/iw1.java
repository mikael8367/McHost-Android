package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class iw1 implements Parcelable {
    public static final Parcelable.Creator<iw1> CREATOR = new hj(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f9191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f9194e;

    public iw1(Parcel parcel) {
        this.f9191b = new UUID(parcel.readLong(), parcel.readLong());
        this.f9192c = parcel.readString();
        String string = parcel.readString();
        String str = zr0.f15760a;
        this.f9193d = string;
        this.f9194e = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iw1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        iw1 iw1Var = (iw1) obj;
        return Objects.equals(this.f9192c, iw1Var.f9192c) && Objects.equals(this.f9193d, iw1Var.f9193d) && Objects.equals(this.f9191b, iw1Var.f9191b) && Arrays.equals(this.f9194e, iw1Var.f9194e);
    }

    public final int hashCode() {
        int i4 = this.f9190a;
        if (i4 != 0) {
            return i4;
        }
        int iHashCode = this.f9191b.hashCode() * 31;
        String str = this.f9192c;
        int iHashCode2 = Arrays.hashCode(this.f9194e) + com.google.android.recaptcha.internal.a.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f9193d);
        this.f9190a = iHashCode2;
        return iHashCode2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        UUID uuid = this.f9191b;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f9192c);
        parcel.writeString(this.f9193d);
        parcel.writeByteArray(this.f9194e);
    }

    public iw1(UUID uuid, String str, byte[] bArr) {
        uuid.getClass();
        this.f9191b = uuid;
        this.f9192c = null;
        this.f9193d = ea.h(str);
        this.f9194e = bArr;
    }
}
