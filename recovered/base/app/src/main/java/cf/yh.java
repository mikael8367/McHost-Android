package cf;

import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yh implements kg.c {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5374a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5379f;

    public /* synthetic */ yh(File file, kotlin.jvm.internal.b0 b0Var, zh zhVar, String str, kotlin.jvm.internal.b0 b0Var2, ai aiVar, kg.c cVar, kotlin.jvm.internal.a0 a0Var, kg.c cVar2) {
        this.f5375b = file;
        this.f5376c = b0Var;
        this.f5378e = zhVar;
        this.f5379f = str;
        this.f5377d = b0Var2;
        this.C = aiVar;
        this.D = cVar;
        this.F = a0Var;
        this.E = cVar2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws IOException {
        switch (this.f5374a) {
            case 0:
                File file = (File) this.f5375b;
                kotlin.jvm.internal.b0 b0Var = (kotlin.jvm.internal.b0) this.f5376c;
                zh zhVar = (zh) this.f5378e;
                String str = (String) this.f5379f;
                kotlin.jvm.internal.b0 b0Var2 = (kotlin.jvm.internal.b0) this.f5377d;
                ai aiVar = (ai) this.C;
                kg.c cVar = (kg.c) this.D;
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) this.F;
                kg.c cVar2 = (kg.c) this.E;
                InputStream input = (InputStream) obj;
                kotlin.jvm.internal.m.f(input, "input");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i4 = input.read(bArr);
                        if (i4 < 0) {
                            fileOutputStream.close();
                        } else {
                            long j = ((long) i4) + b0Var.f26124a;
                            b0Var.f26124a = j;
                            if (j > zhVar.f5450b) {
                                throw new IllegalStateException(str + " download is larger than expected.");
                            }
                            fileOutputStream.write(bArr, 0, i4);
                            float f10 = b0Var2.f26124a + b0Var.f26124a;
                            Iterator it = aiVar.f3248c.iterator();
                            long j10 = 0;
                            while (it.hasNext()) {
                                j10 += ((zh) it.next()).f5450b;
                                bArr = bArr;
                            }
                            byte[] bArr2 = bArr;
                            float f11 = f10 / j10;
                            cVar.invoke(Float.valueOf(l3.m(f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.99f)));
                            int i10 = (((int) (f11 * 100)) / 10) * 10;
                            if (i10 > a0Var.f26120a) {
                                a0Var.f26120a = i10;
                                cVar2.invoke(qf.c.b(new Object[]{str, Integer.valueOf(i10)}, R.string.cf_p_downloading_pct, "Downloading %1$s: %2$d %%"));
                            }
                            bArr = bArr2;
                        }
                        break;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(fileOutputStream, th2);
                        throw th3;
                    }
                }
                break;
            default:
                List list = (List) this.f5375b;
                zg.d dVar = (zg.d) this.f5376c;
                ze.u uVar = (ze.u) this.f5377d;
                l0.h2 h2Var = (l0.h2) this.f5378e;
                l0.t0 t0Var = (l0.t0) this.f5379f;
                l0.h2 h2Var2 = (l0.h2) this.C;
                l0.h2 h2Var3 = (l0.h2) this.D;
                l0.t0 t0Var2 = (l0.t0) this.E;
                l0.t0 t0Var3 = (l0.t0) this.F;
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                y.f.a(LazyColumn, null, new t0.a(200271556, new ze.b0(dVar, uVar, h2Var, t0Var, 1), true), 3);
                if (((Boolean) h2Var.getValue()).booleanValue() && !((Boolean) h2Var2.getValue()).booleanValue()) {
                    y.f.a(LazyColumn, null, new t0.a(-2122000609, new ef.b1(t0Var, 14), true), 3);
                }
                if (((String) h2Var3.getValue()).length() > 0) {
                    y.f.a(LazyColumn, null, new t0.a(983830166, new kf.a0(h2Var3, 1), true), 3);
                }
                y.f.a(LazyColumn, null, new t0.a(-695613189, new af.t0(16, dVar, uVar), true), 3);
                if (list.isEmpty()) {
                    y.f.a(LazyColumn, null, ze.c.f37265n, 3);
                }
                LazyColumn.b(list.size(), new v.a2(6, new ue.u(16), list), new af.a2(27, list), new t0.a(-632812321, new lf.y2(list, t0Var2, 1), true));
                y.f.a(LazyColumn, null, new t0.a(-809223684, new ef.b1(t0Var3, 15), true), 3);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ yh(List list, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.h2 h2Var, l0.h2 h2Var2, l0.h2 h2Var3, ze.u uVar, zg.d dVar) {
        this.f5375b = list;
        this.f5376c = dVar;
        this.f5377d = uVar;
        this.f5378e = h2Var;
        this.f5379f = t0Var;
        this.C = h2Var2;
        this.D = h2Var3;
        this.E = t0Var2;
        this.F = t0Var3;
    }
}
