package df;

import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends ag.a implements ug.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19767a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19768b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(ServerProcess serverProcess) {
        super(ug.z.f33624a);
        this.f19768b = serverProcess;
    }

    @Override // ug.a0
    public final void handleException(ag.h hVar, Throwable th2) {
        int i4 = this.f19767a;
        Object obj = this.f19768b;
        switch (i4) {
            case 0:
                ((ServerProcess) obj).s0("Internal error: " + th2.getMessage(), xe.a.f35934c);
                break;
            case 1:
                ServerService serverService = (ServerService) obj;
                String message = th2.getMessage();
                if (message == null) {
                    message = th2.getClass().getSimpleName();
                }
                String strConcat = "[McHost] Internal service error: ".concat(message);
                List list = ServerService.f18777k0;
                serverService.l(strConcat);
                break;
            default:
                ((e6.i) obj).getClass();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(ServerService serverService) {
        super(ug.z.f33624a);
        this.f19768b = serverService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(e6.i iVar) {
        super(ug.z.f33624a);
        this.f19768b = iVar;
    }
}
