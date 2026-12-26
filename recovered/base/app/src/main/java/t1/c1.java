package t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0.i2 f32530a = new l0.i2(l0.E);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0.i2 f32531b = new l0.i2(l0.F);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0.i2 f32532c = new l0.i2(l0.G);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0.i2 f32533d = new l0.i2(l0.H);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0.i2 f32534e = new l0.i2(l0.I);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l0.i2 f32535f = new l0.i2(l0.J);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l0.i2 f32536g = new l0.i2(l0.L);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l0.i2 f32537h = new l0.i2(l0.K);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l0.i2 f32538i = new l0.i2(l0.M);
    public static final l0.i2 j = new l0.i2(l0.N);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l0.i2 f32539k = new l0.i2(l0.O);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l0.i2 f32540l = new l0.i2(l0.R);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l0.i2 f32541m = new l0.i2(l0.Q);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final l0.i2 f32542n = new l0.i2(l0.S);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final l0.i2 f32543o = new l0.i2(l0.T);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final l0.i2 f32544p = new l0.i2(l0.U);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l0.i2 f32545q = new l0.i2(l0.V);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final l0.i2 f32546r = new l0.i2(l0.P);

    public static final void a(s1.b1 b1Var, r0 r0Var, kg.e eVar, l0.o oVar, int i4) throws Throwable {
        oVar.X(874662829);
        int i10 = i4 | (oVar.i(eVar) ? 256 : 128);
        if ((i10 & 731) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            s sVar = (s) b1Var;
            l0.h1 h1VarA = f32530a.a(sVar.getAccessibilityManager());
            l0.h1 h1VarA2 = f32531b.a(sVar.getAutofill());
            l0.h1 h1VarA3 = f32532c.a(sVar.getAutofillTree());
            l0.h1 h1VarA4 = f32533d.a(sVar.m348getClipboardManager());
            l0.h1 h1VarA5 = f32534e.a(sVar.getDensity());
            l0.h1 h1VarA6 = f32535f.a(sVar.getFocusOwner());
            f2.g fontLoader = sVar.getFontLoader();
            l0.i2 i2Var = f32536g;
            i2Var.getClass();
            l0.h1 h1Var = new l0.h1(i2Var, fontLoader, false);
            f2.h fontFamilyResolver = sVar.getFontFamilyResolver();
            l0.i2 i2Var2 = f32537h;
            i2Var2.getClass();
            l0.p.c(new l0.h1[]{h1VarA, h1VarA2, h1VarA3, h1VarA4, h1VarA5, h1VarA6, h1Var, new l0.h1(i2Var2, fontFamilyResolver, false), f32538i.a(sVar.getHapticFeedBack()), j.a(sVar.getInputModeManager()), f32539k.a(sVar.getLayoutDirection()), f32540l.a(sVar.getTextInputService()), f32541m.a(sVar.getSoftwareKeyboardController()), f32542n.a(sVar.getTextToolbar()), f32543o.a(r0Var), f32544p.a(sVar.getViewConfiguration()), f32545q.a(sVar.getWindowInfo()), f32546r.a(sVar.getPointerIconService())}, eVar, oVar, ((i10 >> 3) & 112) | 8);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0.m0(b1Var, r0Var, eVar, i4, 8);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final l0.i2 c() {
        return f32541m;
    }
}
