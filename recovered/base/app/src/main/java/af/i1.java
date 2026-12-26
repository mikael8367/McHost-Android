package af;

import android.content.Context;
import cf.n5;
import cf.od;
import cf.th;
import cf.wa;
import cf.z6;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.b70;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f612d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i1(ag.c cVar, androidx.room.m0 m0Var, kg.c cVar2) {
        super(1, cVar);
        this.f609a = 1;
        this.f611c = m0Var;
        this.f612d = (cg.i) cVar2;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [cg.i, kg.c] */
    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        switch (this.f609a) {
            case 0:
                return new i1((n2) this.f611c, (c3) this.f612d, cVar, 0);
            case 1:
                return new i1(cVar, (androidx.room.m0) this.f611c, (cg.i) this.f612d);
            case 2:
                return new i1((bf.l0) this.f611c, (bf.e) this.f612d, cVar, 2);
            case 3:
                return new i1((bf.p3) this.f611c, (String) this.f612d, cVar, 3);
            case 4:
                return new i1((z6) this.f611c, (String) this.f612d, cVar, 4);
            case 5:
                return new i1((od) this.f611c, (String) this.f612d, cVar, 5);
            case 6:
                return new i1((ServerService) this.f611c, (ug.s) this.f612d, cVar, 6);
            case 7:
                return new i1((ServerService) this.f611c, (xe.g) this.f612d, cVar, 7);
            case 8:
                return new i1((ServerService) this.f611c, (File) this.f612d, cVar, 8);
            case 9:
                return new i1((androidx.room.m0) this.f611c, (kg.c) this.f612d, cVar, 9);
            case 10:
                return new i1((gf.l2) this.f611c, (String) this.f612d, cVar, 10);
            case 11:
                return new i1((b70) this.f611c, (kg.f) this.f612d, cVar, 11);
            case 12:
                return new i1((qf.r0) this.f611c, (String) this.f612d, cVar, 12);
            default:
                return new i1((w3.x) this.f612d, cVar);
        }
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        ag.c cVar = (ag.c) obj;
        switch (this.f609a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
        }
        return ((i1) create(cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:170:0x03df  */
    /* JADX WARN: Type inference failed for: r2v6, types: [cg.i, kg.c] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objInvoke;
        Object objA;
        String strB;
        Object objI;
        Object objD;
        w3.y0 r0Var;
        Object objF;
        int i4 = 3;
        int i10 = 10;
        int i11 = 2;
        ag.c cVar = null;
        int i12 = 0;
        int i13 = 1;
        switch (this.f609a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i14 = this.f610b;
                if (i14 == 0) {
                    n5.y(obj);
                    y2 y2Var = ((n2) this.f611c).f709a.f911c;
                    c3 c3Var = (c3) this.f612d;
                    String str = c3Var.f484a;
                    String str2 = c3Var.f485b;
                    String str3 = c3Var.f486c;
                    this.f610b = 1;
                    if (th.J(this, (AppDatabase_Impl) y2Var.f943a, new u2(str, str2, i12, str3), false, true) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                androidx.room.m0 m0Var = (androidx.room.m0) this.f611c;
                bg.a aVar2 = bg.a.f2840a;
                int i15 = this.f610b;
                try {
                    if (i15 == 0) {
                        n5.y(obj);
                        m0Var.beginTransaction();
                        ?? r7 = (cg.i) this.f612d;
                        this.f610b = 1;
                        objInvoke = r7.invoke(this);
                        if (objInvoke == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (i15 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        objInvoke = obj;
                    }
                    m0Var.setTransactionSuccessful();
                    m0Var.endTransaction();
                    return objInvoke;
                } catch (Throwable th2) {
                    m0Var.endTransaction();
                    throw th2;
                }
            case 2:
                bf.l0 l0Var = (bf.l0) this.f611c;
                bg.a aVar3 = bg.a.f2840a;
                int i16 = this.f610b;
                if (i16 != 0) {
                    if (i16 == 1) {
                        n5.y(obj);
                    } else {
                        if (i16 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                bf.q0 q0Var = l0Var.f2533a.f2367b;
                JSONObject jSONObjectPut = new JSONObject().put("serverId", ((bf.e) this.f612d).f2404a);
                kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                this.f610b = 1;
                if (q0Var.a("leave", jSONObjectPut, this) == aVar3) {
                    return aVar3;
                }
                this.f610b = 2;
                if (l0Var.b(this) == aVar3) {
                    return aVar3;
                }
                return vf.r.f34459a;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                int i17 = this.f610b;
                if (i17 == 0) {
                    n5.y(obj);
                    bf.q0 q0Var2 = ((bf.p3) this.f611c).f2648a.f2367b;
                    JSONObject jSONObjectPut2 = new JSONObject().put("serverId", (String) this.f612d);
                    kotlin.jvm.internal.m.e(jSONObjectPut2, "put(...)");
                    this.f610b = 1;
                    objA = q0Var2.a("access", jSONObjectPut2, this);
                    if (objA == aVar4) {
                        return aVar4;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    objA = obj;
                }
                kotlin.jvm.internal.m.d(objA, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) objA;
                xg.h1 h1Var = ((bf.p3) this.f611c).f2652e;
                pg.g gVarL = cf.l3.L(0, jSONObject.getJSONArray("grants").length());
                bf.p3 p3Var = (bf.p3) this.f611c;
                ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
                pg.f it = gVarL.iterator();
                while (it.f29952c) {
                    JSONObject jSONObject2 = jSONObject.getJSONArray("grants").getJSONObject(it.nextInt());
                    String string = jSONObject2.getString("grantee");
                    String strI = a4.a.i(string, "getString(...)", jSONObject2, MediationMetaData.KEY_NAME, "getString(...)");
                    JSONArray jSONArray = jSONObject2.getJSONArray("permissions");
                    kotlin.jvm.internal.m.e(jSONArray, "getJSONArray(...)");
                    p3Var.getClass();
                    arrayList.add(new bf.c1(string, strI, bf.p3.e(jSONArray)));
                }
                h1Var.getClass();
                h1Var.k(null, arrayList);
                JSONArray jSONArray2 = jSONObject.getJSONArray("invites");
                xg.h1 h1Var2 = ((bf.p3) this.f611c).f2653f;
                pg.g gVarL2 = cf.l3.L(0, jSONArray2.length());
                ArrayList arrayList2 = new ArrayList(wf.n.T(gVarL2, 10));
                pg.f it2 = gVarL2.iterator();
                while (it2.f29952c) {
                    arrayList2.add(jSONArray2.getJSONObject(it2.nextInt()));
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i18 = 0;
                while (i18 < size) {
                    Object obj2 = arrayList2.get(i18);
                    i18++;
                    JSONObject jSONObject3 = (JSONObject) obj2;
                    if (jSONObject3.isNull("revoked") && jSONObject3.isNull("redeemed") && (jSONObject3.isNull("expires") || jSONObject3.getDouble("expires") * ((double) 1000) > System.currentTimeMillis())) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList3, 10));
                int size2 = arrayList3.size();
                while (i12 < size2) {
                    Object obj3 = arrayList3.get(i12);
                    i12++;
                    JSONObject jSONObject4 = (JSONObject) obj3;
                    String string2 = jSONObject4.getString("id");
                    kotlin.jvm.internal.m.e(string2, "getString(...)");
                    if (jSONObject4.isNull("expires")) {
                        Context context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI = context.getString(R.string.hr_invite_no_expiry);
                            } catch (Throwable th3) {
                                objI = n5.i(th3);
                            }
                            if (objI instanceof vf.h) {
                                objI = cVar;
                            }
                            strB = (String) objI;
                            if (strB == null) {
                                strB = "Valid until you revoke it";
                            }
                        } else {
                            strB = "Valid until you revoke it";
                        }
                    } else {
                        strB = qf.c.b(new Object[]{DateFormat.getDateTimeInstance(i11, 3).format(new Date((long) (((double) 1000) * jSONObject4.getDouble("expires"))))}, R.string.hr_invite_expires, "Valid until %1$s");
                    }
                    arrayList4.add(new bf.d(string2, strB));
                    i11 = 2;
                    cVar = null;
                    break;
                }
                h1Var2.getClass();
                h1Var2.k(null, arrayList4);
                return vf.r.f34459a;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i19 = this.f610b;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                z6 z6Var = (z6) this.f611c;
                String str4 = (String) this.f612d;
                this.f610b = 1;
                Object objI2 = z6Var.i("https://api.modrinth.com/v2/version_files", 8388608, str4, this);
                return objI2 == aVar5 ? aVar5 : objI2;
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                int i20 = this.f610b;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                od odVar = (od) this.f611c;
                String str5 = (String) this.f612d;
                this.f610b = 1;
                Object objD2 = od.d(odVar, str5, this);
                return objD2 == aVar6 ? aVar6 : objD2;
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                int i21 = this.f610b;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                ServerService serverService = (ServerService) this.f611c;
                ug.s sVar = (ug.s) this.f612d;
                kotlin.jvm.internal.m.c(sVar);
                this.f610b = 1;
                List list = ServerService.f18777k0;
                serverService.l("[McHost] Waiting for the ad to be confirmed before preparing Bedrock and voice chat over the internet...");
                Object objA2 = qf.c.f30551a.a(sVar, 60000L, new df.g2(serverService, i4), new c0(i10, serverService, sVar), new com.unity3d.services.core.di.k(4), new df.n1(i10), new df.c0(i11, cVar, i13), this);
                return objA2 == aVar7 ? aVar7 : objA2;
            case 7:
                bg.a aVar8 = bg.a.f2840a;
                int i22 = this.f610b;
                if (i22 == 0) {
                    n5.y(obj);
                    ve.d0 d0VarV = ((ServerService) this.f611c).v();
                    String str6 = ((xe.g) this.f612d).f35954a;
                    this.f610b = 1;
                    if (d0VarV.c(str6, this) == aVar8) {
                        return aVar8;
                    }
                } else {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                ((ServerService) this.f611c).f18778a0 = null;
                ((ServerService) this.f611c).f18779b0 = false;
                return vf.r.f34459a;
            case 8:
                bg.a aVar9 = bg.a.f2840a;
                int i23 = this.f610b;
                if (i23 == 0) {
                    n5.y(obj);
                    wa waVarS = ((ServerService) this.f611c).s();
                    File file = (File) this.f612d;
                    this.f610b = 1;
                    cf.q qVar = cf.q.f4643a;
                    OkHttpClient okHttpClient = waVarS.f5186l;
                    bh.e eVar = ug.p0.f33590a;
                    if (ug.e0.P(bh.d.f2868b, new cf.p(okHttpClient, file, null), this) == aVar9) {
                        return aVar9;
                    }
                } else {
                    if (i23 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 9:
                bg.a aVar10 = bg.a.f2840a;
                int i24 = this.f610b;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                androidx.room.m0 m0Var2 = (androidx.room.m0) this.f611c;
                e5.c cVar2 = new e5.c(m0Var2, cVar, (kg.c) this.f612d, i12);
                this.f610b = 1;
                Object objUseConnection = m0Var2.useConnection(false, cVar2, this);
                return objUseConnection == aVar10 ? aVar10 : objUseConnection;
            case 10:
                bg.a aVar11 = bg.a.f2840a;
                int i25 = this.f610b;
                if (i25 == 0) {
                    n5.y(obj);
                    qf.r0 r0Var2 = ((gf.l2) this.f611c).f22574g;
                    String str7 = (String) this.f612d;
                    this.f610b = 1;
                    if (r0Var2.c(str7, this) == aVar11) {
                        return aVar11;
                    }
                } else {
                    if (i25 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    ((vf.i) obj).getClass();
                }
                return vf.r.f34459a;
            case 11:
                bg.a aVar12 = bg.a.f2840a;
                int i26 = this.f610b;
                if (i26 == 0) {
                    n5.y(obj);
                    b70 b70Var = (b70) this.f611c;
                    j0.o oVar = new j0.o(b70Var, i12);
                    gf.m1 m1Var = new gf.m1((kg.f) this.f612d, b70Var, cVar, 11);
                    this.f610b = 1;
                    if (j0.t1.s(oVar, m1Var, this) == aVar12) {
                        return aVar12;
                    }
                } else {
                    if (i26 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 12:
                bg.a aVar13 = bg.a.f2840a;
                int i27 = this.f610b;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                FirebaseAuth firebaseAuth = ((qf.r0) this.f611c).f30981a;
                String string3 = sg.k.V0((String) this.f612d).toString();
                firebaseAuth.getClass();
                w8.z.e(string3);
                w8.z.e(string3);
                za.a aVar14 = new za.a(new x9.b0(26));
                aVar14.E = 1;
                Task taskY = new za.a0(firebaseAuth, string3, aVar14, i13).y(firebaseAuth, firebaseAuth.f18332i, firebaseAuth.f18333k);
                kotlin.jvm.internal.m.e(taskY, "sendPasswordResetEmail(...)");
                this.f610b = 1;
                Object objD3 = s5.r.d(taskY, this);
                return objD3 == aVar13 ? aVar13 : objD3;
            default:
                w3.x xVar = (w3.x) this.f612d;
                bg.a aVar15 = bg.a.f2840a;
                int i28 = this.f610b;
                try {
                    if (i28 == 0) {
                        n5.y(obj);
                        this.f610b = 1;
                        objF = w3.x.f(xVar, true, this);
                        if (objF == aVar15) {
                            return aVar15;
                        }
                    } else {
                        if (i28 != 1) {
                            if (i28 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            th = (Throwable) this.f611c;
                            n5.y(obj);
                            objD = obj;
                            r0Var = new w3.r0(((Number) objD).intValue(), th);
                            return new vf.g(r0Var, Boolean.TRUE);
                        }
                        n5.y(obj);
                        objF = obj;
                    }
                    r0Var = (w3.y0) objF;
                    break;
                } catch (Throwable th4) {
                    th = th4;
                    w3.i0 i0VarG = xVar.g();
                    this.f611c = th;
                    this.f610b = 2;
                    objD = i0VarG.d(this);
                    if (objD == aVar15) {
                        return aVar15;
                    }
                }
                return new vf.g(r0Var, Boolean.TRUE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(Object obj, Object obj2, ag.c cVar, int i4) {
        super(1, cVar);
        this.f609a = i4;
        this.f611c = obj;
        this.f612d = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(w3.x xVar, ag.c cVar) {
        super(1, cVar);
        this.f609a = 13;
        this.f612d = xVar;
    }
}
