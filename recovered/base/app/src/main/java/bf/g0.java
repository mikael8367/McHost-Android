package bf;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import cf.be;
import cf.n5;
import cf.ne;
import cf.p4;
import cf.t3;
import cf.wa;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.Response;
import okhttp3.ResponseBody;
import qf.w4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2447e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, ag.c cVar) {
        super(2, cVar);
        this.f2443a = 10;
        this.f2447e = context;
        this.f2444b = t0Var;
        this.f2445c = t0Var2;
        this.f2446d = t0Var3;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2443a) {
            case 0:
                return new g0((l0) this.f2446d, (Context) this.f2447e, (l0.t0) this.f2444b, (l0.t0) this.f2445c, cVar, 0);
            case 1:
                return new g0((l0.t0) this.f2444b, (l0.t0) this.f2445c, this.f2446d, (l0.t0) this.f2447e, cVar, 1);
            case 2:
                return new g0((LinkedHashMap) this.f2446d, (File) this.f2447e, (List) this.f2444b, (LinkedHashMap) this.f2445c, cVar, 2);
            case 3:
                g0 g0Var = new g0((ne) this.f2447e, (File) this.f2444b, (kg.c) this.f2445c, cVar, 3);
                g0Var.f2446d = obj;
                return g0Var;
            case 4:
                return new g0((we.b) this.f2446d, (wa) this.f2447e, (xe.g) this.f2444b, (kotlin.jvm.internal.c0) this.f2445c, cVar, 4);
            case 5:
                g0 g0Var2 = new g0((n1.a0) this.f2447e, (d0.h1) this.f2444b, (f0.k1) this.f2445c, cVar, 5);
                g0Var2.f2446d = obj;
                return g0Var2;
            case 6:
                g0 g0Var3 = new g0((ServerProcess) this.f2447e, (gf.l2) this.f2444b, (ServerService) this.f2445c, cVar, 6);
                g0Var3.f2446d = obj;
                return g0Var3;
            case 7:
                return new g0((l0.t0) this.f2444b, (l0.t0) this.f2445c, this.f2446d, (l0.t0) this.f2447e, cVar, 7);
            case 8:
                g0 g0Var4 = new g0((String) this.f2447e, (cf.q3) this.f2444b, (File) this.f2445c, cVar, 8);
                g0Var4.f2446d = obj;
                return g0Var4;
            case 9:
                g0 g0Var5 = new g0((Context) this.f2447e, (xe.g) this.f2444b, (Uri) this.f2445c, cVar, 9);
                g0Var5.f2446d = obj;
                return g0Var5;
            case 10:
                return new g0((Context) this.f2447e, (l0.t0) this.f2444b, (l0.t0) this.f2445c, (l0.t0) this.f2446d, cVar);
            case 11:
                g0 g0Var6 = new g0((hf.n) this.f2444b, (kotlin.jvm.internal.x) this.f2445c, (Context) this.f2447e, cVar);
                g0Var6.f2446d = obj;
                return g0Var6;
            default:
                return new g0((t.y0) this.f2446d, (Map) this.f2447e, (l0.h2) this.f2444b, (s4.i) this.f2445c, cVar, 12);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.f2443a) {
            case 0:
                g0 g0Var = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                g0Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                g0 g0Var2 = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                g0Var2.invokeSuspend(rVar2);
                return rVar2;
            case 2:
                g0 g0Var3 = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar3 = vf.r.f34459a;
                g0Var3.invokeSuspend(rVar3);
                return rVar3;
            case 3:
                g0 g0Var4 = (g0) create((Response) obj, (ag.c) obj2);
                vf.r rVar4 = vf.r.f34459a;
                g0Var4.invokeSuspend(rVar4);
                return rVar4;
            case 4:
                ((g0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return null;
            case 5:
                g0 g0Var5 = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar5 = vf.r.f34459a;
                g0Var5.invokeSuspend(rVar5);
                return rVar5;
            case 6:
                g0 g0Var6 = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar6 = vf.r.f34459a;
                g0Var6.invokeSuspend(rVar6);
                return rVar6;
            case 7:
                g0 g0Var7 = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar7 = vf.r.f34459a;
                g0Var7.invokeSuspend(rVar7);
                return rVar7;
            case 8:
                return ((g0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((g0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                g0 g0Var8 = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar8 = vf.r.f34459a;
                g0Var8.invokeSuspend(rVar8);
                return rVar8;
            case 11:
                return ((g0) create((xe.j) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                g0 g0Var9 = (g0) create((ug.c0) obj, (ag.c) obj2);
                vf.r rVar9 = vf.r.f34459a;
                g0Var9.invokeSuspend(rVar9);
                return rVar9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0483  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws IOException {
        Object next;
        String str;
        Object objI;
        Object objI2;
        Object objI3;
        int i4 = 2;
        int i10 = 1;
        int i11 = 0;
        String str2 = 0;
        str2 = 0;
        str2 = 0;
        str2 = 0;
        switch (this.f2443a) {
            case 0:
                Context context = (Context) this.f2447e;
                vf.r rVar = vf.r.f34459a;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                if (((Boolean) ((l0.t0) this.f2444b).getValue()).booleanValue()) {
                    xg.h1 h1Var = ((l0) this.f2446d).f2542k;
                    Boolean bool = Boolean.FALSE;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                    Set set = i.f2480a;
                    int i12 = Build.VERSION.SDK_INT;
                    kotlin.jvm.internal.m.f(context, "context");
                    if (i12 >= 33 && u2.b.a(context, "android.permission.POST_NOTIFICATIONS") != 0) {
                        i10 = 0;
                    }
                    boolean z2 = context.getSharedPreferences("retention_signals", 0).getBoolean("notifications_asked", false);
                    if (i12 >= 33 && i10 == 0 && !z2) {
                        ((l0.t0) this.f2445c).setValue(Boolean.TRUE);
                    }
                }
                return rVar;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                String str3 = (String) ((l0.t0) this.f2444b).getValue();
                if (str3 != null) {
                    l0.t0 t0Var = (l0.t0) this.f2445c;
                    p3 p3Var = (p3) this.f2446d;
                    l0.t0 t0Var2 = (l0.t0) this.f2447e;
                    Iterator it = ((List) t0Var.getValue()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            r0 r0Var = (r0) next;
                            if (!kotlin.jvm.internal.m.a(r0Var.f2687a, str3) || !r0Var.f2690d) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    r0 r0Var2 = (r0) next;
                    if (r0Var2 != null) {
                        String str4 = r0Var2.f2688b;
                        t0Var2.setValue(str4);
                        p3Var.d(str4);
                        e2.f2424c.j(null);
                    }
                }
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2446d;
                File file = (File) this.f2447e;
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.f2445c;
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    long jLongValue = ((Number) entry.getKey()).longValue();
                    vf.g gVar = (vf.g) entry.getValue();
                    cf.k0 k0Var = (cf.k0) gVar.f34445a;
                    cf.h0 h0Var = (cf.h0) gVar.f34446b;
                    File file2 = new File(file, h0Var.f3834d);
                    if (file2.exists() || !((File) wf.z.m0(new Long(jLongValue), linkedHashMap2)).renameTo(file2)) {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI = context2.getString(R.string.cf_e_save);
                            } catch (Throwable th2) {
                                objI = n5.i(th2);
                            }
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str = (String) objI;
                            if (str == null) {
                                str = "Cannot save the plugin. Check free storage and retry.";
                            }
                            break;
                        } else {
                            str = "Cannot save the plugin. Check free storage and retry.";
                        }
                        throw new be(str, null);
                    }
                    long j = h0Var.f3831a;
                    String strT0 = sg.k.T0(120, k0Var.f4096c);
                    String strT1 = sg.k.T0(80, k0Var.f4099f);
                    String name = file2.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    String strT2 = sg.k.T0(120, h0Var.f3833c);
                    String str5 = k0Var.f4100g;
                    String str6 = h0Var.f3837g;
                    kotlin.jvm.internal.m.c(str6);
                    arrayList.add(new cf.i0(jLongValue, j, strT0, strT1, name, strT2, str5, str6));
                }
                cf.x2 x2Var = cf.x2.f5233a;
                cf.x2.e((File) this.f2447e, wf.m.A0(arrayList, (List) this.f2444b));
                return vf.r.f34459a;
            case 3:
                long j10 = 0;
                ne neVar = (ne) this.f2447e;
                long j11 = neVar.f4441h;
                Response response = (Response) this.f2446d;
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                ResponseBody responseBody = response.C;
                if (responseBody == null) {
                    throw new be("Empty plugin download.", null);
                }
                if (responseBody.Q() >= 0 && responseBody.Q() != j11) {
                    throw new be("Unexpected plugin download size.", null);
                }
                InputStream inputStreamK = responseBody.k();
                File file3 = (File) this.f2444b;
                kg.c cVar = (kg.c) this.f2445c;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        byte[] bArr = new byte[65536];
                        while (true) {
                            long j12 = j10;
                            do {
                                ug.e0.o(getContext());
                                int i13 = inputStreamK.read(bArr);
                                if (i13 < 0) {
                                    fileOutputStream.getFD().sync();
                                    fileOutputStream.close();
                                    inputStreamK.close();
                                    return vf.r.f34459a;
                                }
                                j10 += (long) i13;
                                if (j10 > j11) {
                                    throw new be("Plugin exceeds expected size.", null);
                                }
                                fileOutputStream.write(bArr, 0, i13);
                            } while (j10 - j12 <= 524288);
                            cVar.invoke("Downloading " + neVar.f4436c + ": " + ((((long) 100) * j10) / j11) + '%');
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            v6.a.e(fileOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        v6.a.e(inputStreamK, th5);
                        throw th6;
                    }
                }
                break;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                n5.y(obj);
                return null;
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                n5.y(obj);
                ug.c0 c0Var = (ug.c0) this.f2446d;
                ug.d0 d0Var = ug.d0.f33525d;
                n1.a0 a0Var = (n1.a0) this.f2447e;
                ug.e0.D(c0Var, null, d0Var, new d0.o0(a0Var, (d0.h1) this.f2444b, str2, i11), 1);
                ug.e0.D(c0Var, null, d0Var, new a0.k(a0Var, (f0.k1) this.f2445c, str2, 21), 1);
                return vf.r.f34459a;
            case 6:
                ug.c0 c0Var2 = (ug.c0) this.f2446d;
                bg.a aVar7 = bg.a.f2840a;
                n5.y(obj);
                ServerProcess serverProcess = (ServerProcess) this.f2447e;
                gf.l2 l2Var = (gf.l2) this.f2444b;
                int i14 = 3;
                ug.e0.D(c0Var2, null, null, new gf.d2(serverProcess, l2Var, str2, i11), 3);
                ug.e0.D(c0Var2, null, null, new gf.d2(serverProcess, l2Var, str2, i10), 3);
                ug.e0.D(c0Var2, null, null, new gf.d2(serverProcess, l2Var, str2, i4), 3);
                ug.e0.D(c0Var2, null, null, new gf.d2(serverProcess, l2Var, str2, i14), 3);
                ServerService serverService = (ServerService) this.f2445c;
                ug.e0.D(c0Var2, null, null, new gf.e2(serverService, l2Var, str2, i11), 3);
                ug.e0.D(c0Var2, null, null, new gf.e2(serverService, l2Var, str2, i10), 3);
                ug.e0.D(c0Var2, null, null, new gf.e2(serverService, l2Var, str2, i4), 3);
                ug.e0.D(c0Var2, null, null, new gf.e2(serverService, l2Var, str2, i14), 3);
                ug.e0.D(c0Var2, null, null, new gf.e2(serverService, l2Var, str2, 4), 3);
                return vf.r.f34459a;
            case 7:
                l0.t0 t0Var3 = (l0.t0) this.f2445c;
                l0.w0 w0Var = (l0.w0) this.f2446d;
                bg.a aVar8 = bg.a.f2840a;
                n5.y(obj);
                l0.t0 t0Var4 = (l0.t0) this.f2444b;
                u0.m mVar = lf.u2.f27580a;
                if (!((Boolean) t0Var4.getValue()).booleanValue()) {
                    boolean zBooleanValue = ((Boolean) t0Var3.getValue()).booleanValue();
                    xe.f fVar = xe.f.f35949a;
                    w0Var.i(xe.f.d(zBooleanValue));
                }
                if (!((Boolean) t0Var3.getValue()).booleanValue()) {
                    l0.w0 w0Var2 = (l0.w0) this.f2447e;
                    float fH = w0Var2.h();
                    if (fH > 5.0f) {
                        fH = 5.0f;
                    }
                    w0Var2.i(fH);
                    float fH2 = w0Var.h();
                    if (fH2 > 10.0f) {
                        fH2 = 10.0f;
                    }
                    w0Var.i(fH2);
                }
                return vf.r.f34459a;
            case 8:
                bg.a aVar9 = bg.a.f2840a;
                n5.y(obj);
                String str7 = (String) this.f2447e;
                cf.q3 q3Var = (cf.q3) this.f2444b;
                File file4 = (File) this.f2445c;
                try {
                    t3 t3Var = t3.f4887a;
                    t3.b(str7, q3Var, file4);
                    objI2 = vf.r.f34459a;
                    break;
                } catch (Throwable th7) {
                    objI2 = n5.i(th7);
                }
                return vf.i.b(objI2);
            case 9:
                bg.a aVar10 = bg.a.f2840a;
                n5.y(obj);
                Context context3 = (Context) this.f2447e;
                xe.g gVar2 = (xe.g) this.f2444b;
                Uri uri = (Uri) this.f2445c;
                try {
                    new p4();
                    objI3 = Boolean.valueOf(p4.P(context3, gVar2, uri));
                    break;
                } catch (Throwable th8) {
                    objI3 = n5.i(th8);
                }
                return objI3 instanceof vf.h ? Boolean.FALSE : objI3;
            case 10:
                bg.a aVar11 = bg.a.f2840a;
                n5.y(obj);
                Context context4 = (Context) this.f2447e;
                boolean zBooleanValue2 = ((Boolean) ((l0.t0) this.f2444b).getValue()).booleanValue();
                boolean zBooleanValue3 = ((Boolean) ((l0.t0) this.f2445c).getValue()).booleanValue();
                int size = ((List) ((l0.t0) this.f2446d).getValue()).size();
                kotlin.jvm.internal.m.f(context4, "context");
                if (!zBooleanValue2 && zBooleanValue3) {
                    SharedPreferences sharedPreferences = context4.getSharedPreferences("onboarding", 0);
                    if (!sharedPreferences.getBoolean("done", false)) {
                        boolean z8 = sharedPreferences.getBoolean("shown", false);
                        if (!zBooleanValue2 && zBooleanValue3) {
                            if (size == 0) {
                                if (!z8) {
                                    str2 = "onboarding_shown";
                                }
                            } else if (z8) {
                                str2 = "onboarding_server_ready";
                            }
                        }
                        if (str2 != 0) {
                            a8.g gVar3 = ff.f.f21752a;
                            ff.f.h(str2);
                        }
                        sharedPreferences.edit().putBoolean(size == 0 ? "shown" : "done", true).apply();
                    }
                }
                return vf.r.f34459a;
            case 11:
                xe.j jVar = (xe.j) this.f2446d;
                bg.a aVar12 = bg.a.f2840a;
                n5.y(obj);
                hf.n nVar = (hf.n) this.f2444b;
                int i15 = jVar.f35989e;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j13 = nVar.f23428a;
                long j14 = nVar.f23429b;
                if (i15 < 1) {
                    j14 = 0;
                } else if (j14 == 0) {
                    j14 = jElapsedRealtime;
                }
                nVar.f23429b = j14;
                long j15 = nVar.f23430c;
                if (i15 < 2) {
                    j15 = 0;
                } else if (j15 == 0) {
                    j15 = jElapsedRealtime;
                }
                nVar.f23430c = j15;
                if (j14 != 0 && jElapsedRealtime - j14 >= j13) {
                    nVar.f23431d = true;
                }
                if (j15 != 0 && jElapsedRealtime - j15 >= j13) {
                    nVar.f23432e = true;
                }
                if (nVar.f23431d) {
                    kotlin.jvm.internal.x xVar = (kotlin.jvm.internal.x) this.f2445c;
                    if (!xVar.f26132a) {
                        xVar.f26132a = true;
                        w4 w4Var = w4.f31098a;
                        Context context5 = (Context) this.f2447e;
                        kotlin.jvm.internal.m.f(context5, "context");
                        if (!context5.getSharedPreferences("retention_signals", 0).getBoolean("multiplayer_ok", false)) {
                            context5.getSharedPreferences("retention_signals", 0).edit().putBoolean("multiplayer_ok", true).putLong("first_game_at", System.currentTimeMillis()).apply();
                            a8.g gVar4 = ff.f.f21752a;
                            ff.f.h("first_multiplayer_session");
                        }
                    }
                }
                return Boolean.valueOf(nVar.f23432e);
            default:
                Map map = (Map) this.f2447e;
                bg.a aVar13 = bg.a.f2840a;
                n5.y(obj);
                t.y0 y0Var = (t.y0) this.f2446d;
                Object objB = y0Var.b();
                l0.a1 a1Var = y0Var.f32481c;
                if (kotlin.jvm.internal.m.a(objB, a1Var.getValue())) {
                    List list = (List) ((l0.h2) this.f2444b).getValue();
                    s4.i iVar = (s4.i) this.f2445c;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        iVar.b().b((r4.k) it2.next());
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (!kotlin.jvm.internal.m.a(entry2.getKey(), ((r4.k) a1Var.getValue()).f31343f)) {
                            linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    Iterator it3 = linkedHashMap3.entrySet().iterator();
                    while (it3.hasNext()) {
                        map.remove(((Map.Entry) it3.next()).getKey());
                    }
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(hf.n nVar, kotlin.jvm.internal.x xVar, Context context, ag.c cVar) {
        super(2, cVar);
        this.f2443a = 11;
        this.f2444b = nVar;
        this.f2445c = xVar;
        this.f2447e = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f2443a = i4;
        this.f2447e = obj;
        this.f2444b = obj2;
        this.f2445c = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(Object obj, Object obj2, Object obj3, Object obj4, ag.c cVar, int i4) {
        super(2, cVar);
        this.f2443a = i4;
        this.f2446d = obj;
        this.f2447e = obj2;
        this.f2444b = obj3;
        this.f2445c = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(l0.t0 t0Var, l0.t0 t0Var2, Object obj, l0.t0 t0Var3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f2443a = i4;
        this.f2444b = t0Var;
        this.f2445c = t0Var2;
        this.f2446d = obj;
        this.f2447e = t0Var3;
    }
}
