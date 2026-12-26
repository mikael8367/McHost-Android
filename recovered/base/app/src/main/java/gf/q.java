package gf;

import android.content.Context;
import cf.n5;
import cf.wa;
import com.fatfrog.mchost.R;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f22704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f22706e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(u uVar, String str, String str2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22702a = i4;
        this.f22704c = uVar;
        this.f22705d = str;
        this.f22706e = str2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22702a) {
            case 0:
                return new q(this.f22704c, this.f22705d, this.f22706e, cVar, 0);
            default:
                return new q(this.f22704c, this.f22705d, this.f22706e, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22702a) {
            case 0:
                break;
        }
        return ((q) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b6 A[Catch: Exception -> 0x0056, CancellationException -> 0x0059, TryCatch #3 {CancellationException -> 0x0059, Exception -> 0x0056, blocks: (B:24:0x0050, B:41:0x009d, B:42:0x00a6, B:44:0x00b6, B:46:0x010a, B:32:0x0065, B:38:0x0084, B:35:0x006c), top: B:83:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111 A[LOOP:0: B:42:0x00a6->B:49:0x0111, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0195  */
    /* JADX WARN: Code duplicated, block: B:85:0x015f A[SYNTHETIC] */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object value;
        m mVarA;
        Object value2;
        m mVarA2;
        String str;
        Object objI;
        Object objV;
        List list;
        xg.h1 h1Var;
        String str2;
        Object value3;
        m mVarA3;
        Object obj2;
        switch (this.f22702a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22703b;
                try {
                    if (i4 != 0) {
                        if (i4 == 1) {
                            n5.y(obj);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            n5.y(obj);
                            objV = obj;
                        }
                        list = (List) objV;
                        h1Var = this.f22704c.f22773c;
                        str2 = this.f22705d;
                        while (true) {
                            value3 = h1Var.getValue();
                            mVarA3 = (m) value3;
                            if (kotlin.jvm.internal.m.a(mVarA3.f22630a, str2)) {
                                obj2 = value3;
                                mVarA3 = m.a(mVarA3, null, null, 0, 0, 0, false, null, null, false, false, null, list, 0L, null, null, false, false, false, null, null, null, null, null, null, 67095551);
                            } else {
                                obj2 = value3;
                            }
                            if (h1Var.i(obj2, mVarA3)) {
                                return vf.r.f34459a;
                            }
                            str2 = str2;
                        }
                    } else {
                        n5.y(obj);
                        u uVar = this.f22704c;
                        wa waVar = uVar.f22771a;
                        String str3 = this.f22705d;
                        String str4 = this.f22706e;
                        n nVar = new n(uVar, str3, 1);
                        this.f22703b = 1;
                        if (waVar.u(str3, str4, nVar, this) == aVar) {
                            return aVar;
                        }
                    }
                    this.f22704c.f22771a.A(20000L, this.f22705d);
                    wa waVar2 = this.f22704c.f22771a;
                    String str5 = this.f22705d;
                    this.f22703b = 2;
                    objV = waVar2.v(str5, this);
                    if (objV == aVar) {
                        return aVar;
                    }
                    list = (List) objV;
                    h1Var = this.f22704c.f22773c;
                    str2 = this.f22705d;
                    while (true) {
                        value3 = h1Var.getValue();
                        mVarA3 = (m) value3;
                        if (kotlin.jvm.internal.m.a(mVarA3.f22630a, str2)) {
                            obj2 = value3;
                            mVarA3 = m.a(mVarA3, null, null, 0, 0, 0, false, null, null, false, false, null, list, 0L, null, null, false, false, false, null, null, null, null, null, null, 67095551);
                        } else {
                            obj2 = value3;
                        }
                        if (h1Var.i(obj2, mVarA3)) {
                            return vf.r.f34459a;
                        }
                        str2 = str2;
                    }
                } catch (CancellationException e10) {
                    xg.h1 h1Var2 = this.f22704c.f22773c;
                    String str6 = this.f22705d;
                    do {
                        value2 = h1Var2.getValue();
                        mVarA2 = (m) value2;
                        if (kotlin.jvm.internal.m.a(mVarA2.f22630a, str6)) {
                            Context context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.t_c3822a8532);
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
                    } while (!h1Var2.i(value2, mVarA2));
                    throw e10;
                } catch (Exception e11) {
                    xg.h1 h1Var3 = this.f22704c.f22773c;
                    String str7 = this.f22705d;
                    do {
                        value = h1Var3.getValue();
                        mVarA = (m) value;
                        if (kotlin.jvm.internal.m.a(mVarA.f22630a, str7)) {
                            mVarA = m.a(mVarA, null, null, 0, 0, 0, false, u.f(e11), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67105663);
                        }
                    } while (!h1Var3.i(value, mVarA));
                }
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22703b;
                if (i10 != 0) {
                    if (i10 == 1) {
                        n5.y(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                this.f22703b = 1;
                if (ug.e0.n(400L, this) == aVar2) {
                    return aVar2;
                }
                u uVar2 = this.f22704c;
                String str8 = this.f22705d;
                String str9 = this.f22706e;
                this.f22703b = 2;
                if (u.a(uVar2, str8, str9, 0, this) == aVar2) {
                    return aVar2;
                }
                return vf.r.f34459a;
        }
    }
}
