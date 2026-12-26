package af;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import cf.be;
import cf.of;
import cf.rf;
import cf.uf;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f514a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f519f;

    public /* synthetic */ e1(Context context, PowerManager powerManager, l0.t0 t0Var, l0.t0 t0Var2, l0.x0 x0Var) {
        this.f517d = context;
        this.f518e = powerManager;
        this.f515b = t0Var;
        this.f516c = t0Var2;
        this.f519f = x0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg.c
    public final Object invoke(Object obj) throws NoSuchAlgorithmException, IOException {
        int i4 = this.f514a;
        int i10 = 29;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f518e;
        Object obj3 = this.f517d;
        Object obj4 = this.f516c;
        Object obj5 = this.f515b;
        Object obj6 = this.f519f;
        switch (i4) {
            case 0:
                l0.t0 t0Var = (l0.t0) obj4;
                c1.c cVar = (c1.c) obj;
                o2 o2Var = (o2) ((l0.t0) obj5).getValue();
                double d10 = o2Var.f727a;
                float fD = c1.c.d(cVar.f2940a) - (((int) (((m2.k) t0Var.getValue()).f28117a >> 32)) / 2.0f);
                float f10 = o2Var.f729c;
                c.r((p3) obj6, (l0.t0) obj3, (l0.t0) obj2, d10 + ((double) (fD / f10)), o2Var.f728b + ((double) ((c1.c.e(cVar.f2940a) - (((int) (((m2.k) t0Var.getValue()).f28117a & 4294967295L)) / 2.0f)) / f10)));
                return rVar;
            case 1:
                ug.e0.D((zg.d) obj3, null, null, new l2((n2) obj2, (xe.g) obj6, ((Boolean) obj).booleanValue(), (l0.t0) obj5, (l0.t0) obj4, (ag.c) null), 3);
                return rVar;
            case 2:
                cf.j jVar = (cf.j) obj5;
                OkHttpClient okHttpClient = (OkHttpClient) obj4;
                cf.i iVar = (cf.i) obj3;
                ug.i1 i1Var = (ug.i1) obj2;
                File file = (File) obj6;
                Response r7 = (Response) obj;
                cf.q qVar = cf.q.f4643a;
                kotlin.jvm.internal.m.f(r7, "r");
                ResponseBody responseBody = r7.C;
                if (responseBody == null) {
                    throw new be("Empty " + cf.q.g(jVar) + " download.", null);
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                uf ufVar = new uf(responseBody.k(), rf.b(okHttpClient, r7.f29032a.f29015a, (8 & 4) != 0 ? null : "McHost/1.2.110 (contact: mchostappsupport@gmail.com)", new of(0)), new cf.h(i1Var, 0), null, 24);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[65536];
                        long j = 0;
                        while (true) {
                            int i11 = ufVar.read(bArr);
                            if (i11 < 0) {
                                fileOutputStream.getFD().sync();
                                fileOutputStream.close();
                                ufVar.close();
                                byte[] bArrDigest = messageDigest.digest();
                                kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                if (kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new l(i10), 30), iVar.f3945d)) {
                                    return rVar;
                                }
                                throw new be(cf.q.g(jVar).concat(" download was damaged. Please retry."), null);
                            }
                            j += (long) i11;
                            if (j > 209715200) {
                                throw new be(cf.q.g(jVar) + " download is too large.", null);
                            }
                            messageDigest.update(bArr, 0, i11);
                            fileOutputStream.write(bArr, 0, i11);
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            v6.a.e(fileOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(ufVar, th4);
                        throw th5;
                    }
                }
                break;
            case 3:
                Context context = (Context) obj3;
                PowerManager powerManager = (PowerManager) obj2;
                final l0.x0 x0Var = (l0.x0) obj6;
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                PowerManager.OnThermalStatusChangedListener onThermalStatusChangedListener = null;
                com.google.android.gms.common.api.internal.t tVar = new com.google.android.gms.common.api.internal.t(powerManager, (l0.t0) obj5);
                u2.b.b(context, tVar, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"), 4);
                jf.m mVar = new jf.m(context, (l0.t0) obj4, new Handler(Looper.getMainLooper()));
                context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, mVar);
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 29) {
                    onThermalStatusChangedListener = new PowerManager.OnThermalStatusChangedListener() { // from class: jf.l
                        @Override // android.os.PowerManager.OnThermalStatusChangedListener
                        public final void onThermalStatusChanged(int i13) {
                            x0Var.i(i13);
                        }
                    };
                }
                jf.l lVar = onThermalStatusChangedListener;
                if (i12 >= 29 && lVar != 0) {
                    powerManager.addThermalStatusListener(context.getMainExecutor(), lVar);
                }
                return new jf.n(context, tVar, mVar, lVar, powerManager);
            case 4:
                d.o oVar = (d.o) obj3;
                l0.t0 t0Var2 = (l0.t0) obj5;
                l0.t0 t0Var3 = (l0.t0) obj4;
                ug.c0 c0Var = (ug.c0) obj2;
                e.h hVar = (e.h) obj6;
                l0.d0 DisposableEffect2 = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect2, "$this$DisposableEffect");
                if (oVar == null) {
                    return new lf.r2();
                }
                g.d dVar = new g.d(t0Var2, t0Var3, c0Var, hVar, 1);
                oVar.getLifecycle().a(dVar);
                return new d0.q1(2, oVar, dVar);
            default:
                String message = (String) obj;
                kotlin.jvm.internal.m.f(message, "message");
                lf.u2.Q((l0.x0) obj6, (l0.t0) obj5, (l0.t0) obj4, "create_failed", "add_server");
                lf.u2.w((l0.t0) obj3, false);
                ((l0.t0) obj2).setValue(message);
                return rVar;
        }
    }

    public /* synthetic */ e1(cf.j jVar, OkHttpClient okHttpClient, cf.i iVar, ug.i1 i1Var, File file) {
        this.f515b = jVar;
        this.f516c = okHttpClient;
        this.f517d = iVar;
        this.f518e = i1Var;
        this.f519f = file;
    }

    public /* synthetic */ e1(d.o oVar, l0.t0 t0Var, l0.t0 t0Var2, ug.c0 c0Var, e.h hVar) {
        this.f517d = oVar;
        this.f515b = t0Var;
        this.f516c = t0Var2;
        this.f518e = c0Var;
        this.f519f = hVar;
    }

    public /* synthetic */ e1(l0.t0 t0Var, l0.t0 t0Var2, p3 p3Var, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f515b = t0Var;
        this.f516c = t0Var2;
        this.f519f = p3Var;
        this.f517d = t0Var3;
        this.f518e = t0Var4;
    }

    public /* synthetic */ e1(l0.x0 x0Var, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f519f = x0Var;
        this.f515b = t0Var;
        this.f516c = t0Var2;
        this.f517d = t0Var3;
        this.f518e = t0Var4;
    }

    public /* synthetic */ e1(zg.d dVar, n2 n2Var, xe.g gVar, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f517d = dVar;
        this.f518e = n2Var;
        this.f519f = gVar;
        this.f515b = t0Var;
        this.f516c = t0Var2;
    }
}
