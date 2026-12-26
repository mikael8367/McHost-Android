package af;

import android.content.Context;
import android.net.Uri;
import android.text.format.Formatter;
import android.view.View;
import cf.bl;
import cf.h7;
import cf.n5;
import cf.q5;
import cf.vk;
import cf.wa;
import cf.wk;
import cf.zk;
import com.fatfrog.mchost.R;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f1 extends cg.i implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f543f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context, gf.u uVar, String str, Uri uri, ag.c cVar) {
        super(2, cVar);
        this.f538a = 8;
        this.f542e = context;
        this.f543f = uVar;
        this.C = str;
        this.D = uri;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:113:0x0241  */
    /* JADX WARN: Code duplicated, block: B:119:0x0250 A[LOOP:1: B:107:0x01d9->B:119:0x0250, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x024a A[EDGE_INSN: B:156:0x024a->B:116:0x024a BREAK  A[LOOP:1: B:107:0x01d9->B:119:0x0250], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[Catch: all -> 0x001b, Exception -> 0x001e, q5 -> 0x0021, CancellationException -> 0x0024, TryCatch #9 {all -> 0x001b, blocks: (B:7:0x0016, B:30:0x00a0, B:31:0x00aa, B:33:0x00b9, B:34:0x00f4, B:45:0x010d, B:46:0x0117, B:48:0x0126, B:49:0x0157, B:57:0x016b, B:64:0x017e, B:68:0x0184, B:63:0x017a, B:73:0x018c, B:74:0x0192, B:75:0x0193, B:82:0x01a6, B:86:0x01ac, B:81:0x01a2, B:126:0x025d, B:127:0x0267, B:129:0x0276, B:130:0x02a4, B:133:0x02ab, B:20:0x0033, B:78:0x019c, B:60:0x0174), top: B:146:0x0008, inners: #0, #5 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0189 A[PHI: r5
      0x0189: PHI (r5v10 java.lang.String) = (r5v7 java.lang.String), (r5v13 java.lang.String), (r5v16 java.lang.String) binds: [B:102:0x01cc, B:87:0x01ae, B:69:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r36v1 */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r36v3 */
    /* JADX WARN: Type inference failed for: r36v4 */
    /* JADX WARN: Type inference failed for: r36v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r36v6 */
    /* JADX WARN: Type inference failed for: r36v7 */
    private final Object j(Object obj) throws Throwable {
        Object value;
        gf.m mVarA;
        Object value2;
        gf.m mVarA2;
        String str;
        Object objI;
        String str2;
        ?? r36;
        String str3;
        xg.h1 h1Var;
        String str4;
        Object value3;
        gf.m mVarA3;
        ?? r37;
        Object obj2;
        Object objI2;
        Object objI3;
        File file;
        Object objP;
        String str5;
        xg.h1 h1Var2;
        String str6;
        Object value4;
        gf.m mVarA4;
        bg.a aVar = bg.a.f2840a;
        ?? r7 = this.f539b;
        try {
            try {
                if (r7 != 0) {
                    if (r7 == 1) {
                        File file2 = (File) this.f540c;
                        n5.y(obj);
                        file = file2;
                        objP = obj;
                    } else {
                        if (r7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str5 = (String) this.f541d;
                        File file3 = (File) this.f540c;
                        n5.y(obj);
                        r7 = file3;
                    }
                    h1Var2 = ((gf.u) this.f543f).f22773c;
                    str6 = (String) this.C;
                    do {
                        value4 = h1Var2.getValue();
                        mVarA4 = (gf.m) value4;
                        if (kotlin.jvm.internal.m.a(mVarA4.f22630a, str6)) {
                            mVarA4 = gf.m.a(mVarA4, null, null, 0, 0, 0, false, null, null, false, false, qf.c.b(new Object[]{str5}, R.string.lp_added, "%1$s added. It loads on the next server start."), null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105791);
                        }
                    } while (!h1Var2.i(value4, mVarA4));
                    r7.delete();
                    return vf.r.f34459a;
                }
                n5.y(obj);
                file = new File(((Context) this.f542e).getCacheDir(), "local-plugin-" + UUID.randomUUID() + ".part");
                try {
                    bh.e eVar = ug.p0.f33590a;
                    bh.d dVar = bh.d.f2868b;
                    f1 f1Var = new f1((Context) this.f542e, (Uri) this.D, (gf.u) this.f543f, (String) this.C, file, (ag.c) null, 7);
                    this.f540c = file;
                    this.f539b = 1;
                    objP = ug.e0.P(dVar, f1Var, this);
                    if (objP == aVar) {
                    }
                    return aVar;
                } catch (q5 e10) {
                    e = e10;
                    r7 = file;
                    try {
                        int iOrdinal = e.f4665a.ordinal();
                        Object obj3 = null;
                        if (iOrdinal == 0) {
                            str = "This file is too large for a plugin (over 100 MB).";
                            try {
                                Context context = qf.c.f30553c;
                                if (context != null) {
                                    try {
                                        objI = context.getString(R.string.lp_too_large);
                                    } catch (Throwable th2) {
                                        objI = n5.i(th2);
                                    }
                                    if (!(objI instanceof vf.h)) {
                                        obj3 = objI;
                                    }
                                    str2 = (String) obj3;
                                    if (str2 != null) {
                                        str = str2;
                                    }
                                }
                                str3 = str;
                                h1Var = ((gf.u) this.f543f).f22773c;
                                str4 = (String) this.C;
                                r7 = r7;
                                while (true) {
                                    value3 = h1Var.getValue();
                                    mVarA3 = (gf.m) value3;
                                    if (kotlin.jvm.internal.m.a(mVarA3.f22630a, str4)) {
                                        r36 = r7;
                                        obj2 = value3;
                                        mVarA3 = gf.m.a(mVarA3, null, null, 0, 0, 0, false, str3, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663);
                                        r37 = r36;
                                    } else {
                                        r37 = r7;
                                        obj2 = value3;
                                    }
                                    if (h1Var.i(obj2, mVarA3)) {
                                        break;
                                        break;
                                    }
                                    r7 = r37;
                                }
                                r37.delete();
                                return vf.r.f34459a;
                            } catch (Throwable th3) {
                                th = th3;
                                r36 = r7;
                                r7 = r36;
                                r7.delete();
                                throw th;
                            }
                        }
                        if (iOrdinal == 1) {
                            str = "This file is not a Paper plugin. Pick a .jar file made for Paper, Spigot or Bukkit servers.";
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI2 = context2.getString(R.string.lp_not_plugin);
                                } catch (Throwable th4) {
                                    objI2 = n5.i(th4);
                                }
                                if (!(objI2 instanceof vf.h)) {
                                    obj3 = objI2;
                                }
                                str2 = (String) obj3;
                                if (str2 != null) {
                                    str = str2;
                                }
                            }
                            str3 = str;
                            h1Var = ((gf.u) this.f543f).f22773c;
                            str4 = (String) this.C;
                            r7 = r7;
                            while (true) {
                                value3 = h1Var.getValue();
                                mVarA3 = (gf.m) value3;
                                if (kotlin.jvm.internal.m.a(mVarA3.f22630a, str4)) {
                                    r36 = r7;
                                    obj2 = value3;
                                    mVarA3 = gf.m.a(mVarA3, null, null, 0, 0, 0, false, str3, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663);
                                    r37 = r36;
                                } else {
                                    r37 = r7;
                                    obj2 = value3;
                                }
                                if (h1Var.i(obj2, mVarA3)) {
                                    break;
                                    break;
                                }
                                r7 = r37;
                            }
                            r37.delete();
                            return vf.r.f34459a;
                        }
                        if (iOrdinal != 2) {
                            throw new bb.m(false);
                        }
                        str = "McHost already manages a plugin with this file name. Remove that plugin first.";
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI3 = context3.getString(R.string.lp_managed);
                            } catch (Throwable th5) {
                                objI3 = n5.i(th5);
                            }
                            if (!(objI3 instanceof vf.h)) {
                                obj3 = objI3;
                            }
                            str2 = (String) obj3;
                            if (str2 != null) {
                                str = str2;
                            }
                        }
                        str3 = str;
                        try {
                            h1Var = ((gf.u) this.f543f).f22773c;
                            str4 = (String) this.C;
                            r7 = r7;
                            while (true) {
                                value3 = h1Var.getValue();
                                mVarA3 = (gf.m) value3;
                                if (kotlin.jvm.internal.m.a(mVarA3.f22630a, str4)) {
                                    r36 = r7;
                                    obj2 = value3;
                                    try {
                                        mVarA3 = gf.m.a(mVarA3, null, null, 0, 0, 0, false, str3, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663);
                                        r37 = r36;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        r7 = r36;
                                        r7.delete();
                                        throw th;
                                    }
                                } else {
                                    r37 = r7;
                                    obj2 = value3;
                                }
                                if (h1Var.i(obj2, mVarA3)) {
                                    break;
                                }
                                r7 = r37;
                            }
                            r37.delete();
                            return vf.r.f34459a;
                        } catch (Throwable th7) {
                            th = th7;
                            r36 = r7;
                            r7 = r36;
                            r7.delete();
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                    r7.delete();
                    throw th;
                } catch (CancellationException e11) {
                    e = e11;
                    xg.h1 h1Var3 = ((gf.u) this.f543f).f22773c;
                    String str7 = (String) this.C;
                    do {
                        value2 = h1Var3.getValue();
                        mVarA2 = (gf.m) value2;
                        if (kotlin.jvm.internal.m.a(mVarA2.f22630a, str7)) {
                            mVarA2 = gf.m.a(mVarA2, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105791);
                        }
                    } while (!h1Var3.i(value2, mVarA2));
                    throw e;
                } catch (Exception e12) {
                    e = e12;
                    r7 = file;
                    xg.h1 h1Var4 = ((gf.u) this.f543f).f22773c;
                    String str8 = (String) this.C;
                    do {
                        value = h1Var4.getValue();
                        mVarA = (gf.m) value;
                        if (kotlin.jvm.internal.m.a(mVarA.f22630a, str8)) {
                            mVarA = gf.m.a(mVarA, null, null, 0, 0, 0, false, gf.u.f(e), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663);
                        }
                    } while (!h1Var4.i(value, mVarA));
                } catch (Throwable th9) {
                    th = th9;
                    r7 = file;
                    r7.delete();
                    throw th;
                }
                String str9 = (String) objP;
                gf.u uVar = (gf.u) this.f543f;
                String str10 = (String) this.C;
                this.f540c = file;
                this.f541d = str9;
                this.f539b = 2;
                if (gf.u.b(uVar, str10, this) != aVar) {
                    str5 = str9;
                    r7 = file;
                    h1Var2 = ((gf.u) this.f543f).f22773c;
                    str6 = (String) this.C;
                    do {
                        value4 = h1Var2.getValue();
                        mVarA4 = (gf.m) value4;
                        if (kotlin.jvm.internal.m.a(mVarA4.f22630a, str6)) {
                            mVarA4 = gf.m.a(mVarA4, null, null, 0, 0, 0, false, null, null, false, false, qf.c.b(new Object[]{str5}, R.string.lp_added, "%1$s added. It loads on the next server start."), null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105791);
                        }
                    } while (!h1Var2.i(value4, mVarA4));
                    r7.delete();
                    return vf.r.f34459a;
                }
                return aVar;
            } catch (Throwable th10) {
                th = th10;
                r7.delete();
                throw th;
            }
        } catch (q5 e13) {
            e = e13;
        } catch (CancellationException e14) {
            e = e14;
        } catch (Exception e15) {
            e = e15;
        }
    }

    private final Object k(Object obj) {
        Object objI;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f539b;
        ag.c cVar = null;
        try {
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    bh.e eVar = ug.p0.f33590a;
                    bh.d dVar = bh.d.f2868b;
                    cf.o2 o2Var = new cf.o2((File) this.f542e, cVar, 3);
                    this.f539b = 1;
                    obj = ug.e0.P(dVar, o2Var, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                wk wkVar = (wk) obj;
                v0.u uVar = (v0.u) this.f540c;
                String name = ((File) this.f542e).getName();
                int i10 = wkVar.f5223a;
                uVar.put(name, qf.c.b(new Object[]{qf.c.c(R.plurals.n_files, i10, "%1$d files", new Integer(i10)), Formatter.formatFileSize((Context) this.f543f, wkVar.f5224b)}, R.string.wb_integrity_ok, "Integrity verified · %1$s · %2$s"));
                v0.u uVar2 = (v0.u) this.C;
                String name2 = ((File) this.f542e).getName();
                vk vkVar = wkVar.f5225c;
                uVar2.put(name2, Boolean.valueOf(kotlin.jvm.internal.m.a(vkVar != null ? vkVar.f5123a : null, (String) this.D)));
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                v0.u uVar3 = (v0.u) this.f540c;
                String name3 = ((File) this.f542e).getName();
                String str = "Not verified. This copy may be older, incomplete or damaged.";
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_c3e9be00e4);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    String str2 = (String) objI;
                    if (str2 != null) {
                        str = str2;
                    }
                }
                uVar3.put(name3, str);
            }
            ((l0.t0) this.f541d).setValue(null);
            return vf.r.f34459a;
        } catch (Throwable th3) {
            ((l0.t0) this.f541d).setValue(null);
            throw th3;
        }
    }

    private final Object l(Object obj) {
        Object objI;
        Object objI2;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f539b;
        ag.c cVar = null;
        try {
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    bh.e eVar = ug.p0.f33590a;
                    bh.d dVar = bh.d.f2868b;
                    s sVar = new s((Context) this.C, (Uri) this.D, (File) this.f543f, cVar, 19);
                    this.f539b = 1;
                    if (ug.e0.P(dVar, sVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                v0.u uVar = (v0.u) this.f540c;
                String name = ((File) this.f543f).getName();
                String str = "World exported. Keep this file private; it contains world and player data.";
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI2 = context.getString(R.string.t_5ee901d6a2);
                    } catch (Throwable th2) {
                        objI2 = n5.i(th2);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    String str2 = (String) objI2;
                    if (str2 != null) {
                        str = str2;
                    }
                }
                uVar.put(name, str);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                l0.t0 t0Var = (l0.t0) this.f541d;
                String str3 = "Export failed. Remove the incomplete destination file before retrying.";
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_e1f024616a);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    String str4 = (String) objI;
                    if (str4 != null) {
                        str3 = str4;
                    }
                }
                t0Var.setValue(str3);
            }
            ((l0.t0) this.f542e).setValue(null);
            return vf.r.f34459a;
        } catch (Throwable th4) {
            ((l0.t0) this.f542e).setValue(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x0050  */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0037 -> B:12:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0039
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object m(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.C
            wg.l r0 = (wg.l) r0
            bg.a r1 = bg.a.f2840a
            int r2 = r13.f539b
            r3 = 1
            if (r2 == 0) goto L21
            if (r2 != r3) goto L19
            java.lang.Object r2 = r13.f543f
            wg.c r2 = (wg.c) r2
            java.lang.Object r4 = r13.f540c
            ug.c0 r4 = (ug.c0) r4
            cf.n5.y(r14)
            goto L3a
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L21:
            cf.n5.y(r14)
            java.lang.Object r14 = r13.f540c
            ug.c0 r14 = (ug.c0) r14
            wg.c r2 = r0.iterator()
            r4 = r14
        L2d:
            r13.f540c = r4
            r13.f543f = r2
            r13.f539b = r3
            java.lang.Object r14 = r2.b(r13)
            if (r14 != r1) goto L3a
            return r1
        L3a:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L70
            java.lang.Object r14 = r2.c()
            java.lang.Object r5 = r0.b()
            java.lang.Object r5 = wg.o.a(r5)
            if (r5 != 0) goto L52
            r7 = r14
            goto L53
        L52:
            r7 = r5
        L53:
            gf.h2 r6 = new gf.h2
            java.lang.Object r14 = r13.D
            r8 = r14
            t.b r8 = (t.b) r8
            java.lang.Object r14 = r13.f541d
            r9 = r14
            l0.t0 r9 = (l0.t0) r9
            java.lang.Object r14 = r13.f542e
            r10 = r14
            l0.t0 r10 = (l0.t0) r10
            r11 = 0
            r12 = 10
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r14 = 3
            r5 = 0
            ug.e0.D(r4, r5, r5, r6, r14)
            goto L2d
        L70:
            vf.r r14 = vf.r.f34459a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: af.f1.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [bg.a, java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kg.c] */
    private final Object n(Object obj) {
        Mutex mutex;
        t.h0 h0Var;
        ?? r7;
        Throwable th2;
        t.h0 h0Var2;
        Mutex mutex2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        t.i0 i0Var = (t.i0) this.C;
        ?? r10 = bg.a.f2840a;
        int i4 = this.f539b;
        try {
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    ag.f fVar = ((ug.c0) this.f543f).getCoroutineContext().get(ug.h1.f33558a);
                    kotlin.jvm.internal.m.c(fVar);
                    t.h0 h0Var3 = new t.h0((ug.i1) fVar);
                    AtomicReference atomicReference3 = i0Var.f32394a;
                    loop2: while (true) {
                        t.h0 h0Var4 = (t.h0) atomicReference3.get();
                        if (h0Var4 != null && t.f.a(1, 1) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(h0Var4, h0Var3)) {
                                if (h0Var4 != null) {
                                    h0Var4.f32386a.cancel(new l0.n0("Mutation interrupted", 2));
                                }
                                mutex = i0Var.f32395b;
                                cg.i iVar = (cg.i) this.D;
                                this.f543f = h0Var3;
                                this.f541d = mutex;
                                this.f540c = iVar;
                                this.f542e = i0Var;
                                this.f539b = 1;
                                if (mutex.I(this) != r10) {
                                    h0Var = h0Var3;
                                    r7 = iVar;
                                    break loop2;
                                }
                                return r10;
                            }
                        } while (atomicReference3.get() == h0Var4);
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i0Var = (t.i0) this.f540c;
                        mutex2 = (Mutex) this.f541d;
                        h0Var2 = (t.h0) this.f543f;
                        try {
                            n5.y(obj);
                            atomicReference2 = i0Var.f32394a;
                            while (!atomicReference2.compareAndSet(h0Var2, null) && atomicReference2.get() == h0Var2) {
                            }
                            mutex2.Q(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            atomicReference = i0Var.f32394a;
                            while (!atomicReference.compareAndSet(h0Var2, null) && atomicReference.get() == h0Var2) {
                            }
                            throw th2;
                        }
                    }
                    i0Var = (t.i0) this.f542e;
                    kg.c cVar = (kg.c) this.f540c;
                    Mutex mutex3 = (Mutex) this.f541d;
                    h0Var = (t.h0) this.f543f;
                    n5.y(obj);
                    mutex = mutex3;
                    r7 = cVar;
                }
                this.f543f = h0Var;
                this.f541d = mutex;
                this.f540c = i0Var;
                this.f542e = null;
                this.f539b = 2;
                Object objInvoke = r7.invoke(this);
                if (objInvoke != r10) {
                    mutex2 = mutex;
                    obj = objInvoke;
                    h0Var2 = h0Var;
                    atomicReference2 = i0Var.f32394a;
                    while (!atomicReference2.compareAndSet(h0Var2, null)) {
                    }
                    mutex2.Q(null);
                    return obj;
                }
                return r10;
            } catch (Throwable th4) {
                th2 = th4;
                h0Var2 = h0Var;
                atomicReference = i0Var.f32394a;
                while (!atomicReference.compareAndSet(h0Var2, null)) {
                }
                throw th2;
            }
        } catch (Throwable th5) {
            r10.Q(null);
            throw th5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r3v14, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    private final Object o(Object obj) throws Throwable {
        Throwable th2;
        ?? r7;
        t1.q2 q2Var = (t1.q2) this.C;
        androidx.lifecycle.v vVar = (androidx.lifecycle.v) this.f543f;
        bg.a aVar = bg.a.f2840a;
        ?? D = this.f539b;
        vf.r rVar = vf.r.f34459a;
        ag.c cVar = null;
        try {
            if (D == 0) {
                n5.y(obj);
                ug.c0 c0Var = (ug.c0) this.f540c;
                try {
                    t1.o1 o1Var = (t1.o1) ((kotlin.jvm.internal.c0) this.f541d).f26126a;
                    if (o1Var != null) {
                        xg.f1 f1VarA = t1.s2.a(((View) this.D).getContext().getApplicationContext());
                        o1Var.f32631a.i(((Number) f1VarA.getValue()).floatValue());
                        D = ug.e0.D(c0Var, null, null, new qf.q0(f1VarA, o1Var, cVar, 4), 3);
                    } else {
                        D = 0;
                    }
                    l0.m1 m1Var = (l0.m1) this.f542e;
                    this.f540c = D;
                    this.f539b = 1;
                    Object objP = ug.e0.P(m1Var.f26341a, new u1(m1Var, new l0.l1(m1Var, null), l0.p.G(getContext()), cVar, 16), this);
                    if (objP != aVar) {
                        objP = rVar;
                    }
                    if (objP != aVar) {
                        objP = rVar;
                    }
                    if (objP == aVar) {
                        return aVar;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    r7 = 0;
                    if (r7 != 0) {
                        r7.cancel(null);
                    }
                    vVar.getLifecycle().c(q2Var);
                    throw th2;
                }
            } else {
                if (D != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                D = (ug.i1) this.f540c;
                n5.y(obj);
            }
            if (D != 0) {
                D.cancel(null);
            }
            vVar.getLifecycle().c(q2Var);
            return rVar;
        } catch (Throwable th4) {
            th2 = th4;
            r7 = D;
        }
    }

    /* JADX WARN: Type inference failed for: r3v28, types: [cg.i, kg.c] */
    /* JADX WARN: Type inference failed for: r4v3, types: [cg.i, kg.e] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f538a) {
            case 0:
                f1 f1Var = new f1((l0.t0) this.f541d, (l0.t0) this.f542e, (p3) this.D, (l0.t0) this.f543f, (l0.t0) this.C, cVar);
                f1Var.f540c = obj;
                return f1Var;
            case 1:
                return new f1((androidx.lifecycle.p) this.f542e, (androidx.lifecycle.o) this.f543f, (ug.c0) this.C, (kg.e) this.D, cVar);
            case 2:
                return new f1((File) this.f540c, (File) this.f541d, (kotlin.jvm.internal.c0) this.f542e, (String) this.f543f, (h7) this.C, (xe.g) this.D, cVar, 2);
            case 3:
                return new f1((wa) this.f540c, (String) this.f541d, (File) this.f542e, (List) this.f543f, (List) this.C, (Map) this.D, cVar, 3);
            case 4:
                return new f1((zk) this.C, (bl) this.D, cVar, 4);
            case 5:
                f1 f1Var2 = new f1((r5.u) this.f543f, (h1.g) this.C, (a6.r) this.D, cVar);
                f1Var2.f540c = obj;
                return f1Var2;
            case 6:
                f1 f1Var3 = new f1((Context) this.f541d, (String) this.f542e, (df.n0) this.f543f, (File) this.C, (kg.a) this.D, cVar, 6);
                f1Var3.f540c = obj;
                return f1Var3;
            case 7:
                f1 f1Var4 = new f1((Context) this.f541d, (Uri) this.f542e, (gf.u) this.f543f, (String) this.C, (File) this.D, cVar, 7);
                f1Var4.f540c = obj;
                return f1Var4;
            case 8:
                return new f1((Context) this.f542e, (gf.u) this.f543f, (String) this.C, (Uri) this.D, cVar);
            case 9:
                f1 f1Var5 = new f1((gf.l2) this.f541d, (String) this.f542e, (xe.g) this.f543f, (kg.c) this.C, (String) this.D, cVar, 9);
                f1Var5.f540c = obj;
                return f1Var5;
            case 10:
                return new f1((String) this.f540c, (Context) this.D, (l0.t0) this.f542e, (l0.t0) this.f543f, (l0.t0) this.C, cVar);
            case 11:
                return new f1((v0.u) this.f540c, (File) this.f542e, (Context) this.f543f, (v0.u) this.C, (String) this.D, (l0.t0) this.f541d, cVar);
            case 12:
                return new f1((v0.u) this.f540c, (File) this.f543f, (Context) this.C, (Uri) this.D, (l0.t0) this.f541d, (l0.t0) this.f542e, cVar);
            case 13:
                f1 f1Var6 = new f1((wg.l) this.C, (t.b) this.D, (l0.t0) this.f541d, (l0.t0) this.f542e, cVar);
                f1Var6.f540c = obj;
                return f1Var6;
            case 14:
                f1 f1Var7 = new f1((t.i0) this.C, (cg.i) this.D, cVar);
                f1Var7.f543f = obj;
                return f1Var7;
            case 15:
                f1 f1Var8 = new f1((kotlin.jvm.internal.c0) this.f541d, (l0.m1) this.f542e, (androidx.lifecycle.v) this.f543f, (t1.q2) this.C, (View) this.D, cVar, 15);
                f1Var8.f540c = obj;
                return f1Var8;
            default:
                f1 f1Var9 = new f1((List) this.C, (ArrayList) this.D, cVar, 16);
                f1Var9.f543f = obj;
                return f1Var9;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f538a) {
            case 0:
                return ((f1) create((n1.a0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 3:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 6:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 8:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 9:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 10:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 11:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 12:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 13:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 14:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 15:
                return ((f1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((f1) create(obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:271:0x0546  */
    /* JADX WARN: Code duplicated, block: B:277:0x0573  */
    /* JADX WARN: Code duplicated, block: B:280:0x0597  */
    /* JADX WARN: Code duplicated, block: B:323:0x0646  */
    /* JADX WARN: Code duplicated, block: B:394:0x0845  */
    /* JADX WARN: Code duplicated, block: B:395:0x0847  */
    /* JADX WARN: Code duplicated, block: B:398:0x0850  */
    /* JADX WARN: Code duplicated, block: B:401:0x085a  */
    /* JADX WARN: Code duplicated, block: B:478:0x0553 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x0540 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:483:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v1, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r2v41, types: [int] */
    /* JADX WARN: Type inference failed for: r2v42, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r2v46, types: [ug.i1] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x007d -> B:13:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0095 -> B:13:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:279:0x0595 -> B:281:0x0599). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r51) {
        /*
            Method dump skipped, instruction units count: 2296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: af.f1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f1(androidx.lifecycle.p pVar, androidx.lifecycle.o oVar, ug.c0 c0Var, kg.e eVar, ag.c cVar) {
        super(2, cVar);
        this.f538a = 1;
        this.f542e = pVar;
        this.f543f = oVar;
        this.C = c0Var;
        this.D = (cg.i) eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1(Object obj, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f538a = i4;
        this.C = obj;
        this.D = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1(Object obj, Object obj2, Serializable serializable, Object obj3, Object obj4, Object obj5, ag.c cVar, int i4) {
        super(2, cVar);
        this.f538a = i4;
        this.f540c = obj;
        this.f541d = obj2;
        this.f542e = serializable;
        this.f543f = obj3;
        this.C = obj4;
        this.D = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ag.c cVar, int i4) {
        super(2, cVar);
        this.f538a = i4;
        this.f541d = obj;
        this.f542e = obj2;
        this.f543f = obj3;
        this.C = obj4;
        this.D = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(String str, Context context, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, ag.c cVar) {
        super(2, cVar);
        this.f538a = 10;
        this.f540c = str;
        this.D = context;
        this.f542e = t0Var;
        this.f543f = t0Var2;
        this.C = t0Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(l0.t0 t0Var, l0.t0 t0Var2, p3 p3Var, l0.t0 t0Var3, l0.t0 t0Var4, ag.c cVar) {
        super(2, cVar);
        this.f538a = 0;
        this.f541d = t0Var;
        this.f542e = t0Var2;
        this.D = p3Var;
        this.f543f = t0Var3;
        this.C = t0Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(r5.u uVar, h1.g gVar, a6.r rVar, ag.c cVar) {
        super(2, cVar);
        this.f538a = 5;
        this.f543f = uVar;
        this.C = gVar;
        this.D = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f1(t.i0 i0Var, kg.c cVar, ag.c cVar2) {
        super(2, cVar2);
        this.f538a = 14;
        this.C = i0Var;
        this.D = (cg.i) cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(v0.u uVar, File file, Context context, Uri uri, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f538a = 12;
        this.f540c = uVar;
        this.f543f = file;
        this.C = context;
        this.D = uri;
        this.f541d = t0Var;
        this.f542e = t0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(v0.u uVar, File file, Context context, v0.u uVar2, String str, l0.t0 t0Var, ag.c cVar) {
        super(2, cVar);
        this.f538a = 11;
        this.f540c = uVar;
        this.f542e = file;
        this.f543f = context;
        this.C = uVar2;
        this.D = str;
        this.f541d = t0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(wg.l lVar, t.b bVar, l0.t0 t0Var, l0.t0 t0Var2, ag.c cVar) {
        super(2, cVar);
        this.f538a = 13;
        this.C = lVar;
        this.D = bVar;
        this.f541d = t0Var;
        this.f542e = t0Var2;
    }
}
