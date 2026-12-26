package da;

import a8.q;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new q(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f19492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f19493d;

    public /* synthetic */ a(Parcel parcel) {
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.f19490a = string;
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.f19491b = string2;
        if (parcel.readByte() != 0) {
            this.f19492c = parcel.readStrongBinder();
        } else {
            this.f19492c = null;
        }
        Bundle bundle = parcel.readBundle(a.class.getClassLoader());
        this.f19493d = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f19490a);
        parcel.writeString(this.f19491b);
        IBinder iBinder = this.f19492c;
        if (iBinder != null) {
            parcel.writeByte((byte) 1);
            parcel.writeStrongBinder(iBinder);
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeBundle(this.f19493d);
    }

    public a(String str, String str2, IBinder iBinder) {
        this.f19490a = str;
        Objects.requireNonNull(str2, "url cannot be null");
        this.f19491b = str2;
        this.f19492c = iBinder;
        this.f19493d = Bundle.EMPTY;
    }
}
