package cf;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.File;
import java.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f3556b;

    public /* synthetic */ e(File file, int i4) {
        this.f3555a = i4;
        this.f3556b = file;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f3555a) {
            case 0:
                File file = (File) obj;
                return Boolean.valueOf(file.isDirectory() && !kotlin.jvm.internal.m.a(file.getCanonicalFile(), this.f3556b.getCanonicalFile()));
            case 1:
                return sg.r.U(this.f3556b.toPath().relativize((Path) obj).toString(), '\\', '/');
            default:
                String line = (String) obj;
                kotlin.jvm.internal.m.f(line, "line");
                File file2 = this.f3556b;
                if (file2.length() < 524288) {
                    try {
                        hg.l.r(file2, sg.k.T0(CommonGatewayClient.CODE_400, line).concat("\n"));
                    } catch (Throwable th2) {
                        n5.i(th2);
                    }
                    break;
                }
                return vf.r.f34459a;
        }
    }
}
