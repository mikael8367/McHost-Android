package gf;

import android.content.Context;
import cf.bf;
import cf.cc;
import cf.dc;
import cf.dk;
import cf.h9;
import cf.l6;
import cf.s3;
import cf.th;
import cf.u8;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h9 f22534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cf.v2 f22535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public File f22537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dk f22538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final xg.h1 f22540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xg.s0 f22541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ug.b2 f22542i;
    public ug.b2 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ug.b2 f22543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f22544l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashSet f22545m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public xe.g f22546n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f22547o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f22548p;

    public l(h9 modrinth, cf.v2 curseForge, Context context) {
        kotlin.jvm.internal.m.f(modrinth, "modrinth");
        kotlin.jvm.internal.m.f(curseForge, "curseForge");
        kotlin.jvm.internal.m.f(context, "context");
        this.f22534a = modrinth;
        this.f22535b = curseForge;
        this.f22536c = context;
        List listF = th.F(curseForge, modrinth);
        u8 u8Var = u8.f4991a;
        this.f22538e = new dk(listF);
        boolean z2 = curseForge.b() == bf.f3311a;
        this.f22539f = z2;
        xg.h1 h1VarC = xg.k.c(new j());
        this.f22540g = h1VarC;
        this.f22541h = new xg.s0(h1VarC);
        this.f22544l = new LinkedHashMap();
        this.f22545m = new LinkedHashSet();
        i(this, new cf.c0(null, z2, 63), null);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new e5.a(this, (ag.c) null, 8), 3);
        this.f22547o = wf.t.f35060a;
    }

    public static final void a(l lVar, ArrayList arrayList) {
        Object value;
        LinkedHashMap counts = lVar.f22544l;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (lVar.f22545m.add(((vf.g) obj).f34445a)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            wf.r.Y((Iterable) ((vf.g) obj2).f34446b, arrayList3);
        }
        int size3 = arrayList3.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList3.get(i11);
            i11++;
            String str = (String) obj3;
            Integer num = (Integer) counts.get(str);
            counts.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        xg.h1 h1Var = lVar.f22540g;
        do {
            value = h1Var.getValue();
            List list = l6.f4209a;
            kotlin.jvm.internal.m.f(counts, "counts");
        } while (!h1Var.i(value, j.a((j) value, null, null, null, false, null, false, 0, null, null, null, false, null, null, false, l6.d(wf.m.S0(wf.m.I0(wf.m.H0(l6.d(counts.keySet()), new s3(counts, 2)), 12))), 32767)));
    }

    public static void i(l lVar, cf.c0 c0Var, u8 u8Var) {
        List list;
        List list2;
        lVar.getClass();
        ug.b2 b2Var = lVar.f22542i;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        wf.t tVar = wf.t.f35060a;
        synchronized (a.f22287a) {
            list = (List) a.f22288b.get(a.a(c0Var, u8Var));
        }
        xg.h1 h1Var = lVar.f22540g;
        j jVar = (j) h1Var.getValue();
        List list3 = ((j) lVar.f22540g.getValue()).f22491c;
        if (list3.isEmpty()) {
            if (list == null) {
                list = tVar;
            }
            list2 = list;
        } else {
            list2 = list3;
        }
        h1Var.k(null, j.a(jVar, c0Var, u8Var, list2, true, null, false, 0, null, null, null, false, null, null, false, null, 65504));
        lVar.f22542i = ug.e0.D(androidx.lifecycle.t0.j(lVar), null, null, new af.k2(lVar, c0Var, u8Var, tVar, null, 25), 3);
    }

    public final void b() {
        ug.b2 b2Var = this.f22543k;
        if (b2Var == null || !b2Var.isActive()) {
            ug.b2 b2Var2 = this.j;
            if (b2Var2 != null) {
                b2Var2.cancel(null);
            }
            c();
            xg.h1 h1Var = this.f22540g;
            j jVarA = j.a((j) h1Var.getValue(), null, null, null, false, null, false, 0, null, wf.t.f35060a, null, false, null, null, false, null, 59503);
            h1Var.getClass();
            h1Var.k(null, jVarA);
        }
    }

    public final void c() {
        xg.h1 h1Var;
        Object value;
        File file = this.f22537d;
        if (file != null) {
            file.delete();
        }
        this.f22537d = null;
        do {
            h1Var = this.f22540g;
            value = h1Var.getValue();
        } while (!h1Var.i(value, j.a((j) value, null, null, null, false, null, false, 0, null, null, null, false, null, null, false, null, 40959)));
    }

    public final void d() {
        xg.h1 h1Var = this.f22540g;
        j jVarA = j.a((j) h1Var.getValue(), null, null, null, false, null, false, 0, null, null, null, false, null, null, false, null, 63487);
        h1Var.getClass();
        h1Var.k(null, jVarA);
        b();
    }

    public final xg.s0 e() {
        return this.f22541h;
    }

    public final void f(z zVar, String str, int i4, boolean z2, xe.g gVar, List names, boolean z8) {
        kotlin.jvm.internal.m.f(names, "names");
        ug.b2 b2Var = this.f22543k;
        if (b2Var == null || !b2Var.isActive()) {
            xg.h1 h1Var = this.f22540g;
            if (((j) h1Var.getValue()).f22499l != null) {
                return;
            }
            this.f22546n = gVar;
            this.f22547o = names;
            this.f22548p = z8;
            dc dcVar = ((j) h1Var.getValue()).j;
            if (dcVar != null && ((j) h1Var.getValue()).d()) {
                j jVarA = j.a((j) h1Var.getValue(), null, null, null, false, null, false, 0, null, null, null, true, null, null, false, null, 64495);
                h1Var.getClass();
                h1Var.k(null, jVarA);
                this.f22543k = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new k(this, dcVar, z2, zVar, str, i4, gVar, names, z8, null), 3);
            }
        }
    }

    public final void h(cc project) {
        kotlin.jvm.internal.m.f(project, "project");
        ug.b2 b2Var = this.j;
        ag.c cVar = null;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        xg.h1 h1Var = this.f22540g;
        j jVarA = j.a((j) h1Var.getValue(), null, null, null, false, null, false, 0, project, wf.t.f35060a, null, true, null, null, false, null, 63599);
        h1Var.getClass();
        h1Var.k(null, jVarA);
        this.j = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new e5.a(project, this, cVar, 9), 3);
    }

    public final void j(dc release) {
        kotlin.jvm.internal.m.f(release, "release");
        xg.h1 h1Var = this.f22540g;
        j jVarA = j.a((j) h1Var.getValue(), null, null, null, false, null, false, 0, null, null, release, false, null, null, false, null, 59887);
        h1Var.getClass();
        h1Var.k(null, jVarA);
    }

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        File file = this.f22537d;
        if (file != null) {
            file.delete();
        }
    }
}
