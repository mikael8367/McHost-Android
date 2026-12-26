package e6;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.StatFs;
import cf.l3;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import hg.l;
import java.io.File;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import ph.u;
import ph.y;
import t6.j;
import ug.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f20729b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(f fVar, int i4) {
        super(0);
        this.f20728a = i4;
        this.f20729b = fVar;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4;
        int largeMemoryClass;
        h6.g gVar;
        switch (this.f20728a) {
            case 0:
                Context context = this.f20729b.f20731a;
                Bitmap.Config[] configArr = t6.e.f32838a;
                double d10 = 0.2d;
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    m.c(systemService);
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d10 = 0.15d;
                    }
                } catch (Exception unused) {
                }
                int i10 = 0;
                a8.g gVar2 = new a8.g(16, (byte) 0);
                if (d10 > 0.0d) {
                    Bitmap.Config[] configArr2 = t6.e.f32838a;
                    try {
                        Object systemService2 = context.getSystemService((Class<Object>) ActivityManager.class);
                        m.c(systemService2);
                        ActivityManager activityManager = (ActivityManager) systemService2;
                        largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    } catch (Exception unused2) {
                        largeMemoryClass = 256;
                    }
                    double d11 = d10 * ((double) largeMemoryClass);
                    double d12 = 1024;
                    i4 = (int) (d11 * d12 * d12);
                    break;
                } else {
                    i4 = 0;
                }
                return new n6.e(i4 > 0 ? new j7(i4, gVar2) : new n6.a(gVar2, i10), gVar2);
            default:
                j jVar = j.f32853a;
                Context context2 = this.f20729b.f20731a;
                synchronized (jVar) {
                    try {
                        gVar = j.f32854b;
                        if (gVar == null) {
                            u uVar = ph.n.f30022a;
                            bh.e eVar = p0.f33590a;
                            bh.d dVar = bh.d.f2868b;
                            Bitmap.Config[] configArr3 = t6.e.f32838a;
                            File cacheDir = context2.getCacheDir();
                            if (cacheDir == null) {
                                throw new IllegalStateException("cacheDir == null");
                            }
                            cacheDir.mkdirs();
                            File fileC = l.C(cacheDir);
                            String str = y.f30042b;
                            y yVarN = kj.e.n(fileC);
                            long jO = 10485760;
                            try {
                                File file = yVarN.toFile();
                                file.mkdir();
                                StatFs statFs = new StatFs(file.getAbsolutePath());
                                jO = l3.o((long) (0.02d * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), 10485760L, 262144000L);
                                break;
                            } catch (Exception unused3) {
                            }
                            h6.g gVar3 = new h6.g(jO, uVar, yVarN, dVar);
                            j.f32854b = gVar3;
                            gVar = gVar3;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return gVar;
        }
    }
}
