package af;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.os.Build;
import android.widget.Toast;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import cf.ae;
import cf.dc;
import cf.n5;
import cf.uc;
import com.fatfrog.mchost.R;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import qf.u5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f793d;

    public /* synthetic */ r0(int i4, Object obj, Object obj2, Object obj3) {
        this.f790a = i4;
        this.f791b = obj;
        this.f792c = obj2;
        this.f793d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0517  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x014c  */
    @Override // kg.a
    public final Object invoke() throws Exception {
        String str;
        Object objI;
        Object value;
        gf.m mVar;
        ag.c cVar;
        Object objI2;
        String str2;
        Object value2;
        gf.m mVar2;
        Object objI3;
        String str3;
        int i4 = 2;
        int i10 = 0;
        int i11 = 1;
        boolean z2 = false;
        boolean z8 = false;
        boolean z10 = false;
        boolean z11 = false;
        switch (this.f790a) {
            case 0:
                Double d10 = (Double) this.f791b;
                Double d11 = (Double) this.f792c;
                kg.e eVar = (kg.e) this.f793d;
                if (d10 != null && d11 != null) {
                    eVar.invoke(d10, d11);
                }
                return vf.r.f34459a;
            case 1:
                b6.p pVar = (b6.p) this.f791b;
                UUID uuid = (UUID) this.f792c;
                r5.i iVar = (r5.i) this.f793d;
                pVar.getClass();
                String string = uuid.toString();
                r5.v vVarE = r5.v.e();
                String str4 = b6.p.f2163c;
                vVarE.a(str4, "Updating progress for " + uuid + " (" + iVar + ")");
                WorkDatabase workDatabase = pVar.f2164a;
                workDatabase.beginTransaction();
                try {
                    a6.r rVarJ = ((a6.v) workDatabase.workSpecDao()).j(string);
                    if (rVarJ == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (rVarJ.f223b == r5.e0.f31435b) {
                        a6.m mVar3 = new a6.m(string, iVar);
                        ic.v vVar = (ic.v) workDatabase.workProgressDao();
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) vVar.f23813b;
                        workDatabase_Impl.assertNotSuspendingTransaction();
                        workDatabase_Impl.beginTransaction();
                        try {
                            ((a6.c) vVar.f23814c).e(mVar3);
                            workDatabase_Impl.setTransactionSuccessful();
                            workDatabase_Impl.endTransaction();
                        } catch (Throwable th2) {
                            workDatabase_Impl.endTransaction();
                            throw th2;
                        }
                    } else {
                        r5.v.e().h(str4, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
                    }
                    workDatabase.setTransactionSuccessful();
                    workDatabase.endTransaction();
                    return null;
                } catch (Throwable th3) {
                    try {
                        r5.v.e().d(str4, "Error updating Worker progress", th3);
                        throw th3;
                    } catch (Throwable th4) {
                        workDatabase.endTransaction();
                        throw th4;
                    }
                }
            case 2:
                Context baseContext = (Context) this.f791b;
                bf.l0 l0Var = (bf.l0) this.f792c;
                bf.e server = (bf.e) this.f793d;
                while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof Activity)) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                }
                ag.c cVar2 = null;
                Activity activity = baseContext instanceof Activity ? (Activity) baseContext : null;
                if (activity != null) {
                    kotlin.jvm.internal.m.f(server, "server");
                    l0Var.a(new b5.q(server, l0Var, activity, cVar2, 2));
                }
                return vf.r.f34459a;
            case 3:
                bf.l0 l0Var2 = (bf.l0) this.f791b;
                bf.e eVar2 = (bf.e) this.f792c;
                l0.t0 t0Var = (l0.t0) this.f793d;
                l0Var2.a(new i1(l0Var2, eVar2, z2 ? 1 : 0, i4));
                t0Var.setValue(null);
                break;
            case 4:
                Context context = (Context) this.f791b;
                e.h hVar = (e.h) this.f792c;
                kg.a aVar = (kg.a) this.f793d;
                kotlin.jvm.internal.m.f(context, "context");
                context.getSharedPreferences("retention_signals", 0).edit().putBoolean("notifications_asked", true).apply();
                if (Build.VERSION.SDK_INT >= 33) {
                    hVar.a("android.permission.POST_NOTIFICATIONS");
                } else {
                    aVar.invoke();
                }
                return vf.r.f34459a;
            case 5:
                t1.y0 y0Var = (t1.y0) this.f791b;
                String str5 = (String) this.f792c;
                Context context2 = (Context) this.f793d;
                ((t1.h) y0Var).a(new a2.g(6, str5, null));
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI = context3.getString(R.string.t_b87931969a);
                    } catch (Throwable th5) {
                        objI = n5.i(th5);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Address copied";
                    }
                } else {
                    str = "Address copied";
                }
                Toast.makeText(context2, str, 0).show();
                break;
            case 6:
                kg.c cVar3 = (kg.c) this.f791b;
                xe.g gVar = (xe.g) this.f792c;
                kg.a aVar2 = (kg.a) this.f793d;
                cVar3.invoke(gVar.f35954a);
                aVar2.invoke();
                break;
            case 7:
                bf.p3 p3Var = (bf.p3) this.f791b;
                p3Var.b(new bf.i3((ag.c) null, (bf.g2) this.f793d, (bf.g3) this.f792c, p3Var, ""));
                break;
            case 8:
                bf.g3 g3Var = (bf.g3) this.f791b;
                bf.p3 p3Var2 = (bf.p3) this.f792c;
                bf.d2 d2Var = (bf.d2) this.f793d;
                if (g3Var != null) {
                    p3Var2.b(new bf.n3(p3Var2, g3Var.f2455a, d2Var.f2396a, null));
                }
                return vf.r.f34459a;
            case 9:
                bf.p3 p3Var3 = (bf.p3) this.f791b;
                p3Var3.b(new bf.k0(p3Var3, (xe.g) this.f792c, !((bf.g3) this.f793d).f2460f, null, 1));
                break;
            case 10:
                ((kg.e) this.f793d).invoke((Set) ((l0.t0) this.f791b).getValue(), (Integer) ((l0.t0) this.f792c).getValue());
                break;
            case 11:
                Activity activity2 = (Activity) this.f791b;
                kg.a aVar3 = (kg.a) this.f792c;
                gf.l2 l2Var = (gf.l2) this.f793d;
                if (activity2 != null) {
                    gf.l2.o0(l2Var, activity2, null, null, 6);
                }
                aVar3.invoke();
                break;
            case 12:
                gf.l2 l2Var2 = (gf.l2) this.f791b;
                xe.g gVar2 = (xe.g) this.f792c;
                kg.c cVar4 = (kg.c) this.f793d;
                long j = l2Var2.f22559b.f34325g;
                l2Var2.h0(qf.c.b(new Object[]{cf.j3.i(j)}, R.string.win_added, "Internet play: %1$s from now."));
                l2Var2.i("[McHost] Ad reward confirmed by backend: play window +" + (j / ((long) 60)) + " minutes.");
                xg.h1 h1Var = qf.b3.f30540a;
                Context context4 = l2Var2.f22556a;
                kotlin.jvm.internal.m.f(context4, "context");
                SharedPreferences sharedPreferences = context4.getSharedPreferences("premium_nudge", 0);
                long jD = qf.b3.d();
                i11 = sharedPreferences.getLong("ads_week_utc", -1L) == jD ? 1 + sharedPreferences.getInt("ads_week_count", 0) : 1;
                sharedPreferences.edit().putLong("ads_week_utc", jD).putInt("ads_week_count", i11).apply();
                long j10 = sharedPreferences.getLong("week_pass_week", -1L);
                if (i11 >= 3 && j10 != jD) {
                    qf.b3.c(context4, qf.a3.f30507c);
                }
                if (gVar2 != null) {
                    l2Var2.k0(gVar2);
                }
                if (cVar4 != null) {
                    cVar4.invoke(Boolean.TRUE);
                }
                return vf.r.f34459a;
            case 13:
                gf.l2 l2Var3 = (gf.l2) this.f791b;
                l0.t0 t0Var2 = (l0.t0) this.f792c;
                l0.t0 t0Var3 = (l0.t0) this.f793d;
                t0Var2.setValue(Boolean.FALSE);
                String password = (String) t0Var3.getValue();
                l2Var3.getClass();
                kotlin.jvm.internal.m.f(password, "password");
                int length = password.length();
                if (8 > length || length >= 129) {
                    l2Var3.h0(gf.l2.i0(u5.f31045c));
                } else {
                    l2Var3.P(new i1(l2Var3, password, z8 ? 1 : 0, 10));
                }
                return vf.r.f34459a;
            case 14:
                kg.c cVar5 = (kg.c) this.f791b;
                l0.t0 t0Var4 = (l0.t0) this.f792c;
                l0.t0 t0Var5 = (l0.t0) this.f793d;
                t0Var4.setValue("reset");
                cVar5.invoke((String) t0Var5.getValue());
                break;
            case 15:
                Context context5 = (Context) this.f791b;
                String str6 = (String) this.f792c;
                l0.t0 t0Var6 = (l0.t0) this.f793d;
                qf.b3.a(context5);
                t0Var6.setValue(str6);
                break;
            case 16:
                Activity activity3 = (Activity) this.f791b;
                gf.l2 l2Var4 = (gf.l2) this.f792c;
                gf.g1 g1Var = (gf.g1) this.f793d;
                if (activity3 != null) {
                    xe.g config = g1Var.f22426a;
                    l2Var4.getClass();
                    kotlin.jvm.internal.m.f(config, "config");
                    l2Var4.f22602q0.j(null);
                    Context context6 = l2Var4.f22556a;
                    kotlin.jvm.internal.m.f(context6, "context");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    Object systemService = context6.getSystemService("activity");
                    kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    long j11 = memoryInfo.totalMem;
                    if ((1 > j11 || j11 >= 4026531840L) && Runtime.getRuntime().availableProcessors() >= 6) {
                        ug.t tVarA = ug.e0.a();
                        qf.x1 x1Var = l2Var4.f22616v0;
                        String serverId = config.f35954a;
                        x1Var.getClass();
                        kotlin.jvm.internal.m.f(serverId, "serverId");
                        x1Var.f31117b = new vf.g(serverId, tVarA);
                        l2Var4.k0(config);
                        gf.l2.o0(l2Var4, activity3, null, new t2(12, tVarA, l2Var4), 2);
                    } else {
                        gf.l2.o0(l2Var4, activity3, config, null, 4);
                    }
                }
                return vf.r.f34459a;
            case 17:
                kg.c cVar6 = (kg.c) this.f791b;
                xe.l lVar = (xe.l) this.f792c;
                l0.t0 t0Var7 = (l0.t0) this.f793d;
                cVar6.invoke(lVar);
                t0Var7.setValue(Boolean.FALSE);
                break;
            case 18:
                Object obj = this.f791b;
                Object obj2 = this.f792c;
                kg.c cVar7 = (kg.c) this.f793d;
                if (!kotlin.jvm.internal.m.a(obj, obj2)) {
                    cVar7.invoke(obj);
                }
                return vf.r.f34459a;
            case 19:
                gf.i iVar2 = (gf.i) this.f791b;
                File file = (File) this.f792c;
                l0.t0 t0Var8 = (l0.t0) this.f793d;
                n4.a aVarJ = androidx.lifecycle.t0.j(iVar2);
                bh.e eVar3 = ug.p0.f33590a;
                ug.e0.D(aVarJ, bh.d.f2868b, null, new gf.f(iVar2, file, z10 ? 1 : 0, i10), 2);
                t0Var8.setValue(null);
                break;
            case 20:
                uc ucVar = (uc) this.f791b;
                e.h hVar2 = (e.h) this.f792c;
                ((l0.t0) this.f793d).setValue(ucVar.f5013a);
                hVar2.a("mchost-modpack-diagnostics.json");
                break;
            case 21:
                gf.l lVar2 = (gf.l) this.f791b;
                kg.a aVar4 = (kg.a) this.f792c;
                l0.t0 t0Var9 = (l0.t0) this.f793d;
                if (((gf.j) t0Var9.getValue()).f22496h == null || ((gf.j) t0Var9.getValue()).f22499l != null) {
                    aVar4.invoke();
                } else {
                    lVar2.b();
                }
                return vf.r.f34459a;
            case 22:
                kg.e eVar4 = (kg.e) this.f793d;
                dc dcVar = (dc) this.f791b;
                ((l0.t0) this.f792c).setValue(null);
                eVar4.invoke(dcVar, Boolean.TRUE);
                break;
            case 23:
                t1.r0 r0Var = (t1.r0) this.f791b;
                String str7 = (String) this.f792c;
                l0.t0 t0Var10 = (l0.t0) this.f793d;
                try {
                    StringBuilder sb2 = new StringBuilder();
                    kotlin.jvm.internal.m.c(str7);
                    sb2.append(sg.k.Y0(str7, '/'));
                    sb2.append("/files/");
                    dc dcVar2 = ((gf.j) t0Var10.getValue()).j;
                    kotlin.jvm.internal.m.c(dcVar2);
                    sb2.append(dcVar2.f3521b);
                    r0Var.a(sb2.toString());
                    break;
                } catch (Throwable th6) {
                    n5.i(th6);
                }
                return vf.r.f34459a;
            case 24:
                l0.t0 t0Var11 = (l0.t0) this.f791b;
                l0.x0 x0Var = (l0.x0) this.f792c;
                l0.t0 t0Var12 = (l0.t0) this.f793d;
                x0Var.i(((List) t0Var11.getValue()).size());
                t0Var12.setValue(Boolean.TRUE);
                break;
            case 25:
                gf.u uVar = (gf.u) this.f791b;
                we.b bVar = (we.b) this.f792c;
                ((l0.t0) this.f793d).setValue(null);
                String project = bVar.f34972b;
                uVar.getClass();
                kotlin.jvm.internal.m.f(project, "project");
                uVar.g(project, false);
                break;
            case 26:
                kg.a aVar5 = (kg.a) this.f791b;
                gf.u uVar2 = (gf.u) this.f792c;
                ae aeVar = (ae) this.f793d;
                aVar5.invoke();
                String project2 = aeVar.f3231a.f3799a;
                kotlin.jvm.internal.m.f(project2, "project");
                ug.b2 b2Var = uVar2.f22779i;
                if (b2Var == null || !b2Var.isActive()) {
                    String str8 = ((gf.m) uVar2.f22773c.getValue()).f22630a;
                    xg.h1 h1Var2 = uVar2.f22773c;
                    do {
                        value = h1Var2.getValue();
                        mVar = (gf.m) value;
                        Context context7 = qf.c.f30553c;
                        cVar = null;
                        if (context7 != null) {
                            try {
                                objI2 = context7.getString(R.string.t_a6e07fefd6);
                            } catch (Throwable th7) {
                                objI2 = n5.i(th7);
                            }
                            boolean z12 = objI2 instanceof vf.h;
                            Object obj3 = objI2;
                            if (z12) {
                                obj3 = null;
                            }
                            String str9 = (String) obj3;
                            if (str9 == null) {
                                str2 = "Preparing installation…";
                            } else {
                                str2 = str9;
                            }
                        } else {
                            str2 = "Preparing installation…";
                        }
                        break;
                    } while (!h1Var2.i(value, gf.m.a(mVar, null, null, 0, 0, 0, false, null, null, false, true, str2, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663)));
                    uVar2.f22779i = ug.e0.D(androidx.lifecycle.t0.j(uVar2), null, null, new gf.q(uVar2, str8, project2, cVar, 0), 3);
                }
                uVar2.c();
                break;
            case 27:
                kg.a aVar6 = (kg.a) this.f791b;
                gf.u uVar3 = (gf.u) this.f792c;
                cf.l0 l0Var3 = (cf.l0) this.f793d;
                aVar6.invoke();
                long j12 = l0Var3.f4186a.f4094a;
                ug.b2 b2Var2 = uVar3.f22779i;
                if (b2Var2 == null || !b2Var2.isActive()) {
                    String str10 = ((gf.m) uVar3.f22773c.getValue()).f22630a;
                    xg.h1 h1Var3 = uVar3.f22773c;
                    do {
                        value2 = h1Var3.getValue();
                        mVar2 = (gf.m) value2;
                        Context context8 = qf.c.f30553c;
                        if (context8 != null) {
                            try {
                                objI3 = context8.getString(R.string.t_a6e07fefd6);
                            } catch (Throwable th8) {
                                objI3 = n5.i(th8);
                            }
                            boolean z13 = objI3 instanceof vf.h;
                            Object obj4 = objI3;
                            if (z13) {
                                obj4 = null;
                            }
                            String str11 = (String) obj4;
                            if (str11 == null) {
                                str3 = "Preparing installation…";
                            } else {
                                str3 = str11;
                            }
                        } else {
                            str3 = "Preparing installation…";
                        }
                        break;
                    } while (!h1Var3.i(value2, gf.m.a(mVar2, null, null, 0, 0, 0, false, null, null, false, true, str3, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 58717055)));
                    uVar3.f22779i = ug.e0.D(androidx.lifecycle.t0.j(uVar3), null, null, new gf.o(uVar3, str10, j12, null, 0), 3);
                }
                uVar3.c();
                break;
            case 28:
                ug.e0.D((ug.c0) this.f791b, null, null, new e5.a(this.f792c, this.f793d, (ag.c) (z11 ? 1 : 0), 26), 3);
                break;
            default:
                ((t1.h) ((t1.y0) this.f792c)).a(new a2.g(6, wf.m.s0((List) this.f791b, "\n", null, null, new gf.w0((SimpleDateFormat) this.f793d, i11), 30), null));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ r0(kg.e eVar, Object obj, l0.t0 t0Var, int i4) {
        this.f790a = i4;
        this.f793d = eVar;
        this.f791b = obj;
        this.f792c = t0Var;
    }
}
