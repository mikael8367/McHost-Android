package u6;

import android.os.Parcel;
import com.google.android.gms.internal.play_billing.a5;
import com.google.android.gms.internal.play_billing.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a5 f33278b;

    public f(a5 a5Var) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", 0);
        this.f33278b = a5Var;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean Z(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        int i10 = parcel.readInt();
        h.m0(parcel);
        this.f33278b.a(Integer.valueOf(i10));
        return true;
    }
}
