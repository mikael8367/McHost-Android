package df;

import com.mcdroid.service.ServerProcess;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20081b;

    public /* synthetic */ o1(ServerProcess serverProcess, int i4) {
        this.f20080a = i4;
        this.f20081b = serverProcess;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f20080a) {
            case 0:
                File file = new File(this.f20081b.f18732c.getFilesDir(), "mcdroid_tmp");
                file.mkdirs();
                return file;
            case 1:
                return Boolean.valueOf(this.f20081b.C);
            default:
                xe.i iVar = (xe.i) this.f20081b.W.f36175a.getValue();
                return Boolean.valueOf((iVar == xe.i.f35980a || iVar == xe.i.f35983d) ? false : true);
        }
    }
}
