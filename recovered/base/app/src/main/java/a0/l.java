package a0;

import android.content.Context;
import android.net.Uri;
import cf.f2;
import cf.f6;
import cf.fe;
import cf.hj;
import cf.n5;
import cf.th;
import g2.w;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import l0.t0;
import l0.x0;
import lf.u2;
import q1.r;
import t1.a2;
import t1.d1;
import ug.c0;
import ug.e0;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f34f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l(n nVar, r rVar, kg.a aVar, m mVar, ag.c cVar) {
        super(2, cVar);
        this.f29a = 0;
        this.f31c = nVar;
        this.f32d = rVar;
        this.f33e = (kotlin.jvm.internal.n) aVar;
        this.f34f = mVar;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f29a) {
            case 0:
                l lVar = new l((n) this.f31c, (r) this.f32d, (kotlin.jvm.internal.n) this.f33e, (m) this.f34f, cVar);
                lVar.f30b = obj;
                return lVar;
            case 1:
                l lVar2 = new l((List) this.f31c, (Context) this.f32d, (File) this.f33e, (List) this.f34f, cVar, 1);
                lVar2.f30b = obj;
                return lVar2;
            case 2:
                l lVar3 = new l((xe.i) this.f31c, (File) this.f32d, (t0) this.f33e, (t0) this.f34f, cVar, 2);
                lVar3.f30b = obj;
                return lVar3;
            default:
                return new l((a2) this.f30b, (t0) this.f31c, (x0) this.f32d, (t0) this.f33e, (t0) this.f34f, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f29a) {
            case 0:
                return ((l) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((l) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 2:
                l lVar = (l) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                lVar.invokeSuspend(rVar);
                return rVar;
            default:
                l lVar2 = (l) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                lVar2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0186  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r6v1, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r8v0, types: [ag.c] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ?? r15;
        File file;
        ?? r16;
        Object objI;
        Boolean bool;
        boolean z2;
        Object obj2;
        boolean zBooleanValue;
        Throwable th2;
        Object objI2;
        Object objI3;
        int i4 = this.f29a;
        int i10 = 0;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.f34f;
        Object obj4 = this.f33e;
        Object obj5 = this.f32d;
        ?? r10 = 0;
        vf.g gVar = null;
        Object obj6 = this.f31c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                c0 c0Var = (c0) this.f30b;
                n nVar = (n) obj6;
                e0.D(c0Var, null, null, new j(nVar, (r) obj5, (kg.a) obj4, (ag.c) null), 3);
                return e0.D(c0Var, null, null, new k(nVar, (m) obj3, r10, i10), 3);
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                List<Uri> listI0 = wf.m.I0((List) obj6, 40);
                Context context = (Context) obj5;
                File file2 = (File) obj4;
                List list = (List) obj3;
                if (!listI0.isEmpty()) {
                    int i11 = 0;
                    for (Uri uri : listI0) {
                        File file3 = new File(context.getCacheDir(), "cf-manual-" + UUID.randomUUID() + ".part");
                        try {
                            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                            if (inputStreamOpenInputStream == null) {
                                throw new IllegalStateException("unreadable");
                            }
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                try {
                                    byte[] bArr = new byte[65536];
                                    long j = 0;
                                    r10 = r10;
                                    while (true) {
                                        int i12 = inputStreamOpenInputStream.read(bArr);
                                        if (i12 >= 0) {
                                            ?? r17 = r10;
                                            File file4 = file3;
                                            j += (long) i12;
                                            if (j > 268435456) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            try {
                                                fileOutputStream.write(bArr, 0, i12);
                                                file3 = file4;
                                                r10 = r17;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                file = file4;
                                                r15 = r17;
                                            }
                                            th = th3;
                                            file = file4;
                                            r15 = r17;
                                            Throwable th4 = th;
                                            try {
                                                throw th4;
                                            } catch (Throwable th5) {
                                                try {
                                                    v6.a.e(fileOutputStream, th4);
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    th2 = th;
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th7) {
                                                        v6.a.e(inputStreamOpenInputStream, th2);
                                                        throw th7;
                                                    }
                                                }
                                            }
                                        }
                                        r15 = r10;
                                        File file5 = file3;
                                        try {
                                            fileOutputStream.close();
                                            try {
                                                inputStreamOpenInputStream.close();
                                                file = file5;
                                                try {
                                                    objI = Boolean.valueOf(f2.a(file2, file, list) != null);
                                                    r16 = r15;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    objI = n5.i(th);
                                                    r16 = r15;
                                                    bool = Boolean.FALSE;
                                                    z2 = objI instanceof vf.h;
                                                    obj2 = objI;
                                                    if (z2) {
                                                        obj2 = bool;
                                                    }
                                                    zBooleanValue = ((Boolean) obj2).booleanValue();
                                                    file.delete();
                                                    if (zBooleanValue) {
                                                    }
                                                    r10 = r16;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                file = file5;
                                                objI = n5.i(th);
                                                r16 = r15;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            file = file5;
                                            th2 = th;
                                            throw th2;
                                        }
                                    }
                                    bool = Boolean.FALSE;
                                    z2 = objI instanceof vf.h;
                                    obj2 = objI;
                                    if (z2) {
                                        obj2 = bool;
                                    }
                                    zBooleanValue = ((Boolean) obj2).booleanValue();
                                    file.delete();
                                    if (zBooleanValue && (i11 = i11 + 1) < 0) {
                                        th.M();
                                        throw r16;
                                    }
                                    r10 = r16;
                                } catch (Throwable th11) {
                                    th = th11;
                                    r15 = r10;
                                    file = file3;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                r15 = r10;
                                file = file3;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            r15 = r10;
                            file = file3;
                        }
                    }
                    i10 = i11;
                }
                return new Integer(i10);
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                t0 t0Var = (t0) obj4;
                File file6 = (File) obj5;
                try {
                    List listC = new fe(file6).c();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : listC) {
                        if (!((f6) obj7).f3674f) {
                            arrayList.add(obj7);
                        }
                    }
                    objI2 = wf.m.J0(3, arrayList);
                    break;
                } catch (Throwable th14) {
                    objI2 = n5.i(th14);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = t.f35060a;
                }
                t0Var.setValue((List) objI2);
                t0 t0Var2 = (t0) obj3;
                xe.i iVar = (xe.i) obj6;
                if (iVar == xe.i.f35983d || iVar == xe.i.f35980a) {
                    try {
                        objI3 = hj.t(file6);
                    } catch (Throwable th15) {
                        objI3 = n5.i(th15);
                    }
                    gVar = (vf.g) (objI3 instanceof vf.h ? null : objI3);
                    break;
                }
                t0Var2.setValue(gVar);
                return rVar;
            default:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                u0.m mVar = u2.f27580a;
                ((t0) obj6).setValue(null);
                a2 a2Var = (a2) this.f30b;
                if (a2Var != null) {
                    ((d1) a2Var).f32551a.f21875a.a(w.f21880d);
                }
                u2.Q((x0) obj5, (t0) obj4, (t0) obj3, "step", "none");
                return rVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, Object obj2, Object obj3, Object obj4, ag.c cVar, int i4) {
        super(2, cVar);
        this.f29a = i4;
        this.f31c = obj;
        this.f32d = obj2;
        this.f33e = obj3;
        this.f34f = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(a2 a2Var, t0 t0Var, x0 x0Var, t0 t0Var2, t0 t0Var3, ag.c cVar) {
        super(2, cVar);
        this.f29a = 3;
        this.f30b = a2Var;
        this.f31c = t0Var;
        this.f32d = x0Var;
        this.f33e = t0Var2;
        this.f34f = t0Var3;
    }
}
