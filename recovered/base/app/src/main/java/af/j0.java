package af;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.PowerManager;
import android.widget.Toast;
import androidx.work.impl.foreground.SystemForegroundService;
import cf.f6;
import cf.n5;
import cf.rc;
import com.fatfrog.mchost.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f624e;

    public /* synthetic */ j0(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f620a = i4;
        this.f621b = obj;
        this.f622c = obj2;
        this.f623d = obj3;
        this.f624e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0106  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // kg.a
    public final Object invoke() throws Throwable {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object value;
        Object value2;
        gf.m mVar;
        String str;
        Object objI5;
        int i4 = 0;
        int i10 = 1;
        ?? r7 = 0;
        switch (this.f620a) {
            case 0:
                l0.t0 t0Var = (l0.t0) this.f621b;
                c.r((p3) this.f624e, (l0.t0) this.f622c, (l0.t0) this.f623d, ((o2) t0Var.getValue()).f727a, ((o2) t0Var.getValue()).f728b);
                break;
            case 1:
                xe.g gVar = (xe.g) this.f623d;
                n2 n2Var = (n2) this.f624e;
                l0.t0 t0Var2 = (l0.t0) this.f621b;
                l0.t0 t0Var3 = (l0.t0) this.f622c;
                t0Var2.setValue(gVar.f35954a);
                x xVar = n2Var.f709a;
                String id2 = (String) t0Var2.getValue();
                xVar.getClass();
                kotlin.jvm.internal.m.f(id2, "id");
                xVar.f913e.edit().putString("selected", id2).apply();
                t0Var3.setValue(Boolean.FALSE);
                break;
            case 2:
                b6.o oVar = (b6.o) this.f621b;
                UUID uuid = (UUID) this.f622c;
                r5.m mVar2 = (r5.m) this.f623d;
                Context context = (Context) this.f624e;
                String string = uuid.toString();
                a6.r rVarJ = ((a6.v) oVar.f2162c).j(string);
                if (rVarJ == null || rVarJ.f223b.a()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                s5.c cVar = oVar.f2161b;
                synchronized (cVar.f31995k) {
                    try {
                        r5.v.e().f(s5.c.f31985l, "Moving WorkSpec (" + string + ") to the foreground");
                        s5.a0 a0Var = (s5.a0) cVar.f31992g.remove(string);
                        if (a0Var != null) {
                            if (cVar.f31986a == null) {
                                PowerManager.WakeLock wakeLockA = b6.l.a(cVar.f31987b, "ProcessorForegroundLck");
                                cVar.f31986a = wakeLockA;
                                wakeLockA.acquire();
                            }
                            cVar.f31991f.put(string, a0Var);
                            cVar.f31987b.startForegroundService(z5.a.a(cVar.f31987b, rc.k(a0Var.f31961a), mVar2));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                a6.j jVarK = rc.k(rVarJ);
                String str2 = z5.a.F;
                Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_NOTIFY");
                intent.putExtra("KEY_NOTIFICATION_ID", mVar2.f31473a);
                intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", mVar2.f31474b);
                intent.putExtra("KEY_NOTIFICATION", mVar2.f31475c);
                intent.putExtra("KEY_WORKSPEC_ID", jVarK.f195a);
                intent.putExtra("KEY_GENERATION", jVarK.f196b);
                context.startService(intent);
                return null;
            case 3:
                Context context2 = (Context) this.f621b;
                String str3 = (String) this.f622c;
                t1.y0 y0Var = (t1.y0) this.f623d;
                bf.e eVar = (bf.e) this.f624e;
                vf.r rVar = vf.r.f34459a;
                try {
                    context2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str3)).addFlags(268435456));
                    objI = rVar;
                } catch (Throwable th3) {
                    objI = n5.i(th3);
                }
                if (vf.i.b(objI) != null) {
                    ((t1.h) y0Var).a(new a2.g(6, eVar.f2409f, null));
                    String str4 = "Minecraft is not installed. The Bedrock address was copied.";
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI2 = context3.getString(R.string.hr_no_minecraft);
                        } catch (Throwable th4) {
                            objI2 = n5.i(th4);
                        }
                        String str5 = (String) (objI2 instanceof vf.h ? 0 : objI2);
                        if (str5 != null) {
                            str4 = str5;
                        }
                    }
                    Toast.makeText(context2, str4, 1).show();
                    break;
                }
                return rVar;
            case 4:
                kg.a aVar = (kg.a) this.f624e;
                l0.t0 t0Var4 = (l0.t0) this.f621b;
                l0.t0 t0Var5 = (l0.t0) this.f622c;
                l0.t0 t0Var6 = (l0.t0) this.f623d;
                if (((String) t0Var4.getValue()) != null) {
                    t0Var4.setValue(null);
                    Boolean bool = Boolean.FALSE;
                    t0Var5.setValue(bool);
                    t0Var6.setValue(bool);
                } else {
                    aVar.invoke();
                }
                return vf.r.f34459a;
            case 5:
                String str6 = (String) this.f621b;
                bf.g3 g3Var = (bf.g3) this.f622c;
                bf.p3 p3Var = (bf.p3) this.f623d;
                RealWebSocket realWebSocket = (RealWebSocket) this.f624e;
                vf.r rVar2 = vf.r.f34459a;
                try {
                    JSONObject jSONObject = new JSONObject(str6);
                    if (kotlin.jvm.internal.m.a(jSONObject.getString("serverId"), g3Var.f2455a)) {
                        String string2 = jSONObject.getString("runId");
                        if (!kotlin.jvm.internal.m.a(p3Var.f2667u, string2)) {
                            kotlin.jvm.internal.m.c(string2);
                            p3Var.f2667u = string2;
                            p3Var.f2668v = -1L;
                            xg.h1 h1Var = p3Var.f2658l;
                            ArrayList arrayListB0 = wf.m.B0((Collection) h1Var.getValue(), "— Console session —");
                            h1Var.getClass();
                            h1Var.k(null, arrayListB0);
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("lines");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        while (i4 < length) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i4);
                            long j = jSONObject2.getLong("id");
                            if (j > p3Var.f2668v) {
                                arrayList.add(jSONObject2.getString("text"));
                                p3Var.f2668v = j;
                            }
                            i4++;
                        }
                        xg.h1 h1Var2 = p3Var.f2658l;
                        do {
                            value = h1Var2.getValue();
                            break;
                        } while (!h1Var2.i(value, wf.m.J0(200, wf.m.A0(arrayList, (List) value))));
                        objI3 = rVar2;
                        if (vf.i.b(objI3) != null) {
                            String str7 = "Invalid frame";
                            Context context4 = qf.c.f30553c;
                            if (context4 != null) {
                                try {
                                    objI4 = context4.getString(R.string.t_6b5d651734);
                                } catch (Throwable th5) {
                                    objI4 = n5.i(th5);
                                }
                                String str8 = (String) (objI4 instanceof vf.h ? null : objI4);
                                if (str8 != null) {
                                    str7 = str8;
                                }
                            }
                            realWebSocket.e(1002, str7);
                        }
                        break;
                    }
                } catch (Throwable th6) {
                    objI3 = n5.i(th6);
                }
                return rVar2;
            case 6:
                l0.t0 t0Var7 = (l0.t0) this.f621b;
                l0.t0 t0Var8 = (l0.t0) this.f622c;
                l0.t0 t0Var9 = (l0.t0) this.f623d;
                l0.t0 t0Var10 = (l0.t0) this.f624e;
                Boolean bool2 = Boolean.FALSE;
                t0Var7.setValue(bool2);
                t0Var8.setValue("");
                t0Var9.setValue("");
                t0Var10.setValue(bool2);
                break;
            case 7:
                gf.l2 l2Var = (gf.l2) this.f621b;
                Context context5 = (Context) this.f622c;
                ef.z1 z1Var = (ef.z1) this.f623d;
                Activity activity = (Activity) this.f624e;
                l2Var.W("week_offer_clicked");
                qf.b3.a(context5);
                z1Var.b(activity, "premium_week");
                break;
            case 8:
                Context ctx = (Context) this.f624e;
                l0.t0 t0Var11 = (l0.t0) this.f621b;
                l0.t0 t0Var12 = (l0.t0) this.f622c;
                l0.t0 t0Var13 = (l0.t0) this.f623d;
                kotlin.jvm.internal.m.f(ctx, "ctx");
                SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("mchost_eula", 0);
                kotlin.jvm.internal.m.e(sharedPreferences, "getSharedPreferences(...)");
                sharedPreferences.edit().putBoolean("accepted", false).remove("acceptedAt").remove("version").putBoolean("migrated", true).apply();
                Boolean bool3 = Boolean.FALSE;
                t0Var11.setValue(bool3);
                t0Var12.setValue(null);
                t0Var13.setValue(bool3);
                break;
            case 9:
                ug.e0.D((zg.d) this.f621b, null, null, new gf.m1((File) this.f622c, (f6) this.f623d, (l0.x0) this.f624e, null, 17), 3);
                break;
            case 10:
                ug.e0.D((zg.d) this.f621b, null, null, new gf.m1((kg.a) this.f622c, (File) this.f623d, (l0.x0) this.f624e, null, 18), 3);
                break;
            case 11:
                kg.a aVar2 = (kg.a) this.f622c;
                gf.u uVar = (gf.u) this.f623d;
                cf.i0 i0Var = (cf.i0) this.f624e;
                l0.t0 t0Var14 = (l0.t0) this.f621b;
                aVar2.invoke();
                long j10 = i0Var.f3946a;
                ug.b2 b2Var = uVar.f22779i;
                if (b2Var == null || !b2Var.isActive()) {
                    String str9 = ((gf.m) uVar.f22773c.getValue()).f22630a;
                    xg.h1 h1Var3 = uVar.f22773c;
                    do {
                        value2 = h1Var3.getValue();
                        mVar = (gf.m) value2;
                        Context context6 = qf.c.f30553c;
                        if (context6 != null) {
                            try {
                                objI5 = context6.getString(R.string.t_6aac99a8fb);
                            } catch (Throwable th7) {
                                objI5 = n5.i(th7);
                            }
                            boolean z2 = objI5 instanceof vf.h;
                            Object obj = objI5;
                            if (z2) {
                                obj = null;
                            }
                            String str10 = (String) obj;
                            if (str10 == null) {
                                str = "Removing plugin…";
                            } else {
                                str = str10;
                            }
                        } else {
                            str = "Removing plugin…";
                        }
                        break;
                    } while (!h1Var3.i(value2, gf.m.a(mVar, null, null, 0, 0, 0, false, null, null, false, true, str, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663)));
                    uVar.f22779i = ug.e0.D(androidx.lifecycle.t0.j(uVar), null, null, new gf.o(uVar, str9, j10, null, 1), 3);
                }
                t0Var14.setValue(null);
                break;
            case 12:
                kg.a aVar3 = (kg.a) this.f622c;
                gf.u uVar2 = (gf.u) this.f623d;
                we.b bVar = (we.b) this.f624e;
                l0.t0 t0Var15 = (l0.t0) this.f621b;
                aVar3.invoke();
                String project = bVar.f34972b;
                uVar2.getClass();
                kotlin.jvm.internal.m.f(project, "project");
                uVar2.g(project, true);
                t0Var15.setValue(null);
                break;
            case 13:
                gf.l2 l2Var2 = (gf.l2) this.f623d;
                xe.g gVar2 = (xe.g) this.f624e;
                l0.t0 t0Var16 = (l0.t0) this.f621b;
                l0.t0 t0Var17 = (l0.t0) this.f622c;
                l2Var2.getClass();
                ug.e0.D(androidx.lifecycle.t0.j(l2Var2), null, null, new gf.l1(l2Var2, gVar2, r7, i10), 3);
                t0Var16.setValue(null);
                t0Var17.setValue("");
                break;
            case 14:
                qf.s0 s0Var = (qf.s0) this.f621b;
                t0.a aVar4 = new t0.a(-445412867, new qf.w0(i4, (q5.j) this.f622c, (kg.a) this.f623d, (t0.a) this.f624e), true);
                s0Var.getClass();
                s0Var.f30996a.setValue(aVar4);
                break;
            default:
                zg.d dVar = (zg.d) this.f622c;
                SharedPreferences sharedPreferences2 = (SharedPreferences) this.f623d;
                l0.t0 t0Var18 = (l0.t0) this.f621b;
                ze.u uVar3 = (ze.u) this.f624e;
                t0Var18.setValue(Boolean.FALSE);
                sharedPreferences2.edit().putBoolean("autoInvited", true).putBoolean("autoInvitedV3", true).apply();
                ug.e0.D(dVar, null, null, new ze.g0(uVar3, r7, i4), 3);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ j0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f620a = i4;
        this.f621b = obj2;
        this.f622c = obj3;
        this.f623d = obj4;
        this.f624e = obj5;
    }

    public /* synthetic */ j0(Object obj, Object obj2, l0.t0 t0Var, l0.t0 t0Var2, int i4) {
        this.f620a = i4;
        this.f623d = obj;
        this.f624e = obj2;
        this.f621b = t0Var;
        this.f622c = t0Var2;
    }

    public /* synthetic */ j0(Object obj, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, int i4) {
        this.f620a = i4;
        this.f624e = obj;
        this.f621b = t0Var;
        this.f622c = t0Var2;
        this.f623d = t0Var3;
    }

    public /* synthetic */ j0(kg.a aVar, gf.u uVar, Object obj, l0.t0 t0Var, int i4) {
        this.f620a = i4;
        this.f622c = aVar;
        this.f623d = uVar;
        this.f624e = obj;
        this.f621b = t0Var;
    }

    public /* synthetic */ j0(l0.t0 t0Var, p3 p3Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f620a = 0;
        this.f621b = t0Var;
        this.f624e = p3Var;
        this.f622c = t0Var2;
        this.f623d = t0Var3;
    }

    public /* synthetic */ j0(zg.d dVar, SharedPreferences sharedPreferences, l0.t0 t0Var, ze.u uVar) {
        this.f620a = 15;
        this.f622c = dVar;
        this.f623d = sharedPreferences;
        this.f621b = t0Var;
        this.f624e = uVar;
    }
}
