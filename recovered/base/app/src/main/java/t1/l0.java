package t1;

import android.os.Looper;
import android.view.Choreographer;
import cf.l3;
import com.google.android.gms.internal.ads.fy0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.n implements kg.a {
    public static final l0 C;
    public static final l0 D;
    public static final l0 E;
    public static final l0 F;
    public static final l0 G;
    public static final l0 H;
    public static final l0 I;
    public static final l0 J;
    public static final l0 K;
    public static final l0 L;
    public static final l0 M;
    public static final l0 N;
    public static final l0 O;
    public static final l0 P;
    public static final l0 Q;
    public static final l0 R;
    public static final l0 S;
    public static final l0 T;
    public static final l0 U;
    public static final l0 V;
    public static final l0 W;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f32600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0 f32601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f32602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0 f32603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l0 f32604f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32605a;

    static {
        int i4 = 0;
        f32600b = new l0(i4, 0);
        f32601c = new l0(i4, 1);
        f32602d = new l0(i4, 2);
        f32603e = new l0(i4, 3);
        f32604f = new l0(i4, 4);
        C = new l0(i4, 5);
        D = new l0(i4, 6);
        E = new l0(i4, 7);
        F = new l0(i4, 8);
        G = new l0(i4, 9);
        H = new l0(i4, 10);
        I = new l0(i4, 11);
        J = new l0(i4, 12);
        K = new l0(i4, 13);
        L = new l0(i4, 14);
        M = new l0(i4, 15);
        N = new l0(i4, 16);
        O = new l0(i4, 17);
        P = new l0(i4, 18);
        Q = new l0(i4, 19);
        R = new l0(i4, 20);
        S = new l0(i4, 21);
        T = new l0(i4, 22);
        U = new l0(i4, 23);
        V = new l0(i4, 24);
        W = new l0(i4, 25);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(int i4, int i10) {
        super(i4);
        this.f32605a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        Choreographer choreographer;
        ag.c cVar = null;
        switch (this.f32605a) {
            case 0:
                n0.b("LocalConfiguration");
                throw null;
            case 1:
                n0.b("LocalContext");
                throw null;
            case 2:
                n0.b("LocalImageVectorCache");
                throw null;
            case 3:
                n0.b("LocalLifecycleOwner");
                throw null;
            case 4:
                n0.b("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                n0.b("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    bh.e eVar = ug.p0.f33590a;
                    choreographer = (Choreographer) ug.e0.I(zg.n.f37547a, new fy0(2, cVar, 4));
                }
                q0 q0Var = new q0(choreographer, l3.t(Looper.getMainLooper()));
                return q0Var.plus(q0Var.G);
            case 7:
            case 8:
                return null;
            case 9:
                c1.b("LocalAutofillTree");
                throw null;
            case 10:
                c1.b("LocalClipboardManager");
                throw null;
            case 11:
                c1.b("LocalDensity");
                throw null;
            case 12:
                c1.b("LocalFocusManager");
                throw null;
            case 13:
                c1.b("LocalFontFamilyResolver");
                throw null;
            case 14:
                c1.b("LocalFontLoader");
                throw null;
            case 15:
                c1.b("LocalHapticFeedback");
                throw null;
            case 16:
                c1.b("LocalInputManager");
                throw null;
            case 17:
                c1.b("LocalLayoutDirection");
                throw null;
            case 18:
            case 19:
            case 20:
                return null;
            case 21:
                c1.b("LocalTextToolbar");
                throw null;
            case 22:
                c1.b("LocalUriHandler");
                throw null;
            case 23:
                c1.b("LocalViewConfiguration");
                throw null;
            case 24:
                c1.b("LocalWindowInfo");
                throw null;
            default:
                return Boolean.FALSE;
        }
    }
}
