package k9;

import android.content.Context;
import cf.t5;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.m;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.measurement.sa;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i implements n8.a {
    public static final zu J = new zu("AppSet.API", (t5) new sa(2), new com.google.android.gms.common.api.d());
    public final Context H;
    public final v8.f I;

    public g(Context context, v8.f fVar) {
        super(context, J, com.google.android.gms.common.api.b.f5942l, h.f5951c);
        this.H = context;
        this.I = fVar;
    }

    @Override // n8.a
    public final Task a() {
        if (this.I.d(this.H, 212800000) != 0) {
            return Tasks.forException(new com.google.android.gms.common.api.e(new Status(17, null, null, null)));
        }
        m mVarD = m.d();
        mVarD.f6018a = new v8.d[]{n8.d.f28416a};
        mVarD.f6021d = new zb.d(this);
        mVarD.f6019b = false;
        mVarD.f6020c = 27601;
        return c(0, mVarD.c());
    }
}
