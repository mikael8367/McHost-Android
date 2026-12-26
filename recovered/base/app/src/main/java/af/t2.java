package af;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import cf.cc;
import cf.l7;
import cf.mi;
import cf.n5;
import cf.n7;
import cf.nj;
import cf.o4;
import cf.o7;
import cf.p4;
import cf.t5;
import cf.th;
import cf.x8;
import com.fatfrog.mchost.R;
import com.google.firebase.auth.FirebaseAuth;
import com.mcdroid.repository.DriveBackupWorker;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lf.f4;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t2 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f848c;

    public /* synthetic */ t2(int i4, Object obj, Object obj2) {
        this.f846a = i4;
        this.f847b = obj;
        this.f848c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    @Override // kg.c
    public final Object invoke(Object obj) throws IOException {
        long j;
        String str;
        Object objI;
        Object value;
        Object value2;
        gf.m mVar;
        String str2;
        Object objI2;
        int i4 = 2;
        int i10 = 3;
        boolean z2 = true;
        z = true;
        boolean z8 = true;
        z2 = true;
        boolean z10 = false;
        int i11 = 0;
        switch (this.f846a) {
            case 0:
                ((x2) ((y2) this.f847b).f944b).l((g5.a) obj, (c3) this.f848c);
                return vf.r.f34459a;
            case 1:
                ((x2) ((y2) this.f847b).f946d).l((g5.a) obj, (p3) this.f848c);
                return vf.r.f34459a;
            case 2:
                ((x2) ((y2) this.f847b).f945c).l((g5.a) obj, (r3) this.f848c);
                return vf.r.f34459a;
            case 3:
                bf.l0 l0Var = (bf.l0) this.f847b;
                l0.t0 t0Var = (l0.t0) this.f848c;
                String scanned = (String) obj;
                kotlin.jvm.internal.m.f(scanned, "scanned");
                t0Var.setValue(scanned);
                l0Var.a(new b5.q((Object) scanned, (Object) l0Var, (ag.c) (z10 ? 1 : 0), i10));
                return vf.r.f34459a;
            case 4:
                ((x2) ((bf.x0) this.f847b).f2796c).l((g5.a) obj, (bf.r0) this.f848c);
                return vf.r.f34459a;
            case 5:
                bf.x0 x0Var = (bf.x0) this.f847b;
                bf.a1 a1Var = (bf.a1) this.f848c;
                g5.a connection = (g5.a) obj;
                x2 x2Var = (x2) x0Var.f2797d;
                kotlin.jvm.internal.m.f(connection, "connection");
                g5.c cVarJ0 = connection.j0("INSERT OR IGNORE INTO `remote_executions` (`id`,`serverId`,`actor`,`action`,`created`,`status`,`result`,`console`) VALUES (?,?,?,?,?,?,?,?)");
                try {
                    x2Var.c(cVarJ0, a1Var);
                    cVarJ0.c0();
                    t5.e(cVarJ0, null);
                    if (nj.l(connection) == 0) {
                        j = -1;
                    } else {
                        g5.c cVarJ1 = connection.j0("SELECT last_insert_rowid()");
                        try {
                            cVarJ1.c0();
                            long j10 = cVarJ1.getLong(0);
                            t5.e(cVarJ1, null);
                            j = j10;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                t5.e(cVarJ1, th2);
                                throw th3;
                            }
                        }
                    }
                    return Long.valueOf(j);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        t5.e(cVarJ0, th4);
                        throw th5;
                    }
                }
            case 6:
                bf.g2 g2Var = (bf.g2) this.f847b;
                l0.t0 t0Var2 = (l0.t0) this.f848c;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                t0Var2.setValue(zBooleanValue ? wf.d0.I((Set) t0Var2.getValue(), g2Var) : wf.d0.F((Set) t0Var2.getValue(), g2Var));
                if (zBooleanValue && g2Var == bf.g2.f2453e) {
                    t0Var2.setValue(wf.d0.I((Set) t0Var2.getValue(), bf.g2.f2452d));
                }
                if (!zBooleanValue && g2Var == bf.g2.f2452d) {
                    t0Var2.setValue(wf.d0.F((Set) t0Var2.getValue(), bf.g2.f2453e));
                }
                return vf.r.f34459a;
            case 7:
                ((bf.p3) this.f847b).f2665s.remove((ug.b2) this.f848c);
                return vf.r.f34459a;
            case 8:
                Map map = (Map) this.f847b;
                Map map2 = (Map) this.f848c;
                Map.Entry entry = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(entry, "<destruct>");
                long jLongValue = ((Number) entry.getKey()).longValue();
                cf.a2 a2Var = (cf.a2) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                cf.h0 h0Var = (cf.h0) map2.get(Long.valueOf(jLongValue));
                String str3 = (String) map.get(h0Var != null ? Long.valueOf(h0Var.f3832b) : null);
                if (str3 == null) {
                    str3 = "";
                }
                sb2.append(str3);
                sb2.append(": ");
                cf.h0 h0Var2 = (cf.h0) map2.get(Long.valueOf(jLongValue));
                sb2.append(h0Var2 != null ? h0Var2.f3834d : null);
                sb2.append(" -> ");
                sb2.append(a2Var.f3186b);
                sb2.append(" (Modrinth ");
                return l.c.m(sb2, a2Var.f3189e, ')');
            case 9:
                DriveBackupWorker driveBackupWorker = (DriveBackupWorker) this.f847b;
                String str4 = (String) this.f848c;
                String fileId = (String) obj;
                kotlin.jvm.internal.m.f(fileId, "fileId");
                OkHttpClient okHttpClient = driveBackupWorker.f18726a;
                Request.Builder builder = new Request.Builder();
                builder.g(driveBackupWorker.f18727b + "/files/" + fileId);
                StringBuilder sb3 = new StringBuilder("Bearer ");
                sb3.append(str4);
                builder.d("Authorization", sb3.toString());
                Request.Builder.c(builder);
                Response responseA = okHttpClient.b(builder.a()).a();
                try {
                    boolean zI = responseA.I();
                    int i12 = responseA.f29035d;
                    if (!zI && i12 != 404) {
                        Log.w("McHostDrive", "An older copy was not removed: HTTP " + i12);
                        break;
                    }
                    responseA.close();
                    return Integer.valueOf(i12);
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        v6.a.e(responseA, th6);
                        throw th7;
                    }
                }
            case 10:
                p4 p4Var = (p4) this.f847b;
                File file = (File) this.f848c;
                File extractedDir = (File) obj;
                kotlin.jvm.internal.m.f(extractedDir, "extractedDir");
                o4 o4VarQ = p4Var.Q(extractedDir);
                File file2 = o4VarQ.f4485a;
                mi miVar = o4VarQ.f4486b;
                if (!miVar.f4351a) {
                    mi miVarG = p4.G(file2);
                    return miVarG != null ? miVarG : miVar;
                }
                file.mkdirs();
                p4Var.m(file);
                p4.j(file2, file);
                p4Var.m(file);
                return p4Var.c(file);
            case 11:
                ServerService serverService = (ServerService) this.f847b;
                ServerProcess serverProcess = (ServerProcess) this.f848c;
                qf.a aVar = (qf.a) obj;
                serverService.f18780c0.j(aVar);
                if (aVar == qf.a.f30491c) {
                    serverService.l("[McHost] The ad reward was not confirmed. No internet address yet; watch the ad again or play at home over Wi-Fi.");
                }
                ServerService.i(serverService, ((xe.i) serverProcess.W.f36175a.getValue()).toString(), serverProcess.f18728a.f35955b);
                return vf.r.f34459a;
            case 12:
                ug.t tVar = (ug.t) this.f847b;
                gf.l2 l2Var = (gf.l2) this.f848c;
                if (((Boolean) obj).booleanValue()) {
                    Set set = gf.l2.Q1;
                } else if (l2Var.f22559b.u() <= 0) {
                    z2 = false;
                }
                tVar.G(Boolean.valueOf(z2));
                return vf.r.f34459a;
            case 13:
                gf.l2 l2Var2 = (gf.l2) this.f847b;
                kg.c cVar = (kg.c) this.f848c;
                Set set2 = gf.l2.Q1;
                l2Var2.h0((String) obj);
                if (cVar != null) {
                    cVar.invoke(Boolean.FALSE);
                }
                return vf.r.f34459a;
            case 14:
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f847b;
                l0.t0 t0Var3 = (l0.t0) this.f848c;
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                bf.f1 f1Var = new bf.f1(t0Var3, i10);
                firebaseAuth.a(f1Var);
                return new d0.q1(z2 ? 1 : 0, firebaseAuth, f1Var);
            case 15:
                String str5 = (String) this.f847b;
                List list = (List) this.f848c;
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((Double) it.next()) != null && (i11 = i11 + 1) < 0) {
                            th.M();
                            throw null;
                        }
                    }
                }
                y1.s.d(semantics, qf.c.b(new Object[]{str5, Integer.valueOf(i11)}, R.string.t_4b510de02b, "%1$s history, %2$s samples"));
                return vf.r.f34459a;
            case 16:
                gf.l2 l2Var3 = (gf.l2) this.f847b;
                xe.g gVar = (xe.g) this.f848c;
                ve.j mode = (ve.j) obj;
                kotlin.jvm.internal.m.f(mode, "mode");
                l2Var3.getClass();
                ve.j jVar = ve.j.f34372c;
                if (mode == jVar) {
                    mode = ve.j.f34370a;
                }
                boolean z11 = mode == jVar;
                y2 y2Var = l2Var3.h0;
                String serverId = gVar.f35954a;
                SharedPreferences sharedPreferences = (SharedPreferences) y2Var.f946d;
                kotlin.jvm.internal.m.f(serverId, "serverId");
                sharedPreferences.edit().remove(serverId).apply();
                xe.l lVar = (xe.l) l2Var3.f22595o.f20017p.f36175a.getValue();
                if (z11) {
                    l2Var3.j(xe.l.f36003g);
                } else if (mode == ve.j.f34370a && gf.l2.Q1.contains(lVar)) {
                    l2Var3.j(xe.l.f36001e);
                }
                gf.l2.m(l2Var3, gVar, mode == ve.j.f34371b);
                return vf.r.f34459a;
            case 17:
                r4.a0 a0Var = (r4.a0) this.f847b;
                l0.t0 t0Var4 = (l0.t0) this.f848c;
                String id2 = (String) obj;
                kotlin.jvm.internal.m.f(id2, "id");
                t0Var4.setValue(id2);
                kf.l0.f26010d.getClass();
                r4.a0.k(a0Var, "dashboard/" + id2 + "/files", null, 6);
                return vf.r.f34459a;
            case 18:
                Context context = (Context) this.f847b;
                l0.t0 t0Var5 = (l0.t0) this.f848c;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                t0Var5.setValue(bool);
                kotlin.jvm.internal.m.f(context, "context");
                context.getApplicationContext().getSharedPreferences("friend_notices", 0).edit().putBoolean("enabled", zBooleanValue2).apply();
                return vf.r.f34459a;
            case 19:
                ((lf.j) this.f847b).b(((xe.g) this.f848c).f35954a, ((Boolean) obj).booleanValue());
                return vf.r.f34459a;
            case 20:
                l0.t0 t0Var6 = (l0.t0) this.f847b;
                gf.z zVar = (gf.z) this.f848c;
                Uri uri = (Uri) obj;
                if (uri != null && (str = (String) t0Var6.getValue()) != null) {
                    n4.a aVarJ = androidx.lifecycle.t0.j(zVar);
                    bh.e eVar = ug.p0.f33590a;
                    ug.e0.D(aVarJ, bh.d.f2868b, null, new gf.c0(zVar, str, uri, (ag.c) null), 2);
                }
                t0Var6.setValue(null);
                return vf.r.f34459a;
            case 21:
                gf.l lVar2 = (gf.l) this.f847b;
                Context context2 = (Context) this.f848c;
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    ag.c cVar2 = null;
                    try {
                        try {
                            Cursor cursorQuery = context2.getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                            uri2 = uri2;
                            if (cursorQuery != null) {
                                try {
                                    String string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
                                    cursorQuery.close();
                                    objI = string;
                                    break;
                                } catch (Throwable th8) {
                                    try {
                                        throw th8;
                                    } catch (Throwable th9) {
                                        v6.a.e(cursorQuery, th8);
                                        throw th9;
                                    }
                                }
                            } else {
                                objI = null;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            uri2 = uri2;
                            objI = n5.i(th);
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        objI = n5.i(th);
                    }
                    boolean z12 = objI instanceof vf.h;
                    Object obj2 = objI;
                    if (z12) {
                        obj2 = null;
                    }
                    String str6 = (String) obj2;
                    lVar2.c();
                    xg.h1 h1Var = lVar2.f22540g;
                    do {
                        value = h1Var.getValue();
                    } while (!h1Var.i(value, gf.j.a((gf.j) value, null, null, null, false, null, false, 0, null, null, null, false, null, null, true, null, 49135)));
                    ug.e0.D(androidx.lifecycle.t0.j(lVar2), null, null, new a0.j(lVar2, uri2, str6, cVar2, 25), 3);
                }
                return vf.r.f34459a;
            case 22:
                n7 n7Var = (n7) this.f847b;
                Map map3 = (Map) this.f848c;
                cc p10 = (cc) obj;
                kotlin.jvm.internal.m.f(p10, "p");
                x8 x8VarV = lf.x.V(map3, p10);
                int[] iArr = o7.f4494a;
                if (o7.c(x8VarV, n7Var.f4409a, null).f4309a != l7.f4213d && o7.e(x8VarV, n7Var) == null) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case 23:
                l0.t0 t0Var7 = (l0.t0) this.f847b;
                l0.w0 w0Var = (l0.w0) this.f848c;
                float fFloatValue = ((Float) obj).floatValue();
                if (!((Boolean) t0Var7.getValue()).booleanValue() && fFloatValue > 5.0f) {
                    fFloatValue = 5.0f;
                }
                w0Var.i(fFloatValue);
                return vf.r.f34459a;
            case 24:
                lf.u2.L((l0.x0) this.f848c, ((Number) ((List) this.f847b).get(((Integer) obj).intValue())).intValue());
                return vf.r.f34459a;
            case 25:
                List list2 = (List) this.f847b;
                jf.i iVar = (jf.i) this.f848c;
                s.l AnimatedContent = (s.l) obj;
                kotlin.jvm.internal.m.f(AnimatedContent, "$this$AnimatedContent");
                int i13 = list2.indexOf(AnimatedContent.c()) > list2.indexOf(AnimatedContent.a()) ? 1 : -1;
                return new s.t(s.x.b(t.c.p(iVar.a(220), 0, null, 6), 2).a(new s.c0(new s.n0((s.e0) null, new s.l0(new b0.d(new lf.o1(iVar, i13, i11), 22), t.c.p(iVar.a(280), 0, null, 6)), (s.s) null, (x2) null, (LinkedHashMap) null, 61))), s.x.c(t.c.p(iVar.a(140), 0, null, 6), 2).a(new s.d0(new s.n0((s.e0) null, new s.l0(new b0.d(new lf.o1(iVar, i13, z2 ? 1 : 0), 23), t.c.p(iVar.a(220), 0, null, 6)), (s.s) null, (x2) (false ? 1 : 0), (LinkedHashMap) null, 61))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12);
            case 26:
                a2.g gVar2 = (a2.g) this.f847b;
                Context context3 = (Context) this.f848c;
                int iIntValue = ((Integer) obj).intValue();
                a2.e eVar2 = (a2.e) wf.m.m0(gVar2.a(iIntValue, iIntValue, "URL"));
                if (eVar2 != null) {
                    try {
                        context3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse((String) eVar2.f72a)).addFlags(268435456));
                    } catch (Throwable th12) {
                        n5.i(th12);
                    }
                    break;
                }
                return vf.r.f34459a;
            case 27:
                gf.u uVar = (gf.u) this.f847b;
                Context context4 = (Context) this.f848c;
                Uri uri3 = (Uri) obj;
                if (uri3 != null) {
                    Context applicationContext = context4.getApplicationContext();
                    kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
                    String str7 = ((gf.m) uVar.f22773c.getValue()).f22630a;
                    if (str7.length() != 0 && !((gf.m) uVar.f22773c.getValue()).f22639k) {
                        xg.h1 h1Var2 = uVar.f22773c;
                        do {
                            value2 = h1Var2.getValue();
                            mVar = (gf.m) value2;
                            Context context5 = qf.c.f30553c;
                            if (context5 != null) {
                                try {
                                    objI2 = context5.getString(R.string.lp_adding);
                                } catch (Throwable th13) {
                                    objI2 = n5.i(th13);
                                }
                                boolean z13 = objI2 instanceof vf.h;
                                Object obj3 = objI2;
                                if (z13) {
                                    obj3 = null;
                                }
                                str2 = (String) obj3;
                                if (str2 == null) {
                                    str2 = "Adding the plugin file…";
                                }
                            } else {
                                str2 = "Adding the plugin file…";
                            }
                            break;
                        } while (!h1Var2.i(value2, gf.m.a(mVar, null, null, 0, 0, 0, false, null, null, false, true, str2, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 58717055)));
                        ug.e0.D(androidx.lifecycle.t0.j(uVar), null, null, new f1(applicationContext, uVar, str7, uri3, (ag.c) null), 3);
                    }
                }
                return vf.r.f34459a;
            case 28:
                List list3 = (List) this.f847b;
                SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.f848c;
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                LazyColumn.b(list3.size(), new lf.p3(i4, new kf.e0(29), list3), new a2(20, list3), new t0.a(-632812321, new f4(i11, list3, simpleDateFormat), true));
                return vf.r.f34459a;
            default:
                String str8 = (String) this.f847b;
                l0.t0 t0Var8 = (l0.t0) this.f848c;
                y1.j semantics2 = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics2, "$this$semantics");
                y1.s.d(semantics2, ((Boolean) t0Var8.getValue()).booleanValue() ? qf.c.b(new Object[]{str8}, R.string.card_item_copied, "%1$s copied") : qf.c.b(new Object[]{str8}, R.string.card_copy_item, "Copy %1$s"));
                return vf.r.f34459a;
        }
    }
}
