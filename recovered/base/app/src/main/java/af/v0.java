package af;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import lf.t4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v0 implements kg.c {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f880a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f885f;

    public /* synthetic */ v0(gf.z zVar, String str, File file, l0.t0 t0Var, l0.t0 t0Var2, kg.a aVar, l0.t0 t0Var3) {
        this.f882c = zVar;
        this.f883d = str;
        this.f884e = file;
        this.f881b = t0Var;
        this.f885f = t0Var2;
        this.D = aVar;
        this.C = t0Var3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        String str;
        Object objI;
        switch (this.f880a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f882c;
                ug.c0 c0Var = (ug.c0) this.f883d;
                jf.i iVar = (jf.i) this.f884e;
                l0.t0 t0Var = this.f881b;
                l0.t0 t0Var2 = (l0.t0) this.f885f;
                l0.t0 t0Var3 = this.C;
                l0.t0 t0Var4 = (l0.t0) this.D;
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                LazyColumn.b(arrayList.size(), new x1(0, new l(8), arrayList), new y1(0, arrayList), new t0.a(-632812321, new z1(arrayList, c0Var, iVar, t0Var, t0Var2, t0Var3, t0Var4), true));
                break;
            case 1:
                zg.d dVar = (zg.d) this.f882c;
                l0.t0 t0Var5 = this.f881b;
                Context context = (Context) this.f883d;
                File file = (File) this.f884e;
                List list = (List) this.f885f;
                l0.x0 x0Var = (l0.x0) this.C;
                l0.x0 x0Var2 = (l0.x0) this.D;
                List uris = (List) obj;
                kotlin.jvm.internal.m.f(uris, "uris");
                if (!uris.isEmpty()) {
                    t0Var5.setValue(Boolean.TRUE);
                    ug.e0.D(dVar, null, null, new dd.r0(uris, context, file, list, x0Var, t0Var5, x0Var2, null), 3);
                }
                return vf.r.f34459a;
            case 2:
                l0.t0 t0Var6 = this.f881b;
                gf.u uVar = (gf.u) this.f882c;
                l0.t0 t0Var7 = (l0.t0) this.f885f;
                l0.t0 t0Var8 = this.C;
                t1.r0 r0Var = (t1.r0) this.f883d;
                l0.t0 t0Var9 = (l0.t0) this.D;
                e.h hVar = (e.h) this.f884e;
                y.f LazyColumn2 = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn2, "$this$LazyColumn");
                if (((gf.m) t0Var6.getValue()).f22632c.isEmpty() && ((gf.m) t0Var6.getValue()).f22649u.isEmpty() && !((gf.m) t0Var6.getValue()).f22636g && ((gf.m) t0Var6.getValue()).f22637h == null) {
                    y.f.a(LazyColumn2, null, new t0.a(1109199327, new lf.c3(t0Var6, uVar), true), 3);
                }
                if (!((gf.m) t0Var6.getValue()).f22641m.isEmpty()) {
                    y.f.a(LazyColumn2, null, new t0.a(1064714376, new lf.c3(uVar, t0Var6, 1), true), 3);
                }
                List list2 = ((gf.m) t0Var6.getValue()).f22641m;
                LazyColumn2.b(list2.size(), new lf.p3(0, new kf.e0(19), list2), new a2(17, list2), new t0.a(-632812321, new bf.c3(list2, t0Var6, uVar, t0Var7, t0Var8, 2), true));
                if (!((gf.m) t0Var6.getValue()).f22651w.isEmpty()) {
                    y.f.a(LazyColumn2, null, new t0.a(-2059044249, new ef.b1(t0Var6, 8), true), 3);
                }
                List list3 = ((gf.m) t0Var6.getValue()).f22651w;
                LazyColumn2.b(list3.size(), new lf.p3(1, new kf.e0(20), list3), new a2(18, list3), new t0.a(-632812321, new bf.d3(list3, r0Var, t0Var9, t0Var6, 3), true));
                if (!((gf.m) t0Var6.getValue()).f22648t && sg.k.s0(((gf.m) t0Var6.getValue()).f22631b)) {
                    y.f.a(LazyColumn2, "local-plugin-add", new t0.a(-887835578, new lf.d3(hVar, t0Var6, 0), true), 2);
                }
                List list4 = ((gf.m) t0Var6.getValue()).f22644p;
                LazyColumn2.b(list4.size(), new x1(27, new kf.e0(21), list4), new a2(14, list4), new t0.a(-632812321, new bf.b3(3, list4), true));
                List list5 = ((gf.m) t0Var6.getValue()).f22632c;
                LazyColumn2.b(list5.size(), new x1(28, new kf.e0(22), list5), new a2(15, list5), new t0.a(-632812321, new lf.o3(list5, uVar, t0Var6, 0), true));
                List list6 = ((gf.m) t0Var6.getValue()).f22649u;
                LazyColumn2.b(list6.size(), new x1(29, new kf.e0(23), list6), new a2(16, list6), new t0.a(-632812321, new lf.o3(list6, uVar, t0Var6, 1), true));
                y.f.a(LazyColumn2, null, new t0.a(1726209178, new lf.c3(uVar, t0Var6, 2), true), 3);
                break;
            case 3:
                zg.d dVar2 = (zg.d) this.f882c;
                l0.t0 t0Var10 = this.f881b;
                l0.t0 t0Var11 = (l0.t0) this.f885f;
                String str2 = (String) this.f883d;
                xe.g gVar = (xe.g) this.f884e;
                l0.t0 t0Var12 = this.C;
                l0.t0 t0Var13 = (l0.t0) this.D;
                p8.a aVar = (p8.a) obj;
                String str3 = aVar.f29775b;
                if (str3 == null || aVar.f29779f != null) {
                    str3 = null;
                }
                if (str3 == null) {
                    t0Var10.setValue(Boolean.FALSE);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.pst_drive_failed);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Google Drive access was not allowed.";
                        }
                    } else {
                        str = "Google Drive access was not allowed.";
                    }
                    t0Var11.setValue(str);
                    break;
                } else {
                    ug.e0.D(dVar2, null, null, new t1(str2, str3, gVar, t0Var10, t0Var11, t0Var12, t0Var13, (ag.c) null, 8), 3);
                }
                return vf.r.f34459a;
            default:
                gf.z zVar = (gf.z) this.f882c;
                String str4 = (String) this.f883d;
                File file2 = (File) this.f884e;
                l0.t0 t0Var14 = this.f881b;
                l0.t0 t0Var15 = (l0.t0) this.f885f;
                kg.a aVar2 = (kg.a) this.D;
                l0.t0 t0Var16 = this.C;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                t0Var14.setValue(Boolean.TRUE);
                t0Var15.setValue(null);
                String name = file2.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                zVar.t(str4, name, zBooleanValue, new t4(aVar2, t0Var14, t0Var16, 2), new hf.d(t0Var14, t0Var15, 7), true);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ v0(ArrayList arrayList, ug.c0 c0Var, jf.i iVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f882c = arrayList;
        this.f883d = c0Var;
        this.f884e = iVar;
        this.f881b = t0Var;
        this.f885f = t0Var2;
        this.C = t0Var3;
        this.D = t0Var4;
    }

    public /* synthetic */ v0(l0.t0 t0Var, gf.u uVar, l0.t0 t0Var2, l0.t0 t0Var3, t1.r0 r0Var, l0.t0 t0Var4, e.h hVar) {
        this.f881b = t0Var;
        this.f882c = uVar;
        this.f885f = t0Var2;
        this.C = t0Var3;
        this.f883d = r0Var;
        this.D = t0Var4;
        this.f884e = hVar;
    }

    public /* synthetic */ v0(zg.d dVar, l0.t0 t0Var, Context context, File file, List list, l0.x0 x0Var, l0.x0 x0Var2) {
        this.f882c = dVar;
        this.f881b = t0Var;
        this.f883d = context;
        this.f884e = file;
        this.f885f = list;
        this.C = x0Var;
        this.D = x0Var2;
    }

    public /* synthetic */ v0(zg.d dVar, l0.t0 t0Var, l0.t0 t0Var2, String str, xe.g gVar, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f882c = dVar;
        this.f881b = t0Var;
        this.f885f = t0Var2;
        this.f883d = str;
        this.f884e = gVar;
        this.C = t0Var3;
        this.D = t0Var4;
    }
}
