package x9;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.h6;
import com.google.android.gms.internal.measurement.i6;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v2 extends h6 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f35784a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(c3 c3Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f35784a = atomicReference;
    }

    @Override // x9.j0
    public final void A3(List list) {
        AtomicReference atomicReference = this.f35784a;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean m(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(o3.CREATOR);
        i6.d(parcel);
        A3(arrayListCreateTypedArrayList);
        return true;
    }
}
