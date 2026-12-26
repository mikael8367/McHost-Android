package df;

import android.content.SharedPreferences;
import android.os.PowerManager;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import java.util.List;
import qf.t4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ServerService f19881b;

    public /* synthetic */ g2(ServerService serverService, int i4) {
        this.f19880a = i4;
        this.f19881b = serverService;
    }

    @Override // kg.a
    public final Object invoke() {
        boolean z2;
        switch (this.f19880a) {
            case 0:
                ServerProcess serverProcess = this.f19881b.f18785f;
                return Boolean.valueOf(serverProcess != null && serverProcess.o0());
            case 1:
                ServerService serverService = this.f19881b;
                List list = ServerService.f18777k0;
                Object systemService = serverService.getSystemService("power");
                kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                return new o3((PowerManager) systemService);
            case 2:
                ServerService serverService2 = this.f19881b;
                List list2 = ServerService.f18777k0;
                SharedPreferences sharedPreferences = serverService2.getSharedPreferences("relay_time_notice", 0);
                return new t4(new af.y(sharedPreferences, 21), new af.i(sharedPreferences, 20));
            case 3:
                z2 = this.f19881b.f18779b0;
                break;
            case 4:
                ServerProcess serverProcess2 = this.f19881b.f18785f;
                return Boolean.valueOf(serverProcess2 != null && serverProcess2.o0());
            default:
                z2 = this.f19881b.f18779b0;
                break;
        }
        return Boolean.valueOf(z2);
    }
}
