package gf;

import android.content.Context;
import cf.i4;
import cf.kj;
import cf.p4;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kj f22458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4 f22459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.h1 f22462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xg.s0 f22463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final xg.h1 f22464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xg.s0 f22465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xg.h1 f22466i;
    public final xg.s0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final xg.h1 f22467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final xg.s0 f22468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final xg.h1 f22469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final xg.s0 f22470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public xe.g f22471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public List f22472p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ug.b2 f22473q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g f22474r;

    public i(androidx.lifecycle.q0 savedStateHandle, kj serverRepository, p4 fileRepository, Context context) {
        kotlin.jvm.internal.m.f(savedStateHandle, "savedStateHandle");
        kotlin.jvm.internal.m.f(serverRepository, "serverRepository");
        kotlin.jvm.internal.m.f(fileRepository, "fileRepository");
        kotlin.jvm.internal.m.f(context, "context");
        this.f22458a = serverRepository;
        this.f22459b = fileRepository;
        this.f22460c = context;
        Object objB = savedStateHandle.b("serverId");
        if (objB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f22461d = (String) objB;
        wf.t tVar = wf.t.f35060a;
        xg.h1 h1VarC = xg.k.c(tVar);
        this.f22462e = h1VarC;
        this.f22463f = new xg.s0(h1VarC);
        xg.h1 h1VarC2 = xg.k.c("");
        this.f22464g = h1VarC2;
        this.f22465h = new xg.s0(h1VarC2);
        xg.h1 h1VarC3 = xg.k.c(null);
        this.f22466i = h1VarC3;
        this.j = new xg.s0(h1VarC3);
        xg.h1 h1VarC4 = xg.k.c(null);
        this.f22467k = h1VarC4;
        this.f22468l = new xg.s0(h1VarC4);
        xg.h1 h1VarC5 = xg.k.c("");
        this.f22469m = h1VarC5;
        this.f22470n = new xg.s0(h1VarC5);
        this.f22472p = tVar;
        this.f22474r = new g(16, 0.75f, true);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new d(this, null, 0), 3);
    }

    public static final void a(i iVar) {
        List list;
        String string = sg.k.V0((String) iVar.f22464g.getValue()).toString();
        xg.h1 h1Var = iVar.f22462e;
        if (string.length() == 0) {
            list = iVar.f22472p;
        } else {
            List list2 = iVar.f22472p;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                String name = ((i4) obj).f3963a.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                if (sg.k.e0(name, string, true)) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        h1Var.j(list);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:10:0x001f, B:12:0x0045), top: B:17:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:17:0x001f A[EXC_TOP_SPLITTER, PHI: r0
      0x001f: PHI (r0v3 java.io.File) = (r0v2 java.io.File), (r0v11 java.io.File) binds: [B:3:0x0009, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0045, please report this as an issue */
    public final boolean b(File file) {
        String strY0;
        String path;
        File fileW = (File) this.f22467k.getValue();
        if (fileW != null) {
            try {
                String path2 = fileW.getCanonicalFile().getPath();
                kotlin.jvm.internal.m.e(path2, "getPath(...)");
                strY0 = sg.k.Y0(path2, File.separatorChar);
                path = file.getCanonicalFile().getPath();
                if (!kotlin.jvm.internal.m.a(path, strY0)) {
                    kotlin.jvm.internal.m.c(path);
                    if (sg.r.Y(path, strY0 + File.separator, false)) {
                    }
                }
                return true;
            } catch (Exception unused) {
            }
        } else {
            xe.g gVar = this.f22471o;
            if (gVar != null) {
                this.f22459b.getClass();
                fileW = p4.w(this.f22460c, gVar);
            } else {
                fileW = null;
            }
            if (fileW != null) {
                String path3 = fileW.getCanonicalFile().getPath();
                kotlin.jvm.internal.m.e(path3, "getPath(...)");
                strY0 = sg.k.Y0(path3, File.separatorChar);
                path = file.getCanonicalFile().getPath();
                if (!kotlin.jvm.internal.m.a(path, strY0)) {
                    kotlin.jvm.internal.m.c(path);
                    if (sg.r.Y(path, strY0 + File.separator, false)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void c(File dir) {
        kotlin.jvm.internal.m.f(dir, "dir");
        if (dir.isDirectory() && b(dir)) {
            xg.h1 h1Var = this.f22466i;
            h1Var.getClass();
            h1Var.k(null, dir);
            e("");
            d(false);
        }
    }

    public final void d(boolean z2) {
        n4.a aVarJ = androidx.lifecycle.t0.j(this);
        bh.e eVar = ug.p0.f33590a;
        ug.e0.D(aVarJ, bh.d.f2868b, null, new h(this, z2, null), 2);
    }

    public final void e(String query) {
        kotlin.jvm.internal.m.f(query, "query");
        xg.h1 h1Var = this.f22464g;
        if (kotlin.jvm.internal.m.a(h1Var.getValue(), query)) {
            return;
        }
        h1Var.getClass();
        ag.c cVar = null;
        h1Var.k(null, query);
        ug.b2 b2Var = this.f22473q;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        this.f22473q = ug.e0.D(androidx.lifecycle.t0.j(this), ug.p0.f33590a, null, new d(this, cVar, 1), 2);
    }
}
