package k9;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBinder f25502a;

    public c(IBinder iBinder) {
        this.f25502a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f25502a;
    }
}
