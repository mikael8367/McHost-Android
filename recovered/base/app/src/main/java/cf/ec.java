package cf;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ec extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ File f3608c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec(File file, ag.c cVar, int i4) {
        super(2, cVar);
        this.f3606a = i4;
        this.f3608c = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f3606a) {
            case 0:
                return new ec(this.f3608c, cVar, 0);
            default:
                return new ec(this.f3608c, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f3606a) {
            case 0:
                break;
        }
        return ((ec) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws ErrnoException {
        int i4 = this.f3606a;
        vf.r rVar = vf.r.f34459a;
        File file = this.f3608c;
        int i10 = 0;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i11 = this.f3607b;
                if (i11 != 0 && i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                while (file.exists() && !sg.r.Y(sg.k.O0(hg.l.A(new File(file, AndroidDynamicDeviceInfoDataSource.KEY_STAT_CONTENT)), ") "), "Z", false)) {
                    this.f3607b = 1;
                    if (ug.e0.n(50L, this) == aVar) {
                        return aVar;
                    }
                }
                return rVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i12 = this.f3607b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                File file2 = new File(file, "installer.pid");
                if (!file2.isFile()) {
                    return rVar;
                }
                if (file2.length() > 16) {
                    throw new IllegalArgumentException("Invalid installer process record.");
                }
                Integer numA0 = sg.r.a0(sg.k.V0(hg.l.A(file2)).toString());
                if (numA0 == null) {
                    throw new IllegalStateException("Invalid installer PID.");
                }
                int iIntValue = numA0.intValue();
                if (iIntValue <= 1) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                File file3 = new File(l.c.e(iIntValue, "/proc/"));
                if (!file3.exists() || !sg.k.G0(hg.l.A(new File(file3, "cmdline")), new char[]{0}, 6).contains(new File(file, "official-loader-installer.jar").getAbsolutePath())) {
                    return rVar;
                }
                Os.kill(iIntValue, OsConstants.SIGKILL);
                ec ecVar = new ec(file3, null, i10);
                this.f3607b = 1;
                return ug.e0.Q(5000L, ecVar, this) == aVar2 ? aVar2 : rVar;
        }
    }
}
