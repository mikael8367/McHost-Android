package gf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f22675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f22677e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(u uVar, String str, long j, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22673a = i4;
        this.f22675c = uVar;
        this.f22676d = str;
        this.f22677e = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22673a) {
            case 0:
                return new o(this.f22675c, this.f22676d, this.f22677e, cVar, 0);
            default:
                return new o(this.f22675c, this.f22676d, this.f22677e, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22673a) {
            case 0:
                break;
        }
        return ((o) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0269 A[Catch: Exception -> 0x0209, d2 -> 0x020c, CancellationException -> 0x020f, TryCatch #6 {d2 -> 0x020c, CancellationException -> 0x020f, Exception -> 0x0209, blocks: (B:82:0x0205, B:101:0x0254, B:102:0x025a, B:104:0x0269, B:105:0x0297, B:92:0x021b, B:98:0x023d, B:95:0x0222), top: B:152:0x01ff }] */
    /* JADX WARN: Code duplicated, block: B:140:0x037f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x0017, Exception -> 0x001a, CancellationException -> 0x001d, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x001d, Exception -> 0x001a, blocks: (B:8:0x0013, B:27:0x0061, B:28:0x0067, B:30:0x0076, B:37:0x0089, B:40:0x008e, B:45:0x0098, B:36:0x0085, B:46:0x00c4, B:18:0x0028, B:24:0x004a, B:21:0x002f), top: B:148:0x000d, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object value;
        m mVarA;
        Object value2;
        m mVarA2;
        String str;
        Object objI;
        Object value3;
        m mVarA3;
        xg.h1 h1Var;
        String str2;
        Object value4;
        m mVarA4;
        Object value5;
        m mVarA5;
        Object value6;
        m mVarA6;
        Object value7;
        m mVarA7;
        xg.h1 h1Var2;
        String str3;
        Object value8;
        m mVarA8;
        xg.h1 h1Var3;
        String str4;
        Object value9;
        m mVarA9;
        Context context;
        String str5;
        Object objI2;
        String str6;
        switch (this.f22673a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22674b;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            n5.y(obj);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            n5.y(obj);
                        }
                        h1Var = this.f22675c.f22773c;
                        str2 = this.f22676d;
                        do {
                            value4 = h1Var.getValue();
                            mVarA4 = (m) value4;
                            if (kotlin.jvm.internal.m.a(mVarA4.f22630a, str2)) {
                                mVarA4 = m.a(mVarA4, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67099647);
                            }
                        } while (!h1Var.i(value4, mVarA4));
                        return vf.r.f34459a;
                    }
                    n5.y(obj);
                    u uVar = this.f22675c;
                    cf.g3 g3Var = uVar.f22772b;
                    String str7 = this.f22676d;
                    long j = this.f22677e;
                    n nVar = new n(uVar, str7, 0);
                    this.f22674b = 1;
                    if (g3Var.b(str7, j, nVar, this) == aVar) {
                        return aVar;
                    }
                    this.f22675c.f22771a.A(20000L, this.f22676d);
                    u uVar2 = this.f22675c;
                    String str8 = this.f22676d;
                    this.f22674b = 2;
                    if (u.b(uVar2, str8, this) == aVar) {
                        return aVar;
                    }
                    h1Var = this.f22675c.f22773c;
                    str2 = this.f22676d;
                    do {
                        value4 = h1Var.getValue();
                        mVarA4 = (m) value4;
                        if (kotlin.jvm.internal.m.a(mVarA4.f22630a, str2)) {
                            mVarA4 = m.a(mVarA4, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67099647);
                        }
                    } while (!h1Var.i(value4, mVarA4));
                } catch (cf.d2 e10) {
                    xg.h1 h1Var4 = this.f22675c.f22773c;
                    String str9 = this.f22676d;
                    do {
                        value3 = h1Var4.getValue();
                        mVarA3 = (m) value3;
                        if (kotlin.jvm.internal.m.a(mVarA3.f22630a, str9)) {
                            mVarA3 = m.a(mVarA3, null, null, 0, 0, 0, false, qf.c.b(new Object[]{e10.f3469a.f4096c}, R.string.cf_dist_plugin, "%1$s: the author allows downloads only on the CurseForge website."), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, e10.f3469a.f4100g, null, null, 58717055);
                        }
                    } while (!h1Var4.i(value3, mVarA3));
                } catch (CancellationException e11) {
                    xg.h1 h1Var5 = this.f22675c.f22773c;
                    String str10 = this.f22676d;
                    do {
                        value2 = h1Var5.getValue();
                        mVarA2 = (m) value2;
                        if (kotlin.jvm.internal.m.a(mVarA2.f22630a, str10)) {
                            Context context2 = qf.c.f30553c;
                            if (context2 != null) {
                                try {
                                    objI = context2.getString(R.string.t_c3822a8532);
                                } catch (Throwable th2) {
                                    objI = n5.i(th2);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str = (String) objI;
                                if (str == null) {
                                    str = "Installation cancelled.";
                                }
                            } else {
                                str = "Installation cancelled.";
                            }
                            mVarA2 = m.a(mVarA2, null, null, 0, 0, 0, false, null, null, false, false, str, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105791);
                        }
                        break;
                    } while (!h1Var5.i(value2, mVarA2));
                    throw e11;
                } catch (Exception e12) {
                    xg.h1 h1Var6 = this.f22675c.f22773c;
                    String str11 = this.f22676d;
                    do {
                        value = h1Var6.getValue();
                        mVarA = (m) value;
                        if (kotlin.jvm.internal.m.a(mVarA.f22630a, str11)) {
                            mVarA = m.a(mVarA, null, null, 0, 0, 0, false, u.f(e12), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663);
                        }
                    } while (!h1Var6.i(value, mVarA));
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22674b;
                try {
                    try {
                        if (i10 != 0) {
                            if (i10 == 1) {
                                n5.y(obj);
                            } else {
                                if (i10 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                n5.y(obj);
                            }
                            h1Var2 = this.f22675c.f22773c;
                            str3 = this.f22676d;
                            do {
                                value8 = h1Var2.getValue();
                                mVarA8 = (m) value8;
                                if (kotlin.jvm.internal.m.a(mVarA8.f22630a, str3)) {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        try {
                                            objI2 = context.getString(R.string.t_f07771cdff);
                                        } catch (Throwable th3) {
                                            objI2 = n5.i(th3);
                                        }
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        str6 = (String) objI2;
                                        if (str6 == null) {
                                            str5 = "Plugin removed. Configuration and data retained.";
                                        } else {
                                            str5 = str6;
                                        }
                                    } else {
                                        str5 = "Plugin removed. Configuration and data retained.";
                                    }
                                    mVarA8 = m.a(mVarA8, null, null, 0, 0, 0, false, null, null, false, false, str5, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67106815);
                                }
                                break;
                            } while (!h1Var2.i(value8, mVarA8));
                            h1Var3 = this.f22675c.f22773c;
                            str4 = this.f22676d;
                            do {
                                value9 = h1Var3.getValue();
                                mVarA9 = (m) value9;
                                if (kotlin.jvm.internal.m.a(mVarA9.f22630a, str4)) {
                                    mVarA9 = m.a(mVarA9, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67107839);
                                }
                            } while (!h1Var3.i(value9, mVarA9));
                            return vf.r.f34459a;
                        }
                        n5.y(obj);
                        cf.g3 g3Var2 = this.f22675c.f22772b;
                        String str12 = this.f22676d;
                        long j10 = this.f22677e;
                        this.f22674b = 1;
                        if (g3Var2.f3750b.y(str12, new cf.t1(g3Var2, str12, j10, null, 1), this) == aVar2) {
                            return aVar2;
                        }
                        this.f22675c.f22771a.A(20000L, this.f22676d);
                        u uVar3 = this.f22675c;
                        String str13 = this.f22676d;
                        this.f22674b = 2;
                        if (u.b(uVar3, str13, this) == aVar2) {
                            return aVar2;
                        }
                        h1Var2 = this.f22675c.f22773c;
                        str3 = this.f22676d;
                        do {
                            value8 = h1Var2.getValue();
                            mVarA8 = (m) value8;
                            if (kotlin.jvm.internal.m.a(mVarA8.f22630a, str3)) {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI2 = context.getString(R.string.t_f07771cdff);
                                    if (objI2 instanceof vf.h) {
                                        objI2 = null;
                                    }
                                    str6 = (String) objI2;
                                    if (str6 == null) {
                                        str5 = "Plugin removed. Configuration and data retained.";
                                    } else {
                                        str5 = str6;
                                    }
                                } else {
                                    str5 = "Plugin removed. Configuration and data retained.";
                                }
                                mVarA8 = m.a(mVarA8, null, null, 0, 0, 0, false, null, null, false, false, str5, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67106815);
                            }
                        } while (!h1Var2.i(value8, mVarA8));
                        h1Var3 = this.f22675c.f22773c;
                        str4 = this.f22676d;
                        do {
                            value9 = h1Var3.getValue();
                            mVarA9 = (m) value9;
                            if (kotlin.jvm.internal.m.a(mVarA9.f22630a, str4)) {
                                mVarA9 = m.a(mVarA9, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67107839);
                            }
                        } while (!h1Var3.i(value9, mVarA9));
                    } catch (Throwable th4) {
                        xg.h1 h1Var7 = this.f22675c.f22773c;
                        String str14 = this.f22676d;
                        do {
                            value7 = h1Var7.getValue();
                            mVarA7 = (m) value7;
                            if (kotlin.jvm.internal.m.a(mVarA7.f22630a, str14)) {
                                mVarA7 = m.a(mVarA7, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67107839);
                            }
                        } while (!h1Var7.i(value7, mVarA7));
                        throw th4;
                    }
                } catch (CancellationException e13) {
                    throw e13;
                } catch (Exception e14) {
                    xg.h1 h1Var8 = this.f22675c.f22773c;
                    String str15 = this.f22676d;
                    do {
                        value5 = h1Var8.getValue();
                        mVarA5 = (m) value5;
                        if (kotlin.jvm.internal.m.a(mVarA5.f22630a, str15)) {
                            mVarA5 = m.a(mVarA5, null, null, 0, 0, 0, false, u.f(e14), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67106687);
                        }
                    } while (!h1Var8.i(value5, mVarA5));
                    xg.h1 h1Var9 = this.f22675c.f22773c;
                    String str16 = this.f22676d;
                    do {
                        value6 = h1Var9.getValue();
                        mVarA6 = (m) value6;
                        if (kotlin.jvm.internal.m.a(mVarA6.f22630a, str16)) {
                            mVarA6 = m.a(mVarA6, null, null, 0, 0, 0, false, null, null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67107839);
                        }
                    } while (!h1Var9.i(value6, mVarA6));
                }
                return vf.r.f34459a;
        }
    }
}
