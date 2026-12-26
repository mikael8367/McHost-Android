package r8;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.n;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends BasePendingResult {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f31509p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, int i4) {
        super(lVar);
        this.f31509p = i4;
        z.i(lVar, "GoogleApiClient must not be null");
        z.i(o8.a.f28572a, "Api must not be null");
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ n p(Status status) {
        int i4 = this.f31509p;
        return status;
    }

    public final void v(com.google.android.gms.common.api.c cVar) {
        switch (this.f31509p) {
            case 0:
                e eVar = (e) cVar;
                k kVar = (k) eVar.m();
                f fVar = new f(this, 0);
                GoogleSignInOptions googleSignInOptions = eVar.A;
                Parcel parcelM = kVar.M();
                int i4 = l9.g.f26552a;
                parcelM.writeStrongBinder(fVar);
                l9.g.c(parcelM, googleSignInOptions);
                kVar.Z(parcelM, 102);
                break;
            default:
                e eVar2 = (e) cVar;
                k kVar2 = (k) eVar2.m();
                f fVar2 = new f(this, 1);
                GoogleSignInOptions googleSignInOptions2 = eVar2.A;
                Parcel parcelM2 = kVar2.M();
                int i10 = l9.g.f26552a;
                parcelM2.writeStrongBinder(fVar2);
                l9.g.c(parcelM2, googleSignInOptions2);
                kVar2.Z(parcelM2, 103);
                break;
        }
    }

    public final void w(Status status) {
        z.a("Failed result must not be success", !status.e());
        s(p(status));
    }
}
