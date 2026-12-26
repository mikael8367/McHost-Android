package g;

import a8.q;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new q(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f21788b;

    public a(Intent intent, int i4) {
        this.f21787a = i4;
        this.f21788b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb2 = new StringBuilder("ActivityResult{resultCode=");
        int i4 = this.f21787a;
        if (i4 != -1) {
            strValueOf = i4 != 0 ? String.valueOf(i4) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb2.append(strValueOf);
        sb2.append(", data=");
        sb2.append(this.f21788b);
        sb2.append('}');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        m.f(dest, "dest");
        dest.writeInt(this.f21787a);
        Intent intent = this.f21788b;
        dest.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(dest, i4);
        }
    }
}
