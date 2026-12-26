package l9;

import android.os.Parcel;
import cf.pc;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends com.google.android.gms.internal.play_billing.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f26547b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.common.api.internal.IStatusCallback", 4);
        this.f26547b = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean B0(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        Status status = (Status) n9.a.a(parcel, Status.CREATOR);
        n9.a.b(parcel);
        pc.t(status, null, this.f26547b);
        return true;
    }
}
