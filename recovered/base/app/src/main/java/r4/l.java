package r4;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new q8.d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f31348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f31349d;

    public l(k entry) {
        kotlin.jvm.internal.m.f(entry, "entry");
        this.f31346a = entry.f31343f;
        this.f31347b = entry.f31339b.f31393f;
        this.f31348c = entry.a();
        Bundle bundle = new Bundle();
        this.f31349d = bundle;
        entry.E.c(bundle);
    }

    public final k a(Context context, v vVar, androidx.lifecycle.o hostLifecycleState, p pVar) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(hostLifecycleState, "hostLifecycleState");
        Bundle bundle = this.f31348c;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String id2 = this.f31346a;
        kotlin.jvm.internal.m.f(id2, "id");
        return new k(context, vVar, bundle2, hostLifecycleState, pVar, id2, this.f31349d);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        kotlin.jvm.internal.m.f(parcel, "parcel");
        parcel.writeString(this.f31346a);
        parcel.writeInt(this.f31347b);
        parcel.writeBundle(this.f31348c);
        parcel.writeBundle(this.f31349d);
    }

    public l(Parcel parcel) {
        String string = parcel.readString();
        kotlin.jvm.internal.m.c(string);
        this.f31346a = string;
        this.f31347b = parcel.readInt();
        this.f31348c = parcel.readBundle(l.class.getClassLoader());
        Bundle bundle = parcel.readBundle(l.class.getClassLoader());
        kotlin.jvm.internal.m.c(bundle);
        this.f31349d = bundle;
    }
}
