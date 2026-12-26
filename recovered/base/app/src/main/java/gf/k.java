package gf;

import android.content.Context;
import cf.dc;
import cf.h9;
import cf.lf;
import cf.m6;
import cf.n5;
import cf.v8;
import com.fatfrog.mchost.R;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends cg.i implements kg.e {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ z D;
    public final /* synthetic */ String E;
    public final /* synthetic */ int F;
    public final /* synthetic */ xe.g G;
    public final /* synthetic */ List H;
    public final /* synthetic */ boolean I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v8 f22516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f22517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f22519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dc f22520f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, dc dcVar, boolean z2, z zVar, String str, int i4, xe.g gVar, List list, boolean z8, ag.c cVar) {
        super(2, cVar);
        this.f22519e = lVar;
        this.f22520f = dcVar;
        this.C = z2;
        this.D = zVar;
        this.E = str;
        this.F = i4;
        this.G = gVar;
        this.H = list;
        this.I = z8;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new k(this.f22519e, this.f22520f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01c4 A[Catch: all -> 0x0190, TRY_LEAVE, TryCatch #21 {all -> 0x0190, blocks: (B:90:0x015e, B:116:0x01b3, B:118:0x01c4, B:125:0x01d7, B:128:0x01dc, B:124:0x01d3, B:131:0x01e1, B:121:0x01cd), top: B:143:0x000b, inners: #22 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:127:0x01db  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x0216 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x0158  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [gf.z] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2, types: [cf.v8] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [cf.v8] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [cf.v8] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v27, types: [cf.v8] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [cf.v8] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String message;
        Context context;
        Object objI;
        boolean z2;
        Object obj2;
        File file;
        Object objE;
        int i4;
        Object objI2;
        lf lfVar;
        int i10;
        ?? r7;
        Object objO;
        int i11;
        Object value;
        bg.a aVar = bg.a.f2840a;
        int i12 = this.f22518d;
        ?? r10 = 3;
        int i13 = 1;
        ?? r11 = 0;
        ?? r12 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        try {
            try {
                try {
                    if (i12 == 0) {
                        n5.y(obj);
                        try {
                            m6 m6VarA = this.f22519e.f22538e.a(this.f22520f.f3520a.f4717a);
                            l lVar = this.f22519e;
                            file = lVar.f22537d;
                            if (file == null || !(m6VarA instanceof cf.v2)) {
                                file = null;
                            }
                            if (m6VarA instanceof h9) {
                                dc dcVar = this.f22520f;
                                boolean z8 = this.C;
                                this.f22516b = null;
                                this.f22517c = file;
                                this.f22515a = 0;
                                this.f22518d = 1;
                                objI2 = ((h9) m6VarA).i(dcVar, z8, "configscreens-modmenu", this);
                                if (objI2 != aVar) {
                                    i4 = 0;
                                    lfVar = (lf) objI2;
                                }
                            } else if (file != null) {
                                cf.v2 v2Var = lVar.f22535b;
                                dc dcVar2 = this.f22520f;
                                this.f22516b = null;
                                this.f22517c = file;
                                this.f22515a = 0;
                                this.f22518d = 2;
                                objE = v2Var.i(dcVar2, file, this);
                                if (objE != aVar) {
                                    i4 = 0;
                                    lfVar = (lf) objE;
                                }
                            } else {
                                dc dcVar3 = this.f22520f;
                                this.f22516b = null;
                                this.f22517c = file;
                                this.f22515a = 0;
                                this.f22518d = 3;
                                objE = m6VarA.e(dcVar3, this);
                                if (objE != aVar) {
                                    i4 = 0;
                                    lfVar = (lf) objE;
                                }
                            }
                            return aVar;
                        } catch (CancellationException e10) {
                            e = e10;
                            i13 = 0;
                            throw e;
                        } catch (Exception e11) {
                            e = e11;
                            i13 = 0;
                            r10 = 0;
                            xg.h1 h1Var = this.f22519e.f22540g;
                            j jVar = (j) h1Var.getValue();
                            message = e.getMessage();
                            if (message == null) {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI = context.getString(R.string.t_0528a9d10c);
                                    z2 = objI instanceof vf.h;
                                    obj2 = objI;
                                    if (z2) {
                                        obj2 = null;
                                    }
                                    message = (String) obj2;
                                    if (message == null) {
                                        message = "Cannot start installation.";
                                    }
                                } else {
                                    message = "Cannot start installation.";
                                }
                            }
                            j jVarA = j.a(jVar, null, null, null, false, message, false, 0, null, null, null, false, null, null, false, null, 64495);
                            h1Var.getClass();
                            h1Var.k(null, jVarA);
                            if (i13 == 0) {
                                r10.close();
                            }
                            return vf.r.f34459a;
                        } catch (Throwable th2) {
                            th = th2;
                            i13 = 0;
                        }
                    } else if (i12 != 1) {
                        if (i12 == 2) {
                            i4 = this.f22515a;
                            File file2 = this.f22517c;
                            n5.y(obj);
                            file = file2;
                            objE = obj;
                        } else {
                            if (i12 != 3) {
                                if (i12 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i11 = this.f22515a;
                                r10 = this.f22516b;
                                try {
                                    n5.y(obj);
                                    objO = obj;
                                    r10 = r10;
                                    String str = (String) objO;
                                    try {
                                        xg.h1 h1Var2 = this.f22519e.f22540g;
                                        j jVarA2 = j.a((j) h1Var2.getValue(), null, null, null, false, null, false, 0, null, null, null, false, str, null, false, null, 62463);
                                        h1Var2.getClass();
                                        h1Var2.k(null, jVarA2);
                                    } catch (CancellationException e12) {
                                        e = e12;
                                        r11 = r10;
                                        try {
                                            throw e;
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        xg.h1 h1Var3 = this.f22519e.f22540g;
                                        j jVar2 = (j) h1Var3.getValue();
                                        message = e.getMessage();
                                        if (message == null) {
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                try {
                                                    objI = context.getString(R.string.t_0528a9d10c);
                                                } catch (Throwable th4) {
                                                    objI = n5.i(th4);
                                                }
                                                z2 = objI instanceof vf.h;
                                                obj2 = objI;
                                                if (z2) {
                                                    obj2 = null;
                                                }
                                                message = (String) obj2;
                                                if (message == null) {
                                                    message = "Cannot start installation.";
                                                }
                                            } else {
                                                message = "Cannot start installation.";
                                            }
                                        }
                                        j jVarA3 = j.a(jVar2, null, null, null, false, message, false, 0, null, null, null, false, null, null, false, null, 64495);
                                        h1Var3.getClass();
                                        h1Var3.k(null, jVarA3);
                                        if (i13 == 0 && r10 != 0) {
                                            r10.close();
                                        }
                                    }
                                } catch (CancellationException e14) {
                                    e = e14;
                                    i13 = i11;
                                    r11 = r10;
                                    throw e;
                                } catch (Exception e15) {
                                    e = e15;
                                    i13 = i11;
                                    xg.h1 h1Var4 = this.f22519e.f22540g;
                                    j jVar3 = (j) h1Var4.getValue();
                                    message = e.getMessage();
                                    if (message == null) {
                                        context = qf.c.f30553c;
                                        if (context != null) {
                                            objI = context.getString(R.string.t_0528a9d10c);
                                            z2 = objI instanceof vf.h;
                                            obj2 = objI;
                                            if (z2) {
                                                obj2 = null;
                                            }
                                            message = (String) obj2;
                                            if (message == null) {
                                                message = "Cannot start installation.";
                                            }
                                        } else {
                                            message = "Cannot start installation.";
                                        }
                                    }
                                    j jVarA4 = j.a(jVar3, null, null, null, false, message, false, 0, null, null, null, false, null, null, false, null, 64495);
                                    h1Var4.getClass();
                                    h1Var4.k(null, jVarA4);
                                    if (i13 == 0) {
                                        r10.close();
                                    }
                                    return vf.r.f34459a;
                                } catch (Throwable th5) {
                                    th = th5;
                                    i13 = i11;
                                    r11 = r10;
                                    if (i13 == 0) {
                                        r11.close();
                                    }
                                    throw th;
                                }
                                return vf.r.f34459a;
                            }
                            i4 = this.f22515a;
                            File file3 = this.f22517c;
                            n5.y(obj);
                            file = file3;
                            objE = obj;
                        }
                        lfVar = (lf) objE;
                    } else {
                        i4 = this.f22515a;
                        File file4 = this.f22517c;
                        n5.y(obj);
                        file = file4;
                        objI2 = obj;
                        lfVar = (lf) objI2;
                    }
                    r10 = lfVar.f4263b;
                    if (file == null) {
                        ?? r13 = this.D;
                        String str2 = this.E;
                        int i14 = this.F;
                        xe.g gVar = this.G;
                        List list = this.H;
                        boolean z10 = this.I;
                        this.f22516b = r10;
                        this.f22517c = null;
                        this.f22515a = i10;
                        this.f22518d = 4;
                        r7 = r10;
                        objO = r13.o(r7, str2, i14, gVar, list, z10, this);
                        if (objO != aVar) {
                            r10 = r7;
                            i11 = i10;
                            String str3 = (String) objO;
                            xg.h1 h1Var5 = this.f22519e.f22540g;
                            j jVarA5 = j.a((j) h1Var5.getValue(), null, null, null, false, null, false, 0, null, null, null, false, str3, null, false, null, 62463);
                            h1Var5.getClass();
                            h1Var5.k(null, jVarA5);
                            return vf.r.f34459a;
                        }
                        return aVar;
                    }
                    try {
                        l lVar2 = this.f22519e;
                        lVar2.f22537d = null;
                        xg.h1 h1Var6 = lVar2.f22540g;
                        do {
                            value = h1Var6.getValue();
                        } while (!h1Var6.i(value, j.a((j) value, null, null, null, false, null, false, 0, null, null, null, false, null, null, false, null, 57343)));
                        try {
                            ?? r14 = this.D;
                            String str4 = this.E;
                            int i15 = this.F;
                            xe.g gVar2 = this.G;
                            List list2 = this.H;
                            boolean z11 = this.I;
                            this.f22516b = r10;
                            this.f22517c = null;
                            this.f22515a = i10;
                            this.f22518d = 4;
                            r7 = r10;
                            try {
                                objO = r14.o(r7, str4, i15, gVar2, list2, z11, this);
                                if (objO != aVar) {
                                    r10 = r7;
                                    i11 = i10;
                                    String str5 = (String) objO;
                                    xg.h1 h1Var7 = this.f22519e.f22540g;
                                    j jVarA6 = j.a((j) h1Var7.getValue(), null, null, null, false, null, false, 0, null, null, null, false, str5, null, false, null, 62463);
                                    h1Var7.getClass();
                                    h1Var7.k(null, jVarA6);
                                    return vf.r.f34459a;
                                }
                                return aVar;
                            } catch (CancellationException e16) {
                                e = e16;
                                r12 = r7;
                                i13 = i10;
                                r11 = r12;
                                throw e;
                            } catch (Exception e17) {
                                e = e17;
                                r10 = r7;
                                i13 = i10;
                                xg.h1 h1Var8 = this.f22519e.f22540g;
                                j jVar4 = (j) h1Var8.getValue();
                                message = e.getMessage();
                                if (message == null) {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        objI = context.getString(R.string.t_0528a9d10c);
                                        z2 = objI instanceof vf.h;
                                        obj2 = objI;
                                        if (z2) {
                                            obj2 = null;
                                        }
                                        message = (String) obj2;
                                        if (message == null) {
                                            message = "Cannot start installation.";
                                        }
                                    } else {
                                        message = "Cannot start installation.";
                                    }
                                }
                                j jVarA7 = j.a(jVar4, null, null, null, false, message, false, 0, null, null, null, false, null, null, false, null, 64495);
                                h1Var8.getClass();
                                h1Var8.k(null, jVarA7);
                                if (i13 == 0) {
                                    r10.close();
                                }
                                return vf.r.f34459a;
                            } catch (Throwable th6) {
                                th = th6;
                                r11 = r7;
                                i13 = i10;
                                if (i13 == 0) {
                                    r11.close();
                                }
                                throw th;
                            }
                        } catch (CancellationException e18) {
                            e = e18;
                            r7 = r10;
                        } catch (Exception e19) {
                            e = e19;
                        } catch (Throwable th7) {
                            th = th7;
                            r7 = r10;
                        }
                    } catch (CancellationException e20) {
                        e = e20;
                        r12 = r10;
                        i13 = i10;
                        r11 = r12;
                        throw e;
                    } catch (Exception e21) {
                        e = e21;
                        i13 = i10;
                        xg.h1 h1Var9 = this.f22519e.f22540g;
                        j jVar5 = (j) h1Var9.getValue();
                        message = e.getMessage();
                        if (message == null) {
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI = context.getString(R.string.t_0528a9d10c);
                                z2 = objI instanceof vf.h;
                                obj2 = objI;
                                if (z2) {
                                    obj2 = null;
                                }
                                message = (String) obj2;
                                if (message == null) {
                                    message = "Cannot start installation.";
                                }
                            } else {
                                message = "Cannot start installation.";
                            }
                        }
                        j jVarA8 = j.a(jVar5, null, null, null, false, message, false, 0, null, null, null, false, null, null, false, null, 64495);
                        h1Var9.getClass();
                        h1Var9.k(null, jVarA8);
                        if (i13 == 0) {
                            r10.close();
                        }
                        return vf.r.f34459a;
                    } catch (Throwable th8) {
                        th = th8;
                        r11 = r10;
                        i13 = i10;
                        if (i13 == 0) {
                            r11.close();
                        }
                        throw th;
                    }
                } catch (CancellationException e22) {
                    e = e22;
                } catch (Exception e23) {
                    e = e23;
                    r10 = 0;
                } catch (Throwable th9) {
                    th = th9;
                }
                i10 = i4;
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (CancellationException e24) {
            e = e24;
            i13 = 3;
        } catch (Exception e25) {
            e = e25;
            i13 = 3;
        } catch (Throwable th11) {
            th = th11;
            i13 = 3;
        }
        if (i13 == 0 && r11 != 0) {
            r11.close();
        }
        throw th;
    }
}
