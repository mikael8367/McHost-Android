package df;

import com.mcdroid.service.ServerService;
import java.io.IOException;
import java.util.List;
import qf.t4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w2 implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ServerService f20261b;

    public /* synthetic */ w2(ServerService serverService, int i4) {
        this.f20260a = i4;
        this.f20261b = serverService;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) throws IOException {
        Object objD;
        int i4 = this.f20260a;
        vf.r rVar = vf.r.f34459a;
        ServerService serverService = this.f20261b;
        switch (i4) {
            case 0:
                String strH = l.c.h("[McHost] ", (String) obj);
                List list = ServerService.f18777k0;
                serverService.l(strH);
                return rVar;
            case 1:
                List list2 = ServerService.f18777k0;
                serverService.m((xe.b) obj);
                return rVar;
            case 2:
                return (((Boolean) obj).booleanValue() && (objD = ServerService.d(serverService, cVar)) == bg.a.f2840a) ? objD : rVar;
            default:
                if (kotlin.jvm.internal.m.a((String) obj, "Online")) {
                    List list3 = ServerService.f18777k0;
                    t4 t4Var = (t4) serverService.Y.getValue();
                    if (((Boolean) t4Var.f31025a.invoke()).booleanValue()) {
                        t4Var.f31026b.invoke(Boolean.FALSE);
                    }
                }
                return rVar;
        }
    }
}
