package y8;

import cf.t5;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.measurement.sa;
import com.google.android.gms.tasks.Task;
import w8.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends i {
    public static final zu H = new zu("ClientNotification.API", (t5) new sa(9), new com.google.android.gms.common.api.d());
    public static final zu I = new zu("ClientTelemetry.API", (t5) new sa(10), new com.google.android.gms.common.api.d());

    public Task d(n nVar) {
        m mVarD = m.d();
        mVarD.f6018a = new v8.d[]{n9.b.f28419a};
        mVarD.f6019b = false;
        mVarD.f6021d = new n6.a(nVar, 22);
        return c(2, mVarD.c());
    }
}
