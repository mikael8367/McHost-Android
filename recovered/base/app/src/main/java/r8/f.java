package r8;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.play_billing.h implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f31508c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, int i4) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 2);
        this.f31507b = i4;
        this.f31508c = gVar;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean E0(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 101:
                l9.g.b(parcel);
                throw new UnsupportedOperationException();
            case 102:
                Status status = (Status) l9.g.a(parcel, Status.CREATOR);
                l9.g.b(parcel);
                u2(status);
                break;
            case 103:
                Status status2 = (Status) l9.g.a(parcel, Status.CREATOR);
                l9.g.b(parcel);
                Q1(status2);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // r8.j
    public void Q1(Status status) {
        switch (this.f31507b) {
            case 1:
                this.f31508c.s(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // r8.j
    public void u2(Status status) {
        switch (this.f31507b) {
            case 0:
                this.f31508c.s(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
