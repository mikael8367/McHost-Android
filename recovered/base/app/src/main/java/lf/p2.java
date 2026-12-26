package lf;

import android.content.Context;
import android.net.Uri;
import cf.pd;
import cf.pe;
import cf.zk;
import com.fatfrog.mchost.R;
import java.io.File;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p2 extends cg.i implements kg.e {
    public final /* synthetic */ String C;
    public final /* synthetic */ zk D;
    public final /* synthetic */ pd E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ l0.t0 G;
    public final /* synthetic */ l0.t0 H;
    public final /* synthetic */ l0.t0 I;
    public final /* synthetic */ l0.t0 J;
    public final /* synthetic */ l0.t0 K;
    public final /* synthetic */ l0.t0 L;
    public final /* synthetic */ l0.t0 M;
    public final /* synthetic */ l0.t0 N;
    public final /* synthetic */ l0.t0 O;
    public final /* synthetic */ l0.t0 P;
    public final /* synthetic */ l0.t0 Q;
    public final /* synthetic */ l0.t0 R;
    public final /* synthetic */ l0.t0 S;
    public final /* synthetic */ l0.t0 T;
    public final /* synthetic */ l0.w0 U;
    public final /* synthetic */ l0.w0 V;
    public final /* synthetic */ l0.w0 W;
    public final /* synthetic */ l0.t0 X;
    public final /* synthetic */ l0.t0 Y;
    public final /* synthetic */ l0.t0 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27309a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27310a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f27311b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27312b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27313c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27314c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27315d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27316d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27317e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27318e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gf.z f27319f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27320f0;
    public final /* synthetic */ l0.t0 g0;
    public final /* synthetic */ kg.a h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27321i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final /* synthetic */ kg.a f27322j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27323k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final /* synthetic */ l0.x0 f27324l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27325m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27326n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(Context context, l0.t0 t0Var, l0.t0 t0Var2, String str, gf.z zVar, String str2, zk zkVar, pd pdVar, boolean z2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, l0.t0 t0Var8, l0.t0 t0Var9, l0.t0 t0Var10, l0.t0 t0Var11, l0.t0 t0Var12, l0.t0 t0Var13, l0.t0 t0Var14, l0.t0 t0Var15, l0.t0 t0Var16, l0.w0 w0Var, l0.w0 w0Var2, l0.w0 w0Var3, l0.t0 t0Var17, l0.t0 t0Var18, l0.t0 t0Var19, l0.t0 t0Var20, l0.t0 t0Var21, l0.t0 t0Var22, l0.t0 t0Var23, l0.t0 t0Var24, l0.t0 t0Var25, l0.t0 t0Var26, kg.a aVar, l0.t0 t0Var27, kg.a aVar2, l0.t0 t0Var28, l0.x0 x0Var, l0.t0 t0Var29, l0.t0 t0Var30, ag.c cVar) {
        super(2, cVar);
        this.f27311b = context;
        this.f27313c = t0Var;
        this.f27315d = t0Var2;
        this.f27317e = str;
        this.f27319f = zVar;
        this.C = str2;
        this.D = zkVar;
        this.E = pdVar;
        this.F = z2;
        this.G = t0Var3;
        this.H = t0Var4;
        this.I = t0Var5;
        this.J = t0Var6;
        this.K = t0Var7;
        this.L = t0Var8;
        this.M = t0Var9;
        this.N = t0Var10;
        this.O = t0Var11;
        this.P = t0Var12;
        this.Q = t0Var13;
        this.R = t0Var14;
        this.S = t0Var15;
        this.T = t0Var16;
        this.U = w0Var;
        this.V = w0Var2;
        this.W = w0Var3;
        this.X = t0Var17;
        this.Y = t0Var18;
        this.Z = t0Var19;
        this.f27310a0 = t0Var20;
        this.f27312b0 = t0Var21;
        this.f27314c0 = t0Var22;
        this.f27316d0 = t0Var23;
        this.f27318e0 = t0Var24;
        this.f27320f0 = t0Var25;
        this.g0 = t0Var26;
        this.h0 = aVar;
        this.f27321i0 = t0Var27;
        this.f27322j0 = aVar2;
        this.f27323k0 = t0Var28;
        this.f27324l0 = x0Var;
        this.f27325m0 = t0Var29;
        this.f27326n0 = t0Var30;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new p2(this.f27311b, this.f27313c, this.f27315d, this.f27317e, this.f27319f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f27310a0, this.f27312b0, this.f27314c0, this.f27316d0, this.f27318e0, this.f27320f0, this.g0, this.h0, this.f27321i0, this.f27322j0, this.f27323k0, this.f27324l0, this.f27325m0, this.f27326n0, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((p2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0116  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Object objI;
        Object objP;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f27309a;
        try {
            if (i4 == 0) {
                cf.n5.y(obj);
                cf.a aVar2 = pe.f4607a;
                Context context = this.f27311b;
                o2 o2Var = new o2(this.f27313c, null);
                this.f27309a = 1;
                bh.e eVar = ug.p0.f33590a;
                objP = ug.e0.P(bh.d.f2868b, new a0.j(context, o2Var, (ag.c) null, 13), this);
                if (objP == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(obj);
                objP = obj;
            }
            l0.t0 t0Var = this.f27315d;
            String string = Uri.fromFile((File) objP).toString();
            u0.m mVar = u2.f27580a;
            t0Var.setValue(string);
            this.f27313c.setValue(null);
            u2.d(this.f27317e, this.f27319f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.f27315d, this.Y, this.Z, this.f27310a0, this.f27312b0, this.f27314c0, this.f27316d0, this.f27318e0, this.f27320f0, this.g0, this.h0, this.f27321i0, this.f27322j0, this.f27323k0, this.f27324l0, this.f27325m0, this.f27326n0, false);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            l0.t0 t0Var2 = this.f27313c;
            u0.m mVar2 = u2.f27580a;
            t0Var2.setValue(null);
            this.f27321i0.setValue(Boolean.FALSE);
            l0.t0 t0Var3 = this.f27326n0;
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.uh_bedrock_failed);
                } catch (Throwable th2) {
                    objI = cf.n5.i(th2);
                }
                str = (String) (objI instanceof vf.h ? null : objI);
                if (str == null) {
                    str = "The Bedrock server could not be downloaded. Check the internet connection and try again.";
                }
            } else {
                str = "The Bedrock server could not be downloaded. Check the internet connection and try again.";
            }
            t0Var3.setValue(str);
        }
        return vf.r.f34459a;
    }
}
