package gf;

import cf.n5;
import cf.rc;
import cf.wa;
import com.mcdroid.data.db.AppDatabase_Impl;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f22742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f22743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(u uVar, String str, ag.c cVar, int i4) {
        super(2, cVar);
        this.f22740a = i4;
        this.f22742c = uVar;
        this.f22743d = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f22740a) {
            case 0:
                return new s(this.f22742c, this.f22743d, cVar, 0);
            default:
                return new s(this.f22742c, this.f22743d, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f22740a) {
            case 0:
                break;
        }
        return ((s) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object value;
        m mVarA;
        switch (this.f22740a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f22741b;
                if (i4 == 0) {
                    n5.y(obj);
                    u uVar = this.f22742c;
                    wa waVar = uVar.f22771a;
                    waVar.getClass();
                    String server = this.f22743d;
                    kotlin.jvm.internal.m.f(server, "server");
                    b5.l lVarI = rc.i((AppDatabase_Impl) waVar.f5177b.c().f34990b, new String[]{"plugin_state"}, new af.p2(server, 21));
                    androidx.room.l lVar = new androidx.room.l(3, uVar, server);
                    this.f22741b = 1;
                    if (lVarI.collect(lVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f22741b;
                String str = this.f22743d;
                u uVar2 = this.f22742c;
                try {
                    if (i10 == 0) {
                        n5.y(obj);
                        this.f22741b = 1;
                        if (u.b(uVar2, str, this) == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    break;
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    xg.h1 h1Var = uVar2.f22773c;
                    do {
                        value = h1Var.getValue();
                        mVarA = (m) value;
                        if (kotlin.jvm.internal.m.a(mVarA.f22630a, str)) {
                            mVarA = m.a(mVarA, null, null, 0, 0, 0, false, u.f(e11), null, false, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 67108735);
                        }
                    } while (!h1Var.i(value, mVarA));
                }
                return vf.r.f34459a;
        }
    }
}
