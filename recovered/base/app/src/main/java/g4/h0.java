package g4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Parcelable {
    public static final Parcelable.Creator<h0> CREATOR = new a8.q(12);
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final Bundle F;
    public final boolean G;
    public final int H;
    public Bundle I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f21977f;

    public h0(m mVar) {
        this.f21972a = mVar.getClass().getName();
        this.f21973b = mVar.f22025e;
        this.f21974c = mVar.I;
        this.f21975d = mVar.R;
        this.f21976e = mVar.S;
        this.f21977f = mVar.T;
        this.C = mVar.W;
        this.D = mVar.H;
        this.E = mVar.V;
        this.F = mVar.f22027f;
        this.G = mVar.U;
        this.H = mVar.g0.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f21972a);
        sb2.append(" (");
        sb2.append(this.f21973b);
        sb2.append(")}:");
        if (this.f21974c) {
            sb2.append(" fromLayout");
        }
        int i4 = this.f21976e;
        if (i4 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i4));
        }
        String str = this.f21977f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.C) {
            sb2.append(" retainInstance");
        }
        if (this.D) {
            sb2.append(" removing");
        }
        if (this.E) {
            sb2.append(" detached");
        }
        if (this.G) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f21972a);
        parcel.writeString(this.f21973b);
        parcel.writeInt(this.f21974c ? 1 : 0);
        parcel.writeInt(this.f21975d);
        parcel.writeInt(this.f21976e);
        parcel.writeString(this.f21977f);
        parcel.writeInt(this.C ? 1 : 0);
        parcel.writeInt(this.D ? 1 : 0);
        parcel.writeInt(this.E ? 1 : 0);
        parcel.writeBundle(this.F);
        parcel.writeInt(this.G ? 1 : 0);
        parcel.writeBundle(this.I);
        parcel.writeInt(this.H);
    }

    public h0(Parcel parcel) {
        this.f21972a = parcel.readString();
        this.f21973b = parcel.readString();
        this.f21974c = parcel.readInt() != 0;
        this.f21975d = parcel.readInt();
        this.f21976e = parcel.readInt();
        this.f21977f = parcel.readString();
        this.C = parcel.readInt() != 0;
        this.D = parcel.readInt() != 0;
        this.E = parcel.readInt() != 0;
        this.F = parcel.readBundle();
        this.G = parcel.readInt() != 0;
        this.I = parcel.readBundle();
        this.H = parcel.readInt();
    }
}
