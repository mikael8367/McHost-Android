package lf;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f6 extends kotlin.jvm.internal.k implements kg.a {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;
    public final /* synthetic */ l0.w0 E;
    public final /* synthetic */ l0.w0 F;
    public final /* synthetic */ l0.w0 G;
    public final /* synthetic */ l0.t0 H;
    public final /* synthetic */ l0.t0 I;
    public final /* synthetic */ l0.t0 J;
    public final /* synthetic */ l0.t0 K;
    public final /* synthetic */ l0.t0 L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.c f26939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f26941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f26942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f26943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe.g f26944f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(kg.c cVar, int i4, int i10, int i11, boolean z2, xe.g gVar, l0.t0 t0Var, l0.t0 t0Var2, l0.w0 w0Var, l0.w0 w0Var2, l0.w0 w0Var3, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7) {
        super(0, kotlin.jvm.internal.l.class, "save", "ServerSettingsDialog$save(Lkotlin/jvm/functions/Function1;IIIZLcom/mcdroid/data/model/ServerConfig;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f26939a = cVar;
        this.f26940b = i4;
        this.f26941c = i10;
        this.f26942d = i11;
        this.f26943e = z2;
        this.f26944f = gVar;
        this.C = t0Var;
        this.D = t0Var2;
        this.E = w0Var;
        this.F = w0Var2;
        this.G = w0Var3;
        this.H = t0Var3;
        this.I = t0Var4;
        this.J = t0Var5;
        this.K = t0Var6;
        this.L = t0Var7;
    }

    @Override // kg.a
    public final Object invoke() {
        String string = sg.k.V0((String) this.C.getValue()).toString();
        boolean zS0 = sg.k.s0(string);
        xe.g gVar = this.f26944f;
        if (zS0) {
            string = gVar.f35955b;
        }
        String str = string;
        String string2 = sg.k.V0((String) this.D.getValue()).toString();
        int iN = cf.l3.n((int) this.E.h(), 1, this.f26940b);
        l0.w0 w0Var = this.F;
        int iN2 = cf.l3.n((int) w0Var.h(), 2, this.f26941c);
        int iN3 = cf.l3.n((int) this.G.h(), 2, Math.min(this.f26942d, (int) w0Var.h()));
        boolean zBooleanValue = ((Boolean) this.H.getValue()).booleanValue();
        String str2 = (String) this.I.getValue();
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        String lowerCase2 = ((String) this.J.getValue()).toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
        this.f26939a.invoke(xe.g.a(gVar, str, 0L, 0L, null, 0, iN2, iN3, iN, lowerCase2, lowerCase, string2, zBooleanValue, false, null, this.f26943e && ((Boolean) this.K.getValue()).booleanValue(), Integer.parseInt((String) this.L.getValue()), null, null, false, null, null, null, null, null, null, null, null, null, null, null, -212867, 63));
        return vf.r.f34459a;
    }
}
