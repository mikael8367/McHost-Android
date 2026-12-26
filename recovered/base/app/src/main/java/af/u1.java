package af;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import cf.ge;
import cf.h9;
import cf.l5;
import cf.n5;
import cf.th;
import cf.wa;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import j0.y5;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Set;
import lf.e4;
import lf.x3;
import org.json.JSONArray;
import qf.j5;
import qf.r5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f865f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(p3 p3Var, n2 n2Var, l0.t0 t0Var, ag.c cVar) {
        super(2, cVar);
        this.f860a = 0;
        this.f865f = p3Var;
        this.C = n2Var;
        this.f863d = t0Var;
    }

    private final Object j(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        vf.r rVar = vf.r.f34459a;
        if (i4 == 0) {
            n5.y(obj);
            n1.a0 a0Var = (n1.a0) this.f864e;
            d0.r1 r1Var = new d0.r1((zg.d) this.f865f, (l0.t0) this.f862c, (w.k) this.C, null);
            d0.n nVar = new d0.n((l0.t0) this.f863d, 2);
            this.f861b = 1;
            cf.h2 h2Var = v.x1.f33873a;
            Object objM = ug.e0.m(new u1(a0Var, r1Var, nVar, new v.u0(a0Var), (ag.c) null), this);
            if (objM != aVar) {
                objM = rVar;
            }
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return rVar;
    }

    private final Object k(Object obj) throws NoSuchAlgorithmException, IOException {
        String str;
        cf.w wVarG;
        df.p1 p1VarE;
        df.m0 m0Var;
        String string;
        ServerProcess serverProcess = (ServerProcess) this.C;
        vf.k kVar = serverProcess.f18750m0;
        File file = serverProcess.f18730b;
        Context context = serverProcess.f18732c;
        xe.g gVar = serverProcess.f18728a;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        if (i4 == 0) {
            n5.y(obj);
            if (gVar.f35958e == xe.k.f35995a && gVar.E == null) {
                String str2 = gVar.f35972t;
                if (str2 == null) {
                    str2 = "server.jar";
                }
                str = str2;
                if (!sg.r.Y(str, "@", false) && (wVarG = ServerProcess.G(serverProcess, str)) == cf.w.JRE25) {
                    p1VarE = ServerProcess.E(serverProcess, str);
                    if (kotlin.jvm.internal.m.a(wf.m.m0(p1VarE.f20107a), "-jar")) {
                        df.u0 u0Var = df.u0.f20196a;
                        df.m0 m0VarG = df.u0.g(file, str);
                        if (m0VarG != null) {
                            this.f862c = str;
                            this.f863d = wVarG;
                            this.f864e = p1VarE;
                            this.f865f = m0VarG;
                            this.f861b = 1;
                            if (ServerProcess.B(serverProcess, wVarG, this) == aVar) {
                                return aVar;
                            }
                            m0Var = m0VarG;
                        }
                    }
                }
            }
            return null;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        df.m0 m0Var2 = (df.m0) this.f865f;
        p1VarE = (df.p1) this.f864e;
        wVarG = (cf.w) this.f863d;
        str = (String) this.f862c;
        n5.y(obj);
        m0Var = m0Var2;
        df.p1 p1Var = p1VarE;
        cf.w wVar = wVarG;
        String str3 = context.getApplicationInfo().nativeLibraryDir;
        File fileI0 = serverProcess.i0(wVar);
        int i10 = gVar.f35960g;
        boolean z2 = p1Var.f20109c;
        List list = p1Var.f20107a;
        j5 j5VarL = qf.t.l(context, i10, z2);
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors < 1) {
            iAvailableProcessors = 1;
        }
        List list2 = df.m1.f20039a;
        String[] strArrH = ServerProcess.h(serverProcess, df.m1.a((File) kVar.getValue(), iAvailableProcessors, cf.l3.n(iAvailableProcessors, 1, 4), cf.l3.n(iAvailableProcessors, 1, 2)), wVar);
        df.u0 u0Var2 = df.u0.f20196a;
        List listU = wf.l.U(strArrH);
        File file2 = new File(fileI0, "EXTRACTED");
        if (!file2.isFile()) {
            file2 = null;
        }
        if (file2 == null || (string = sg.k.V0(hg.l.A(file2)).toString()) == null) {
            string = "";
        }
        String strM = df.u0.m(file, str, m0Var, listU, string);
        kotlin.jvm.internal.m.c(str3);
        String[] strArrD = ServerProcess.d(serverProcess, str3, fileI0, wVar, (File) kVar.getValue(), j5VarL.f30758a, j5VarL.f30759b, strArrH, p1Var);
        String[] strArrE = ServerProcess.e(serverProcess, str3, fileI0, (File) serverProcess.f18750m0.getValue(), ServerProcess.f(serverProcess, ServerProcess.A(serverProcess), str3, fileI0, wVar), wVar);
        File fileE = l5.e(context, wVar);
        if (fileE == null) {
            return null;
        }
        String str4 = gVar.f35954a;
        String absolutePath = fileE.getAbsolutePath();
        kotlin.jvm.internal.m.e(absolutePath, "getAbsolutePath(...)");
        return new df.n0(str4, absolutePath, wf.m.h0(list.size(), wf.l.U(strArrD)), wf.m.A0(wf.m.g0(2, list), th.F("-cp", wf.m.s0(m0Var.f20037a, ":", null, null, new df.n1(4), 30), m0Var.f20038b)), wf.l.U(strArrE), serverProcess.f18730b, strM);
    }

    private final Object l(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        p6.i iVar = (p6.i) this.f862c;
        k6.h hVar = new k6.h(iVar, ((e6.i) this.f863d).f20746g, 0, iVar, (q6.g) this.f864e, (e6.c) this.f865f, ((Bitmap) this.C) != null);
        this.f861b = 1;
        Object objB = hVar.b(iVar, this);
        return objB == aVar ? aVar : objB;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a5 A[Catch: all -> 0x001c, Exception -> 0x001f, PHI: r4
      0x01a5: PHI (r4v14 java.lang.String) = (r4v11 java.lang.String), (r4v15 java.lang.String) binds: [B:50:0x0115, B:55:0x0135] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {Exception -> 0x001f, blocks: (B:6:0x0015, B:66:0x01c0, B:68:0x01c8, B:69:0x01ce, B:76:0x01e8, B:79:0x01ed, B:84:0x01f7, B:75:0x01e4, B:15:0x002e, B:54:0x012f, B:56:0x0137, B:57:0x013d, B:63:0x01a5, B:49:0x010b, B:51:0x0117), top: B:123:0x000f, outer: #4 }] */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01bd, code lost:
    
        if (r0 == r3) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object m(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.u1.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b9 A[Catch: Exception -> 0x0030, CancellationException -> 0x0033, TryCatch #2 {CancellationException -> 0x0033, Exception -> 0x0030, blocks: (B:8:0x0029, B:42:0x00d5, B:43:0x00da, B:47:0x00ee, B:49:0x00f4, B:52:0x00fe, B:54:0x0104, B:56:0x0113, B:60:0x011e, B:61:0x0122, B:62:0x0156, B:34:0x00b3, B:36:0x00b9, B:39:0x00c8, B:17:0x0042, B:18:0x0047, B:24:0x005c, B:25:0x0063, B:27:0x0072, B:29:0x00a7, B:31:0x00ad, B:33:0x00b1, B:21:0x0050), top: B:76:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8 A[Catch: Exception -> 0x0030, CancellationException -> 0x0033, PHI: r7 r8
      0x00c8: PHI (r7v8 java.lang.String) = (r7v9 java.lang.String), (r7v13 java.lang.String) binds: [B:37:0x00c5, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r8v2 int) = (r8v3 int), (r8v0 int) binds: [B:37:0x00c5, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0033, Exception -> 0x0030, blocks: (B:8:0x0029, B:42:0x00d5, B:43:0x00da, B:47:0x00ee, B:49:0x00f4, B:52:0x00fe, B:54:0x0104, B:56:0x0113, B:60:0x011e, B:61:0x0122, B:62:0x0156, B:34:0x00b3, B:36:0x00b9, B:39:0x00c8, B:17:0x0042, B:18:0x0047, B:24:0x005c, B:25:0x0063, B:27:0x0072, B:29:0x00a7, B:31:0x00ad, B:33:0x00b1, B:21:0x0050), top: B:76:0x001d }] */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d2, code lost:
    
        if (r10 == r6) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d2 -> B:42:0x00d5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object n(java.lang.Object r40) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.u1.n(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (gf.l2.d(r8, r1, r7) == r0) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object o(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.u1.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a5 A[Catch: all -> 0x0050, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:17:0x004a, B:27:0x006d, B:30:0x0077, B:38:0x00a5), top: B:76:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3 A[Catch: all -> 0x010f, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x010f, blocks: (B:36:0x009b, B:48:0x00d3, B:33:0x007e), top: B:85:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed A[Catch: all -> 0x010c, PHI: r3
      0x00ed: PHI (r3v14 af.u1) = (r3v6 af.u1), (r3v15 af.u1) binds: [B:51:0x00ea, B:18:0x004d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {all -> 0x010c, blocks: (B:53:0x00ed, B:50:0x00e6), top: B:83:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0128  */
    private final Object p(Object obj) throws Throwable {
        Throwable th2;
        u1 u1Var;
        Throwable th3;
        Throwable th4;
        String strB;
        String strB2;
        String str;
        String strB3;
        Throwable th5;
        String strB4;
        String str2 = (String) this.f865f;
        gf.l2 l2Var = (gf.l2) this.C;
        qf.p2 p2Var = l2Var.f22576h;
        ug.c0 c0Var = (ug.c0) this.f864e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        vf.r rVar = vf.r.f34459a;
        try {
            try {
                switch (i4) {
                    case 0:
                        n5.y(obj);
                        try {
                            List list = qf.p2.A;
                            strB2 = qf.t.b(str2);
                            Set set = gf.l2.Q1;
                            l2Var.i("[McHost] Checking McHost Premium account status.");
                            this.f864e = c0Var;
                            this.f862c = strB2;
                            this.f861b = 1;
                            obj = l2Var.U(false, true, this);
                            if (obj != aVar) {
                                if (kotlin.jvm.internal.m.a((Boolean) obj, Boolean.TRUE)) {
                                    l2Var.A1 = str2;
                                    this.f864e = c0Var;
                                    this.f862c = null;
                                    this.f861b = 2;
                                    if (l2Var.c0(false, this) != aVar) {
                                        l2Var.B1 = null;
                                        List list2 = qf.p2.A;
                                        strB3 = qf.t.b(str2);
                                        this.f864e = null;
                                        this.f862c = null;
                                        this.f863d = rVar;
                                        this.f861b = 3;
                                        if (p2Var.u(strB3, this) != aVar) {
                                            return rVar;
                                        }
                                    }
                                } else {
                                    Set set2 = gf.l2.Q1;
                                    l2Var.i("[McHost] Checking Google Play Premium subscription.");
                                    this.f864e = c0Var;
                                    this.f862c = null;
                                    this.f861b = 4;
                                    str = strB2;
                                    u1Var = this;
                                    try {
                                        if (l2Var.a0(u1Var, str, false, true, false) == aVar) {
                                            l2Var.A1 = str2;
                                            l2Var.B1 = null;
                                            try {
                                                List list3 = qf.p2.A;
                                                strB4 = qf.t.b(str2);
                                                u1Var.f864e = null;
                                                u1Var.f862c = null;
                                                u1Var.f861b = 5;
                                                if (p2Var.u(strB4, this) == aVar) {
                                                    return rVar;
                                                }
                                            } catch (Throwable th6) {
                                                th5 = th6;
                                                n5.i(th5);
                                                return rVar;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        th2 = th;
                                        l2Var.B1 = null;
                                        try {
                                            List list4 = qf.p2.A;
                                            strB = qf.t.b(str2);
                                            u1Var.f864e = null;
                                            u1Var.f862c = th2;
                                            u1Var.f861b = 6;
                                            if (p2Var.u(strB, this) != aVar) {
                                                throw th2;
                                            }
                                        } catch (Throwable th8) {
                                            th3 = th2;
                                            th4 = th8;
                                            n5.i(th4);
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            u1Var = this;
                            th2 = th;
                            l2Var.B1 = null;
                            List list5 = qf.p2.A;
                            strB = qf.t.b(str2);
                            u1Var.f864e = null;
                            u1Var.f862c = th2;
                            u1Var.f861b = 6;
                            if (p2Var.u(strB, this) != aVar) {
                                throw th2;
                            }
                        }
                        return aVar;
                    case 1:
                        strB2 = (String) ((Serializable) this.f862c);
                        n5.y(obj);
                        if (kotlin.jvm.internal.m.a((Boolean) obj, Boolean.TRUE)) {
                            l2Var.A1 = str2;
                            this.f864e = c0Var;
                            this.f862c = null;
                            this.f861b = 2;
                            if (l2Var.c0(false, this) != aVar) {
                                l2Var.B1 = null;
                                List list6 = qf.p2.A;
                                strB3 = qf.t.b(str2);
                                this.f864e = null;
                                this.f862c = null;
                                this.f863d = rVar;
                                this.f861b = 3;
                                if (p2Var.u(strB3, this) != aVar) {
                                    return rVar;
                                }
                            }
                        } else {
                            Set set3 = gf.l2.Q1;
                            l2Var.i("[McHost] Checking Google Play Premium subscription.");
                            this.f864e = c0Var;
                            this.f862c = null;
                            this.f861b = 4;
                            str = strB2;
                            u1Var = this;
                            if (l2Var.a0(u1Var, str, false, true, false) == aVar) {
                                l2Var.A1 = str2;
                                l2Var.B1 = null;
                                List list7 = qf.p2.A;
                                strB4 = qf.t.b(str2);
                                u1Var.f864e = null;
                                u1Var.f862c = null;
                                u1Var.f861b = 5;
                                if (p2Var.u(strB4, this) == aVar) {
                                    return rVar;
                                }
                            }
                        }
                        return aVar;
                    case 2:
                        n5.y(obj);
                        l2Var.B1 = null;
                        List list8 = qf.p2.A;
                        strB3 = qf.t.b(str2);
                        this.f864e = null;
                        this.f862c = null;
                        this.f863d = rVar;
                        this.f861b = 3;
                        if (p2Var.u(strB3, this) != aVar) {
                            return rVar;
                        }
                        return aVar;
                    case 3:
                        vf.r rVar2 = (vf.r) this.f863d;
                        n5.y(obj);
                        return rVar2;
                    case 4:
                        n5.y(obj);
                        u1Var = this;
                        l2Var.A1 = str2;
                        l2Var.B1 = null;
                        List list9 = qf.p2.A;
                        strB4 = qf.t.b(str2);
                        u1Var.f864e = null;
                        u1Var.f862c = null;
                        u1Var.f861b = 5;
                        if (p2Var.u(strB4, this) == aVar) {
                            return aVar;
                        }
                        return rVar;
                    case 5:
                        try {
                            n5.y(obj);
                            return rVar;
                        } catch (Throwable th10) {
                            th5 = th10;
                            n5.i(th5);
                            return rVar;
                        }
                    case 6:
                        th3 = (Throwable) ((Serializable) this.f862c);
                        try {
                            n5.y(obj);
                            throw th3;
                        } catch (Throwable th11) {
                            th4 = th11;
                            n5.i(th4);
                            throw th3;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th12) {
                th2 = th12;
                u1Var = this;
            }
        } catch (Throwable th13) {
            n5.i(th13);
            return rVar;
        }
    }

    private final Object q(Object obj) {
        Object objI;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        vf.r rVar = vf.r.f34459a;
        try {
            if (i4 == 0) {
                n5.y(obj);
                ServerService serverService = (ServerService) this.f862c;
                ServerProcess serverProcess = (ServerProcess) this.f863d;
                String str = (String) this.f865f;
                String str2 = serverProcess.f18728a.f35954a;
                this.f864e = null;
                this.f861b = 1;
                if (serverService.A(str2, str, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            objI = rVar;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        gf.l2 l2Var = (gf.l2) this.C;
        Throwable thB = vf.i.b(objI);
        if (thB != null) {
            String message = thB.getMessage();
            if (message == null) {
                message = "Command could not be sent.";
            }
            String strConcat = "[McHost] ".concat(message);
            Set set = gf.l2.Q1;
            l2Var.i(strConcat);
        }
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (gf.l2.d(r12, r3, r11) == r2) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object r(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.u1.r(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0128 A[Catch: all -> 0x012b, TryCatch #5 {all -> 0x012b, blocks: (B:52:0x0124, B:54:0x0128, B:57:0x012d), top: B:100:0x0124 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0152 A[Catch: all -> 0x0155, TryCatch #1 {all -> 0x0155, blocks: (B:68:0x014e, B:70:0x0152, B:73:0x0157), top: B:93:0x014e }] */
    /* JADX WARN: Code duplicated, block: B:93:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.Collection] */
    private final Object s(Object obj) throws Throwable {
        ug.i1 i1VarU;
        xg.h1 h1Var;
        o0.e eVar;
        r0.b bVar;
        s5.l lVar;
        List listV;
        l0.m1 m1Var;
        l0.m1 m1Var2;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        ag.c cVar = null;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (s5.l) this.f862c;
            i1VarU = (ug.i1) this.f864e;
            try {
                n5.y(obj);
                lVar.a();
                m1Var2 = (l0.m1) this.f863d;
                synchronized (m1Var2.f26342b) {
                    try {
                        if (m1Var2.f26343c == i1VarU) {
                            m1Var2.f26343c = null;
                        }
                        m1Var2.s();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                xg.h1 h1Var2 = l0.m1.f26339v;
                l0.o0.b(((l0.m1) this.f863d).f26360u);
                return vf.r.f34459a;
            } catch (Throwable th3) {
                th = th3;
                lVar.a();
                m1Var = (l0.m1) this.f863d;
                synchronized (m1Var.f26342b) {
                    try {
                        if (m1Var.f26343c == i1VarU) {
                            m1Var.f26343c = null;
                        }
                        m1Var.s();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                xg.h1 h1Var3 = l0.m1.f26339v;
                l0.o0.b(((l0.m1) this.f863d).f26360u);
                throw th;
            }
        }
        n5.y(obj);
        i1VarU = ug.e0.u(((ug.c0) this.f864e).getCoroutineContext());
        l0.m1 m1Var3 = (l0.m1) this.f863d;
        synchronized (m1Var3.f26342b) {
            Throwable th5 = m1Var3.f26344d;
            if (th5 != null) {
                throw th5;
            }
            if (((l0.j1) m1Var3.f26357r.getValue()).compareTo(l0.j1.f26304b) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (m1Var3.f26343c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            m1Var3.f26343c = i1VarU;
            m1Var3.s();
        }
        d0.s sVar = new d0.s((l0.m1) this.f863d, 6);
        ze.f fVar = v0.m.f33946a;
        v0.m.f(v0.l.f33944c);
        synchronized (v0.m.f33947b) {
            v0.m.f33952g = wf.m.B0(v0.m.f33952g, sVar);
        }
        s5.l lVar2 = new s5.l(sVar);
        xg.h1 h1Var4 = l0.m1.f26339v;
        l0.o0 o0Var = ((l0.m1) this.f863d).f26360u;
        do {
            h1Var = l0.m1.f26339v;
            eVar = (o0.e) h1Var.getValue();
            bVar = (r0.b) eVar;
            s0.b bVar2 = s0.b.f31790a;
            q0.c cVar2 = bVar.f31220c;
            if (!cVar2.containsKey(o0Var)) {
                if (bVar.isEmpty()) {
                    bVar = new r0.b(o0Var, o0Var, cVar2.c(o0Var, new r0.a(bVar2, bVar2)));
                } else {
                    Object obj2 = bVar.f31219b;
                    Object obj3 = cVar2.get(obj2);
                    kotlin.jvm.internal.m.c(obj3);
                    bVar = new r0.b(bVar.f31218a, o0Var, cVar2.c(obj2, new r0.a(((r0.a) obj3).f31215a, o0Var)).c(o0Var, new r0.a(obj2, bVar2)));
                }
            }
            if (eVar == bVar) {
                break;
            }
        } while (!h1Var.i(eVar, bVar));
        try {
            l0.m1 m1Var4 = (l0.m1) this.f863d;
            synchronized (m1Var4.f26342b) {
                listV = m1Var4.v();
            }
            int size = listV.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((l0.t) listV.get(i10)).q();
            }
            gf.m1 m1Var5 = new gf.m1((l0.l1) this.f865f, (l0.p0) this.C, cVar, 14);
            this.f864e = i1VarU;
            this.f862c = lVar2;
            this.f861b = 1;
            if (ug.e0.m(m1Var5, this) == aVar) {
                return aVar;
            }
            lVar = lVar2;
            lVar.a();
            m1Var2 = (l0.m1) this.f863d;
            synchronized (m1Var2.f26342b) {
                if (m1Var2.f26343c == i1VarU) {
                    m1Var2.f26343c = null;
                }
                m1Var2.s();
                xg.h1 h1Var5 = l0.m1.f26339v;
                l0.o0.b(((l0.m1) this.f863d).f26360u);
                return vf.r.f34459a;
            }
        } catch (Throwable th6) {
            th = th6;
            lVar = lVar2;
            lVar.a();
            m1Var = (l0.m1) this.f863d;
            synchronized (m1Var.f26342b) {
                if (m1Var.f26343c == i1VarU) {
                    m1Var.f26343c = null;
                }
                m1Var.s();
                xg.h1 h1Var6 = l0.m1.f26339v;
                l0.o0.b(((l0.m1) this.f863d).f26360u);
                throw th;
            }
        }
    }

    private final Object t(Object obj) throws Throwable {
        l0.t0 t0Var;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        int i10 = 1;
        if (i4 == 0) {
            n5.y(obj);
            l0.t0 t0Var2 = (l0.t0) this.f863d;
            gf.i iVar = (gf.i) this.f864e;
            File file = (File) this.f865f;
            this.f862c = t0Var2;
            this.f861b = 1;
            bh.e eVar = ug.p0.f33590a;
            Object objP = ug.e0.P(bh.d.f2868b, new gf.f(iVar, file, null, i10), this);
            if (objP == aVar) {
                return aVar;
            }
            t0Var = t0Var2;
            obj = objP;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t0Var = (l0.t0) this.f862c;
            n5.y(obj);
        }
        t0Var.setValue((String) obj);
        ((l0.t0) this.C).setValue(Boolean.FALSE);
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (r12 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b6, code lost:
    
        if (r12 == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object u(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            bg.a r1 = bg.a.f2840a
            int r0 = r11.f861b
            r2 = 3
            r3 = 2
            r4 = 1
            r9 = 0
            if (r0 == 0) goto L25
            if (r0 == r4) goto L21
            if (r0 == r3) goto L1d
            if (r0 != r2) goto L15
            cf.n5.y(r12)
            goto Lb9
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1d:
            cf.n5.y(r12)
            goto L8c
        L21:
            cf.n5.y(r12)
            goto L51
        L25:
            cf.n5.y(r12)
            java.lang.Object r12 = r11.f864e
            r6 = r12
            gf.i r6 = (gf.i) r6
            java.lang.Object r12 = r11.f865f
            r7 = r12
            java.io.File r7 = (java.io.File) r7
            java.lang.Object r12 = r11.f862c
            l0.t0 r12 = (l0.t0) r12
            java.lang.Object r12 = r12.getValue()
            r8 = r12
            java.lang.String r8 = (java.lang.String) r8
            r11.f861b = r4
            bh.e r12 = ug.p0.f33590a
            bh.d r12 = bh.d.f2868b
            af.s r5 = new af.s
            r10 = 7
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.Object r12 = ug.e0.P(r12, r5, r11)
            if (r12 != r1) goto L51
            goto Lb8
        L51:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            java.lang.Object r0 = r11.f863d
            l0.t0 r0 = (l0.t0) r0
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r0.setValue(r4)
            if (r12 == 0) goto L8f
            java.lang.Object r12 = r11.C
            j0.y5 r12 = (j0.y5) r12
            android.content.Context r0 = qf.c.f30553c
            if (r0 == 0) goto L81
            r2 = 2131756561(0x7f100611, float:1.9144033E38)
            java.lang.String r0 = r0.getString(r2)     // Catch: java.lang.Throwable -> L72
            goto L77
        L72:
            r0 = move-exception
            vf.h r0 = cf.n5.i(r0)
        L77:
            boolean r2 = r0 instanceof vf.h
            if (r2 == 0) goto L7c
            goto L7d
        L7c:
            r9 = r0
        L7d:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L83
        L81:
            java.lang.String r9 = "File saved successfully"
        L83:
            r11.f861b = r3
            java.lang.Object r12 = j0.y5.b(r12, r9, r11)
            if (r12 != r1) goto L8c
            goto Lb8
        L8c:
            j0.g6 r12 = (j0.g6) r12
            goto Lbb
        L8f:
            java.lang.Object r12 = r11.C
            j0.y5 r12 = (j0.y5) r12
            android.content.Context r0 = qf.c.f30553c
            if (r0 == 0) goto Lae
            r3 = 2131756347(0x7f10053b, float:1.9143599E38)
            java.lang.String r0 = r0.getString(r3)     // Catch: java.lang.Throwable -> L9f
            goto La4
        L9f:
            r0 = move-exception
            vf.h r0 = cf.n5.i(r0)
        La4:
            boolean r3 = r0 instanceof vf.h
            if (r3 == 0) goto La9
            goto Laa
        La9:
            r9 = r0
        Laa:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto Lb0
        Lae:
            java.lang.String r9 = "Error saving file"
        Lb0:
            r11.f861b = r2
            java.lang.Object r12 = j0.y5.b(r12, r9, r11)
            if (r12 != r1) goto Lb9
        Lb8:
            return r1
        Lb9:
            j0.g6 r12 = (j0.g6) r12
        Lbb:
            vf.r r12 = vf.r.f34459a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: af.u1.u(java.lang.Object):java.lang.Object");
    }

    private final Object v(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        if (i4 == 0) {
            n5.y(obj);
            androidx.lifecycle.p pVar = (androidx.lifecycle.p) this.f864e;
            u1 u1Var = new u1((l0.t0) this.f862c, (String) this.f865f, (e.h) this.C, (l0.t0) this.f863d, (ag.c) null);
            this.f861b = 1;
            if (androidx.lifecycle.t0.k(pVar, androidx.lifecycle.o.f1481d, u1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }

    private final Object w(Object obj) {
        ug.c0 c0Var = (ug.c0) this.f864e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        if (i4 == 0) {
            n5.y(obj);
            d6.f fVarW = l0.p.W(new x3((l0.t0) this.f862c, 4));
            androidx.room.f1 f1Var = new androidx.room.f1(c0Var, (String) this.f865f, (l0.t0) this.f862c, (e.h) this.C, (l0.t0) this.f863d);
            this.f864e = null;
            this.f861b = 1;
            if (fVarW.collect(f1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }

    private final Object x(Object obj) {
        r5 r5Var = (r5) this.C;
        String str = (String) this.f865f;
        Context context = (Context) this.f863d;
        ug.c0 c0Var = (ug.c0) this.f864e;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        try {
            if (i4 == 0) {
                n5.y(obj);
                ug.e0.D(c0Var, null, null, new gf.h2(context, str, r5Var, (ag.c) null), 3);
                xg.t0 t0Var = (xg.t0) this.f862c;
                b5.k kVar = new b5.k(4, context, str, r5Var);
                this.f864e = null;
                this.f861b = 1;
                if (t0Var.collect(kVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            throw new bb.m(18, (byte) 0);
        } catch (Throwable th2) {
            qf.n3.b(context, str, r5Var, new e4(22));
            throw th2;
        }
    }

    private final Object y(Object obj) {
        n1.a0 a0Var = (n1.a0) this.f862c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f861b;
        if (i4 == 0) {
            n5.y(obj);
            v.v1 v1Var = new v.v1((ug.c0) this.f864e, (kg.f) this.f863d, (kg.c) this.f865f, (kg.c) this.C, new v.u0(a0Var), null);
            this.f861b = 1;
            if (v.i0.g(a0Var, v1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Type inference failed for: r4v33, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r5v33, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f860a) {
            case 0:
                u1 u1Var = new u1((p3) this.f865f, (n2) this.C, (l0.t0) this.f863d, cVar);
                u1Var.f864e = obj;
                return u1Var;
            case 1:
                bf.p3 p3Var = (bf.p3) this.f863d;
                return new u1(cVar, (bf.g2) this.C, (bf.g3) this.f864e, p3Var, (String) this.f865f);
            case 2:
                u1 u1Var2 = new u1((h9) this.f865f, (cf.c0) this.C, cVar, 2);
                u1Var2.f863d = obj;
                return u1Var2;
            case 3:
                return new u1((wa) this.f862c, (String) this.f863d, (File) this.f865f, (String) this.C, cVar, 3);
            case 4:
                u1 u1Var3 = new u1((JSONArray) this.f862c, (wa) this.f863d, (String) this.f865f, (cf.b0) this.C, cVar, 4);
                u1Var3.f864e = obj;
                return u1Var3;
            case 5:
                return new u1((d0.z1) this.f863d, (l0.t0) this.f862c, (g2.v) this.f864e, (f0.k1) this.f865f, (g2.m) this.C, cVar);
            case 6:
                return new u1((a0.f) this.f862c, (g2.u) this.f863d, (d0.z1) this.f864e, (d0.a2) this.f865f, (g2.o) this.C, cVar, 6);
            case 7:
                u1 u1Var4 = new u1((zg.d) this.f865f, (l0.t0) this.f862c, (w.k) this.C, (l0.t0) this.f863d, cVar);
                u1Var4.f864e = obj;
                return u1Var4;
            case 8:
                return new u1((ServerProcess) this.C, cVar);
            case 9:
                return new u1((p6.i) this.f862c, (e6.i) this.f863d, (q6.g) this.f864e, (e6.c) this.f865f, (Bitmap) this.C, cVar, 9);
            case 10:
                u1 u1Var5 = new u1((ef.z1) this.f863d, (Activity) this.f865f, (String) this.C, cVar, 10);
                u1Var5.f864e = obj;
                return u1Var5;
            case 11:
                u1 u1Var6 = new u1((gf.u) this.f863d, (String) this.f865f, (ge) this.C, cVar, 11);
                u1Var6.f864e = obj;
                return u1Var6;
            case 12:
                u1 u1Var7 = new u1((gf.l2) this.f865f, (Intent) this.C, cVar, 12);
                u1Var7.f864e = obj;
                return u1Var7;
            case 13:
                u1 u1Var8 = new u1((String) this.f865f, (gf.l2) this.C, cVar, 13);
                u1Var8.f864e = obj;
                return u1Var8;
            case 14:
                u1 u1Var9 = new u1((ServerService) this.f862c, (ServerProcess) this.f863d, (String) this.f865f, (gf.l2) this.C, cVar, 14);
                u1Var9.f864e = obj;
                return u1Var9;
            case 15:
                u1 u1Var10 = new u1((gf.l2) this.f865f, (Activity) this.C, cVar, 15);
                u1Var10.f864e = obj;
                return u1Var10;
            case 16:
                u1 u1Var11 = new u1((l0.m1) this.f863d, (l0.l1) this.f865f, (l0.p0) this.C, cVar, 16);
                u1Var11.f864e = obj;
                return u1Var11;
            case 17:
                return new u1((gf.i) this.f864e, (File) this.f865f, (l0.t0) this.f863d, (l0.t0) this.C, cVar);
            case 18:
                return new u1((gf.i) this.f864e, (File) this.f865f, (y5) this.C, (l0.t0) this.f862c, (l0.t0) this.f863d, cVar);
            case 19:
                u1 u1Var12 = new u1((l0.t0) this.f862c, (String) this.f865f, (e.h) this.C, (l0.t0) this.f863d, cVar);
                u1Var12.f864e = obj;
                return u1Var12;
            case 20:
                return new u1((androidx.lifecycle.p) this.f864e, (l0.t0) this.f862c, (String) this.f865f, (e.h) this.C, (l0.t0) this.f863d, cVar);
            case 21:
                u1 u1Var13 = new u1((xg.t0) this.f862c, (Context) this.f863d, (String) this.f865f, (r5) this.C, cVar, 21);
                u1Var13.f864e = obj;
                return u1Var13;
            case 22:
                u1 u1Var14 = new u1((n1.a0) this.f862c, (kg.f) this.f863d, (kg.c) this.f865f, (v.u0) this.C, cVar);
                u1Var14.f864e = obj;
                return u1Var14;
            case 23:
                u1 u1Var15 = new u1((n1.a0) this.f862c, (kg.f) this.f863d, (kg.c) this.f865f, (kg.c) this.C, cVar, 23);
                u1Var15.f864e = obj;
                return u1Var15;
            default:
                return new u1((xe.i) this.f864e, (SharedPreferences) this.f865f, (l0.t0) this.f862c, (l0.t0) this.f863d, (l0.t0) this.C, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f860a) {
            case 0:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((u1) create((n1.a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 16:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 17:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 18:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 19:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 20:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 21:
                ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 22:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 23:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((u1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02bd A[LOOP:1: B:134:0x02b7->B:136:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:143:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:153:0x0314 A[LOOP:3: B:152:0x0312->B:153:0x0314, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x033d A[LOOP:4: B:155:0x0337->B:157:0x033d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x0365  */
    /* JADX WARN: Code duplicated, block: B:168:0x037c  */
    /* JADX WARN: Code duplicated, block: B:175:0x039a  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:182:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:192:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:194:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:197:0x0413  */
    /* JADX WARN: Code duplicated, block: B:202:0x041f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0429  */
    /* JADX WARN: Code duplicated, block: B:220:0x0480  */
    /* JADX WARN: Code duplicated, block: B:223:0x048e  */
    /* JADX WARN: Code duplicated, block: B:226:0x0498  */
    /* JADX WARN: Code duplicated, block: B:231:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:234:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:236:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:241:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:243:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:245:0x04e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:261:0x051e  */
    /* JADX WARN: Code duplicated, block: B:269:0x0533  */
    /* JADX WARN: Code duplicated, block: B:330:0x065b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0668  */
    /* JADX WARN: Code duplicated, block: B:350:0x069b  */
    /* JADX WARN: Code duplicated, block: B:354:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:356:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:492:0x0b7a A[PHI: r38 r39
      0x0b7a: PHI (r38v2 java.lang.String) = (r38v3 java.lang.String), (r38v0 java.lang.String) binds: [B:490:0x0b76, B:487:0x0b63] A[DONT_GENERATE, DONT_INLINE]
      0x0b7a: PHI (r39v2 java.lang.String) = (r39v3 java.lang.String), (r39v0 java.lang.String) binds: [B:490:0x0b76, B:487:0x0b63] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:495:0x0ba8 A[PHI: r3 r38 r39
      0x0ba8: PHI (r3v16 java.lang.Object) = (r3v20 java.lang.Object), (r3v25 java.lang.Object) binds: [B:493:0x0ba5, B:486:0x0b5c] A[DONT_GENERATE, DONT_INLINE]
      0x0ba8: PHI (r38v1 java.lang.String) = (r38v2 java.lang.String), (r38v0 java.lang.String) binds: [B:493:0x0ba5, B:486:0x0b5c] A[DONT_GENERATE, DONT_INLINE]
      0x0ba8: PHI (r39v1 java.lang.String) = (r39v2 java.lang.String), (r39v0 java.lang.String) binds: [B:493:0x0ba5, B:486:0x0b5c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:497:0x0bdb  */
    /* JADX WARN: Code duplicated, block: B:498:0x0bec  */
    /* JADX WARN: Code duplicated, block: B:538:0x04e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x064b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x0506 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x036c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:561:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:? A[LOOP:6: B:203:0x0423->B:567:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x052c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x052d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x052d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:0x0529 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x0529 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x0529 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:? A[LOOP:8: B:224:0x0492->B:575:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x04c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x0527 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x0527 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x066b A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0bf5, code lost:
    
        if (r0.f(r40) == r2) goto L501;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [l0.t0] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, l0.t0] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v9, types: [l0.t0] */
    /* JADX WARN: Type inference failed for: r5v36, types: [cg.i, kg.f] */
    /* JADX WARN: Type inference failed for: r6v67, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r7v38, types: [wf.t] */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v40, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:500:0x0bf5 -> B:502:0x0bf9). Please report as a decompilation issue!!! */
    @Override // cg.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.u1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(ag.c cVar, bf.g2 g2Var, bf.g3 g3Var, bf.p3 p3Var, String str) {
        super(2, cVar);
        this.f860a = 1;
        this.f863d = p3Var;
        this.f864e = g3Var;
        this.f865f = str;
        this.C = g2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(androidx.lifecycle.p pVar, l0.t0 t0Var, String str, e.h hVar, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f860a = 20;
        this.f864e = pVar;
        this.f862c = t0Var;
        this.f865f = str;
        this.C = hVar;
        this.f863d = t0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.f860a = 8;
        this.C = serverProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(d0.z1 z1Var, l0.t0 t0Var, g2.v vVar, f0.k1 k1Var, g2.m mVar, ag.c cVar) {
        super(2, cVar);
        this.f860a = 5;
        this.f863d = z1Var;
        this.f862c = t0Var;
        this.f864e = vVar;
        this.f865f = k1Var;
        this.C = mVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(gf.i iVar, File file, y5 y5Var, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f860a = 18;
        this.f864e = iVar;
        this.f865f = file;
        this.C = y5Var;
        this.f862c = t0Var;
        this.f863d = t0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(gf.i iVar, File file, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f860a = 17;
        this.f864e = iVar;
        this.f865f = file;
        this.f863d = t0Var;
        this.C = t0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f860a = i4;
        this.f865f = obj;
        this.C = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(Object obj, Object obj2, Object obj3, ag.c cVar, int i4) {
        super(2, cVar);
        this.f860a = i4;
        this.f863d = obj;
        this.f865f = obj2;
        this.C = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(Object obj, Object obj2, Object obj3, Object obj4, ag.c cVar, int i4) {
        super(2, cVar);
        this.f860a = i4;
        this.f862c = obj;
        this.f863d = obj2;
        this.f865f = obj3;
        this.C = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ag.c cVar, int i4) {
        super(2, cVar);
        this.f860a = i4;
        this.f862c = obj;
        this.f863d = obj2;
        this.f864e = obj3;
        this.f865f = obj4;
        this.C = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(l0.t0 t0Var, String str, e.h hVar, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f860a = 19;
        this.f862c = t0Var;
        this.f865f = str;
        this.C = hVar;
        this.f863d = t0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u1(n1.a0 a0Var, kg.f fVar, kg.c cVar, v.u0 u0Var, ag.c cVar2) {
        super(2, cVar2);
        this.f860a = 22;
        this.f862c = a0Var;
        this.f863d = (cg.i) fVar;
        this.f865f = (kotlin.jvm.internal.n) cVar;
        this.C = u0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(xe.i iVar, SharedPreferences sharedPreferences, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, ag.c cVar) {
        super(2, cVar);
        this.f860a = 24;
        this.f864e = iVar;
        this.f865f = sharedPreferences;
        this.f862c = t0Var;
        this.f863d = t0Var2;
        this.C = t0Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(zg.d dVar, l0.t0 t0Var, w.k kVar, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f860a = 7;
        this.f865f = dVar;
        this.f862c = t0Var;
        this.C = kVar;
        this.f863d = t0Var2;
    }
}
