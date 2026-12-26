package g;

import a8.q;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new q(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f21810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f21811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21813d;

    public k(IntentSender intentSender, Intent intent, int i4, int i10) {
        m.f(intentSender, "intentSender");
        this.f21810a = intentSender;
        this.f21811b = intent;
        this.f21812c = i4;
        this.f21813d = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        m.f(dest, "dest");
        dest.writeParcelable(this.f21810a, i4);
        dest.writeParcelable(this.f21811b, i4);
        dest.writeInt(this.f21812c);
        dest.writeInt(this.f21813d);
    }
}
