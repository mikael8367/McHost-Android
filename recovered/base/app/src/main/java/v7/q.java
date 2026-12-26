package v7;

import android.os.Parcel;
import com.google.android.gms.internal.ads.uh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends uh implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f34164a;

    public q(a aVar) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.f34164a = aVar;
    }

    @Override // v7.u
    public final void c() {
        this.f34164a.u();
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        c();
        parcel2.writeNoException();
        return true;
    }
}
