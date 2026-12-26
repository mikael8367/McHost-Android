package l9;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import cf.j3;
import cf.t5;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.measurement.sa;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends com.google.android.gms.common.api.i {
    public static final zu I = new zu("Auth.Api.Identity.SignIn.API", (t5) new sa(3), new com.google.android.gms.common.api.d());
    public final String H;

    public c(Context context, p8.k kVar) {
        super(context, I, kVar, com.google.android.gms.common.api.h.f5951c);
        this.H = f.a();
    }

    public final p8.i d(Intent intent) throws com.google.android.gms.common.api.e {
        Status status = Status.C;
        if (intent == null) {
            throw new com.google.android.gms.common.api.e(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : j3.g(byteArrayExtra, creator));
        if (status2 == null) {
            throw new com.google.android.gms.common.api.e(Status.E);
        }
        if (!status2.e()) {
            throw new com.google.android.gms.common.api.e(status2);
        }
        Parcelable.Creator<p8.i> creator2 = p8.i.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        p8.i iVar = (p8.i) (byteArrayExtra2 != null ? j3.g(byteArrayExtra2, creator2) : null);
        if (iVar != null) {
            return iVar;
        }
        throw new com.google.android.gms.common.api.e(status);
    }
}
