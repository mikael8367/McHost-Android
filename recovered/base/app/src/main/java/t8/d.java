package t8;

import android.os.BadParcelableException;
import android.os.Parcel;
import cf.pc;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.play_billing.h;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f32879b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.blockstore.restorecredential.internal.IClearRestoreCredentialCallback", 3);
        this.f32879b = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean i0(Parcel parcel, int i4) {
        if (i4 != 1) {
            return false;
        }
        Status status = (Status) m9.b.a(parcel, Status.CREATOR);
        boolean z2 = parcel.readInt() != 0;
        int i10 = m9.b.f28134a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(l.c.e(iDataAvail, "Parcel data not fully consumed, unread size: "));
        }
        m.f(status, "status");
        pc.t(status, Boolean.valueOf(z2), this.f32879b);
        return true;
    }
}
