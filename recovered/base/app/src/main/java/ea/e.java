package ea;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.yo0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.android.gms.internal.play_billing.h implements da.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f20770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f20771c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServiceListener", 7);
        this.f20771c = fVar;
        this.f20770b = fVar;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean g1(Parcel parcel, int i4) {
        if (i4 != 1) {
            if (i4 != 2) {
                return false;
            }
            Parcelable.Creator creator = Bundle.CREATOR;
            s9.a.b(parcel);
            t tVar = this.f20770b.f20773b;
            tVar.getClass();
            tVar.c(new q(tVar, 0));
            return true;
        }
        Parcelable.Creator creator2 = Bundle.CREATOR;
        Bundle bundle = (Bundle) s9.a.a(parcel);
        s9.a.b(parcel);
        int i10 = bundle.getInt("hsdpStatusCode", 1);
        if (!bundle.containsKey("hsdpStatusCode")) {
            Log.w("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find status code");
        }
        String string = bundle.getString("targetPackage", "");
        if (Log.isLoggable("HsdpClientImpl", 4)) {
            Log.i("HsdpClientImpl", "HsdpServiceListener.onStateChange: " + i10 + " for target package: " + string);
        }
        if (string.isEmpty()) {
            Log.e("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find target package");
            return true;
        }
        f fVar = this.f20771c;
        switch (i10) {
            case 1:
                f.b(fVar, string, 4, new d(i10, 0, this, bundle.getString("errorMessage", "HSDP service unknown status"), string));
                return true;
            case 2:
                return true;
            case 3:
                f.b(fVar, string, 2, null);
                return true;
            case 4:
                f.b(fVar, string, 3, null);
                return true;
            case 5:
                f.b(fVar, string, 4, new cr0(14, this, string));
                return true;
            case 6:
                f.b(fVar, string, 4, new d(i10, 0, this, bundle.getString("errorMessage", "HSDP service error"), string));
                return true;
            case 7:
                f.b(fVar, string, 5, new yo0(19, this, string));
                return true;
            case 8:
                f.b(fVar, string, 4, new d(i10, 0, this, bundle.getString("errorMessage", "HSDP service cancelled"), string));
                return true;
            default:
                Log.w("HsdpClientImpl", "Ignoring HSDP service unsupported status code: " + i10 + " for target package: " + string);
                return true;
        }
    }
}
