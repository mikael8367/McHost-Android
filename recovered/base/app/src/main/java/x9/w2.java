package x9;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.h6;
import com.google.android.gms.internal.measurement.i6;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w2 extends h6 implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f35803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3 f35804b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(c3 c3Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f35803a = atomicReference;
        this.f35804b = c3Var;
    }

    @Override // x9.l0
    public final void H2(t3 t3Var) {
        AtomicReference atomicReference = this.f35803a;
        synchronized (atomicReference) {
            t0 t0Var = ((j1) this.f35804b.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.J.f(Integer.valueOf(t3Var.f35757a.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(t3Var);
            atomicReference.notifyAll();
        }
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 2) {
            return false;
        }
        t3 t3Var = (t3) i6.a(parcel, t3.CREATOR);
        i6.d(parcel);
        H2(t3Var);
        return true;
    }
}
