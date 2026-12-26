package cf;

import android.content.Context;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.mcdroid.service.ServerProcess;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Properties;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class qk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kj f4720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4 f4721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OkHttpClient f4722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f4723d;

    public qk(kj servers, p4 files, OkHttpClient http, Context context) {
        kotlin.jvm.internal.m.f(servers, "servers");
        kotlin.jvm.internal.m.f(files, "files");
        kotlin.jvm.internal.m.f(http, "http");
        kotlin.jvm.internal.m.f(context, "context");
        this.f4720a = servers;
        this.f4721b = files;
        this.f4722c = http;
        this.f4723d = context;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:55:0x015c  */
    /* JADX WARN: Code duplicated, block: B:63:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static final Object a(qk qkVar, String str, boolean z2, List list, cg.c cVar) throws Throwable {
        ok okVar;
        String str2;
        List list2;
        boolean z8;
        xe.g gVar;
        boolean z10;
        boolean z11;
        ServerProcess serverProcess;
        String str3;
        xe.g gVar2;
        xe.g gVarA;
        File fileW;
        ug.x1 x1Var;
        pk pkVar;
        String str4;
        lj ljVar;
        qk qkVar2 = qkVar;
        qkVar2.getClass();
        if (cVar instanceof ok) {
            okVar = (ok) cVar;
            int i4 = okVar.F;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                okVar.F = i4 - Integer.MIN_VALUE;
            } else {
                okVar = new ok(qkVar2, cVar);
            }
        } else {
            okVar = new ok(qkVar2, cVar);
        }
        ok okVar2 = okVar;
        Object obj = okVar2.D;
        bg.a aVar = bg.a.f2840a;
        int i10 = okVar2.F;
        if (i10 == 0) {
            n5.y(obj);
            okVar2.f4530a = str;
            okVar2.f4531b = list;
            okVar2.f4535f = z2;
            okVar2.F = 1;
            Object objB = qkVar2.b(str, okVar2);
            if (objB != aVar) {
                str2 = str;
                list2 = list;
                z8 = z2;
                obj = objB;
            }
            return aVar;
        }
        if (i10 == 1) {
            boolean z12 = okVar2.f4535f;
            List list3 = okVar2.f4531b;
            String str5 = okVar2.f4530a;
            n5.y(obj);
            z8 = z12;
            list2 = list3;
            str2 = str5;
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xe.g gVar3 = okVar2.f4534e;
                n5.y(obj);
                return gVar3;
            }
            boolean z13 = okVar2.C;
            z10 = okVar2.f4535f;
            xe.g gVar4 = okVar2.f4534e;
            serverProcess = okVar2.f4533d;
            gVar2 = okVar2.f4532c;
            str3 = okVar2.f4530a;
            n5.y(obj);
            z11 = z13;
            gVar = gVar4;
        }
        gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, z11, (String) obj, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -49153, 63);
        p4 p4Var = qkVar2.f4721b;
        Context context = qkVar2.f4723d;
        p4Var.getClass();
        fileW = p4.w(context, gVar2);
        if (gVarA.f35967o) {
            p4 p4Var2 = new p4();
            str4 = gVarA.f35972t;
            if (str4 == null) {
                str4 = "server.jar";
            }
            ljVar = p4Var2.e(fileW, str4).f4456d;
            if (ljVar != lj.VELOCITY || ljVar == lj.BUNGEECORD) {
                throw new IllegalArgumentException("This proxy does not support the Minecraft whitelist. Configure access on its backend server.");
            }
        }
        x1Var = ug.x1.f33620a;
        pkVar = new pk(qkVar2, str3, z10, gVarA, serverProcess, fileW, (ag.c) null);
        okVar2.f4530a = null;
        okVar2.f4531b = null;
        okVar2.f4532c = null;
        okVar2.f4533d = null;
        okVar2.f4534e = gVarA;
        okVar2.f4535f = z10;
        okVar2.F = 3;
        if (ug.e0.P(x1Var, pkVar, okVar2) != aVar) {
            return aVar;
        }
        return gVarA;
        xe.g gVar5 = (xe.g) obj;
        ServerProcess serverProcessB = rk.b();
        ServerProcess serverProcess2 = (serverProcessB != null && kotlin.jvm.internal.m.a(serverProcessB.f18728a.f35954a, str2) && (serverProcessB.o0() || serverProcessB.W.f36175a.getValue() == xe.i.f35981b)) ? serverProcessB : null;
        if (serverProcess2 != null && serverProcess2.W.f36175a.getValue() != xe.i.f35982c) {
            throw new IllegalStateException("Wait until the server finishes starting or stopping, then save again.");
        }
        if (serverProcess2 != null && serverProcess2.f18728a.f35966n != gVar5.f35966n) {
            throw new IllegalStateException("Restart the server to apply its changed online mode before editing the whitelist.");
        }
        boolean z14 = gVar5.f35966n;
        okVar2.f4530a = str2;
        okVar2.f4531b = null;
        okVar2.f4532c = gVar5;
        okVar2.f4533d = serverProcess2;
        okVar2.f4534e = gVar5;
        okVar2.f4535f = z8;
        okVar2.C = z8;
        okVar2.F = 2;
        bh.e eVar = ug.p0.f33590a;
        bh.d dVar = bh.d.f2868b;
        mk mkVar = new mk(list2, gVar5, z14, qkVar, null);
        qkVar2 = qkVar;
        Object objP = ug.e0.P(dVar, mkVar, okVar2);
        if (objP != aVar) {
            gVar = gVar5;
            z10 = z8;
            z11 = z10;
            serverProcess = serverProcess2;
            obj = objP;
            str3 = str2;
            gVar2 = gVar;
            gVarA = xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, z11, (String) obj, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -49153, 63);
            p4 p4Var3 = qkVar2.f4721b;
            Context context2 = qkVar2.f4723d;
            p4Var3.getClass();
            fileW = p4.w(context2, gVar2);
            if (gVarA.f35967o) {
                p4 p4Var4 = new p4();
                str4 = gVarA.f35972t;
                if (str4 == null) {
                    str4 = "server.jar";
                }
                ljVar = p4Var4.e(fileW, str4).f4456d;
                if (ljVar != lj.VELOCITY) {
                }
                throw new IllegalArgumentException("This proxy does not support the Minecraft whitelist. Configure access on its backend server.");
            }
            x1Var = ug.x1.f33620a;
            pkVar = new pk(qkVar2, str3, z10, gVarA, serverProcess, fileW, (ag.c) null);
            okVar2.f4530a = null;
            okVar2.f4531b = null;
            okVar2.f4532c = null;
            okVar2.f4533d = null;
            okVar2.f4534e = gVarA;
            okVar2.f4535f = z10;
            okVar2.F = 3;
            if (ug.e0.P(x1Var, pkVar, okVar2) != aVar) {
                return gVarA;
            }
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(String str, cg.c cVar) throws Throwable {
        lk lkVar;
        String string;
        xe.g gVar;
        String str2;
        boolean z2;
        String str3 = str;
        if (cVar instanceof lk) {
            lkVar = (lk) cVar;
            int i4 = lkVar.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lkVar.C = i4 - Integer.MIN_VALUE;
            } else {
                lkVar = new lk(this, cVar);
            }
        } else {
            lkVar = new lk(this, cVar);
        }
        Object objM = lkVar.f4284e;
        bg.a aVar = bg.a.f2840a;
        int i10 = lkVar.C;
        kj kjVar = this.f4720a;
        if (i10 == 0) {
            n5.y(objM);
            lkVar.f4280a = str3;
            lkVar.C = 1;
            objM = kjVar.f4173a.m(str3, lkVar);
            if (objM != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            str3 = lkVar.f4280a;
            n5.y(objM);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z8 = lkVar.f4283d;
            String str4 = lkVar.f4282c;
            xe.g gVar2 = lkVar.f4281b;
            n5.y(objM);
            z2 = z8;
            gVar = gVar2;
            str2 = str4;
        }
        return xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, z2, str2, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -49153, 63);
        xe.g gVar3 = (xe.g) objM;
        if (gVar3 == null) {
            throw new IllegalStateException("Server no longer exists.");
        }
        if (!sg.k.s0(gVar3.f35968p)) {
            return gVar3;
        }
        this.f4721b.getClass();
        File fileW = p4.w(this.f4723d, gVar3);
        Properties properties = new Properties();
        File file = new File(fileW, "server.properties");
        if (file.exists()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                properties.load(fileInputStream);
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        File file2 = new File(fileW, "whitelist.json");
        if (file2.exists()) {
            List<jk> listK = j5.k(hg.l.A(file2));
            JSONArray jSONArray = new JSONArray();
            for (jk jkVar : listK) {
                jSONArray.put(new JSONObject().put("uuid", jkVar.f4088b).put(MediationMetaData.KEY_NAME, jkVar.f4087a));
            }
            string = jSONArray.toString(2);
            kotlin.jvm.internal.m.e(string, "toString(...)");
        } else {
            string = "[]";
        }
        boolean zR = sg.r.R(properties.getProperty("white-list"), AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        lkVar.f4280a = null;
        lkVar.f4281b = gVar3;
        lkVar.f4282c = string;
        lkVar.f4283d = zR;
        lkVar.C = 2;
        Object objJ = th.J(lkVar, (AppDatabase_Impl) kjVar.f4173a.f35031a, new we.l(string, 0, str3, zR), false, true);
        if (objJ != bg.a.f2840a) {
            objJ = vf.r.f34459a;
        }
        if (objJ != aVar) {
            gVar = gVar3;
            str2 = string;
            z2 = zR;
            return xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, z2, str2, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -49153, 63);
        }
        return aVar;
    }
}
