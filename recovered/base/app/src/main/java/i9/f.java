package i9;

import cf.pc;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.play_billing.h;
import com.google.android.gms.tasks.TaskCompletionSource;
import h9.m;
import h9.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f23691c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i4, TaskCompletionSource taskCompletionSource) {
        super(6);
        this.f23690b = i4;
        this.f23691c = taskCompletionSource;
        attachInterface(this, "com.google.android.gms.identitycredentials.internal.IIdentityCredentialCallbacks");
    }

    @Override // i9.a
    public void U(Status status, m mVar) {
        switch (this.f23690b) {
            case 1:
                kotlin.jvm.internal.m.f(status, "status");
                pc.t(status, mVar, this.f23691c);
                return;
            default:
                kotlin.jvm.internal.m.f(status, "status");
                throw new UnsupportedOperationException();
        }
    }

    @Override // i9.a
    public void U0(Status status, h9.f fVar) {
        kotlin.jvm.internal.m.f(status, "status");
        throw new UnsupportedOperationException();
    }

    @Override // i9.a
    public void W3(Status status, h9.c cVar) {
        switch (this.f23690b) {
            case 0:
                kotlin.jvm.internal.m.f(status, "status");
                pc.t(status, cVar, this.f23691c);
                return;
            default:
                kotlin.jvm.internal.m.f(status, "status");
                throw new UnsupportedOperationException();
        }
    }

    @Override // i9.a
    public void r0(Status status, r rVar) {
        kotlin.jvm.internal.m.f(status, "status");
        throw new UnsupportedOperationException();
    }
}
