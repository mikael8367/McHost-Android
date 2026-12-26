package v7;

import android.R;
import android.accounts.Account;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.Menu;
import cf.ii;
import cf.x5;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.vf0;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.consent_sdk.b7;
import com.google.android.gms.internal.consent_sdk.c7;
import com.google.android.gms.internal.consent_sdk.d7;
import com.google.android.gms.internal.consent_sdk.y5;
import com.google.android.gms.internal.measurement.d6;
import com.google.android.gms.internal.measurement.lg;
import com.google.android.gms.internal.measurement.nd;
import com.google.android.gms.internal.measurement.oe;
import com.google.android.gms.internal.measurement.pf;
import com.google.android.gms.internal.measurement.qf;
import com.google.android.gms.internal.measurement.re;
import com.google.android.gms.internal.measurement.td;
import com.google.android.gms.internal.measurement.wf;
import com.google.android.gms.internal.measurement.ze;
import com.google.android.gms.internal.p000firebaseauthapi.a4;
import com.google.android.gms.internal.p000firebaseauthapi.a6;
import com.google.android.gms.internal.p000firebaseauthapi.b6;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.c6;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.l3;
import com.google.android.gms.internal.p000firebaseauthapi.v6;
import com.google.android.gms.internal.p000firebaseauthapi.z5;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements bb.c, c7, com.google.android.gms.internal.p000firebaseauthapi.c0, com.google.android.gms.internal.p000firebaseauthapi.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f34147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f34148f;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f34143a = obj;
        this.f34144b = obj2;
        this.f34145c = obj3;
        this.f34146d = obj4;
        this.f34147e = obj5;
        this.f34148f = obj6;
    }

    public static void G(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(HandleInvocationsFromAdViewer.KEY_ACTION, "no_ads_fallback");
        bundle.putString("flow", str);
        p pVar = p.f34156g;
        a8.f fVar = pVar.f34157a;
        String str2 = pVar.f34160d.f274a;
        fVar.getClass();
        a8.f.a(context, str2, bundle, new oa0(3, fVar, context));
    }

    public static void i(int i4, Menu menu) {
        int i10;
        int iD = t.f.d(i4);
        int iD2 = t.f.d(i4);
        int iD3 = t.f.d(i4);
        if (iD3 == 0) {
            i10 = R.string.copy;
        } else if (iD3 == 1) {
            i10 = R.string.paste;
        } else if (iD3 == 2) {
            i10 = R.string.cut;
        } else {
            if (iD3 != 3) {
                throw new bb.m(false);
            }
            i10 = R.string.selectAll;
        }
        menu.add(0, iD, iD2, i10).setShowAsAction(1);
    }

    public static void j(Menu menu, int i4, kg.a aVar) {
        if (aVar != null && menu.findItem(t.f.d(i4)) == null) {
            i(i4, menu);
        } else {
            if (aVar != null || menu.findItem(t.f.d(i4)) == null) {
                return;
            }
            menu.removeItem(t.f.d(i4));
        }
    }

    public static boolean k(int[] iArr, int i4) {
        for (int i10 : iArr) {
            if (i10 == i4) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList l(Context context, int i4) {
        int iC = m.o1.c(context, com.fatfrog.mchost.R.attr.colorControlHighlight);
        int iB = m.o1.b(context, com.fatfrog.mchost.R.attr.colorButtonNormal);
        int[] iArr = m.o1.f27945b;
        int[] iArr2 = m.o1.f27947d;
        int iB2 = x2.a.b(iC, i4);
        return new ColorStateList(new int[][]{iArr, iArr2, m.o1.f27946c, m.o1.f27949f}, new int[]{iB, iB2, x2.a.b(iC, i4), i4});
    }

    public static LayerDrawable n(m.j1 j1Var, Context context, int i4) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i4);
        Drawable drawableC = j1Var.c(context, com.fatfrog.mchost.R.drawable.abc_star_black_48dp);
        Drawable drawableC2 = j1Var.c(context, com.fatfrog.mchost.R.drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static void q(Drawable drawable, int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterE;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = m.o.f27939b;
        }
        PorterDuff.Mode mode2 = m.o.f27939b;
        synchronized (m.o.class) {
            porterDuffColorFilterE = m.j1.e(i4, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterE);
    }

    public Task A(String str) {
        Task task;
        synchronized (this.f34143a) {
            task = (Task) ((HashMap) this.f34144b).get(str);
        }
        return task;
    }

    public void B(int i4) throws GeneralSecurityException {
        if (i4 < 12 || i4 > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i4)));
        }
        this.f34145c = Integer.valueOf(i4);
    }

    public void C(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        Pattern pattern = re.f17609a;
        this.f34147e = str;
    }

    public Uri D() {
        String strJ;
        String str = (String) this.f34144b;
        String str2 = (String) this.f34145c;
        Account account = oe.f17523a;
        Account account2 = (Account) this.f34146d;
        com.google.android.gms.internal.measurement.h.e(account2.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
        com.google.android.gms.internal.measurement.h.e(account2.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
        com.google.android.gms.internal.measurement.h.e(account2.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
        if (oe.f17523a.equals(account2)) {
            strJ = "shared";
        } else {
            String str3 = account2.type;
            String str4 = account2.name;
            strJ = a4.a.j(new StringBuilder(s.f0.h(1, str3) + String.valueOf(str4).length()), str3, ":", str4);
        }
        String str5 = (String) this.f34147e;
        StringBuilder sb2 = new StringBuilder(a4.a.c(a4.a.c(str.length() + 2, 1, str2), 1, strJ) + String.valueOf(str5).length());
        a4.a.u(sb2, "/", str, "/", str2);
        return new Uri.Builder().scheme(AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID).authority((String) this.f34143a).path(s.f0.q(sb2, "/", strJ, "/", str5)).encodedFragment(ze.a(((la.c) this.f34148f).c())).build();
    }

    public void E(int i4) throws GeneralSecurityException {
        if (i4 < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i4)));
        }
        this.f34146d = Integer.valueOf(i4);
    }

    public pa.r F(int i4) {
        pa.d0 d0Var;
        AtomicLong atomicLong = (AtomicLong) this.f34144b;
        if (((int) (atomicLong.get() >>> 32)) > i4) {
            pa.n0 n0Var = pa.n0.D;
            return n0Var != null ? n0Var : new pa.n0();
        }
        qf qfVar = new qf(i4);
        while (true) {
            AtomicReference atomicReference = (AtomicReference) this.f34145c;
            qf qfVar2 = (qf) atomicReference.get();
            if (qfVar2 != null && qfVar2.D > i4) {
                pa.n0 n0Var2 = pa.n0.D;
                return n0Var2 != null ? n0Var2 : new pa.n0();
            }
            do {
                if (atomicReference.compareAndSet(qfVar2, qfVar)) {
                    if (((int) (atomicLong.get() >>> 32)) > i4) {
                        qfVar.cancel(true);
                        while (!atomicReference.compareAndSet(qfVar, null) && atomicReference.get() == qfVar) {
                        }
                        return qfVar;
                    }
                    nd ndVar = (nd) this.f34143a;
                    pa.y yVar = (pa.y) ndVar.f17491b;
                    if (yVar == null || (d0Var = (pa.d0) ndVar.f17492c) == null) {
                        qfVar.p((pa.x0) this.f34148f);
                        return qfVar;
                    }
                    d6 d6VarA = lg.a(yVar);
                    pa.z0 z0Var = new pa.z0();
                    z0Var.E = new pa.y0(z0Var, d6VarA);
                    d0Var.execute(z0Var);
                    qfVar.p(z0Var);
                    return qfVar;
                }
            } while (atomicReference.get() == qfVar2);
        }
    }

    @Override // bb.c
    public Object a(Class cls) {
        if (!((Set) this.f34143a).contains(bb.u.a(cls))) {
            throw new bb.m("Attempting to request an undeclared dependency " + cls + ".", 0);
        }
        Object objA = ((bb.c) this.f34148f).a(cls);
        if (!cls.equals(yb.b.class)) {
            return objA;
        }
        return new bb.v();
    }

    @Override // bb.c
    public bc.b b(bb.u uVar) {
        if (((Set) this.f34147e).contains(uVar)) {
            return ((bb.c) this.f34148f).b(uVar);
        }
        throw new bb.m("Attempting to request an undeclared dependency Provider<Set<" + uVar + ">>.", 0);
    }

    @Override // bb.c
    public bc.b c(Class cls) {
        return g(bb.u.a(cls));
    }

    @Override // bb.c
    public Object d(bb.u uVar) {
        if (((Set) this.f34143a).contains(uVar)) {
            return ((bb.c) this.f34148f).d(uVar);
        }
        throw new bb.m("Attempting to request an undeclared dependency " + uVar + ".", 0);
    }

    @Override // bb.c
    public Set e(bb.u uVar) {
        if (((Set) this.f34146d).contains(uVar)) {
            return ((bb.c) this.f34148f).e(uVar);
        }
        throw new bb.m("Attempting to request an undeclared dependency Set<" + uVar + ">.", 0);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void f(com.google.android.gms.internal.p000firebaseauthapi.y yVar) {
        ab.v vVar = new ab.v((String) this.f34143a, (String) this.f34144b, (String) this.f34145c, (String) this.f34146d, ((com.google.android.gms.internal.p000firebaseauthapi.p0) yVar).f16705b, 1);
        i7 i7Var = (i7) this.f34148f;
        bc0 bc0Var = (bc0) this.f34147e;
        nb.c cVar = (nb.c) i7Var.f16515b;
        v6 v6Var = new v6(i7Var, bc0Var, this);
        com.google.android.gms.internal.p000firebaseauthapi.w wVar = (com.google.android.gms.internal.p000firebaseauthapi.w) cVar.f28445b;
        b8.H(wVar.i("/signupNewUser", (String) cVar.f28444a), vVar, v6Var, new com.google.android.gms.internal.p000firebaseauthapi.v0(), (we.d) wVar.f12058c);
    }

    @Override // bb.c
    public bc.b g(bb.u uVar) {
        if (((Set) this.f34144b).contains(uVar)) {
            return ((bb.c) this.f34148f).g(uVar);
        }
        throw new bb.m("Attempting to request an undeclared dependency Provider<" + uVar + ">.", 0);
    }

    @Override // bb.c
    public bb.s h(bb.u uVar) {
        if (((Set) this.f34145c).contains(uVar)) {
            return ((bb.c) this.f34148f).h(uVar);
        }
        throw new bb.m("Attempting to request an undeclared dependency Deferred<" + uVar + ">.", 0);
    }

    public bb.s m(Class cls) {
        return h(bb.u.a(cls));
    }

    public ColorStateList o(Context context, int i4) {
        if (i4 == com.fatfrog.mchost.R.drawable.abc_edit_text_material) {
            return x5.f(context, com.fatfrog.mchost.R.color.abc_tint_edittext);
        }
        if (i4 == 2131230786) {
            return x5.f(context, com.fatfrog.mchost.R.color.abc_tint_switch_track);
        }
        if (i4 != com.fatfrog.mchost.R.drawable.abc_switch_thumb_material) {
            if (i4 == com.fatfrog.mchost.R.drawable.abc_btn_default_mtrl_shape) {
                return l(context, m.o1.c(context, com.fatfrog.mchost.R.attr.colorButtonNormal));
            }
            if (i4 == com.fatfrog.mchost.R.drawable.abc_btn_borderless_material) {
                return l(context, 0);
            }
            if (i4 == com.fatfrog.mchost.R.drawable.abc_btn_colored_material) {
                return l(context, m.o1.c(context, com.fatfrog.mchost.R.attr.colorAccent));
            }
            if (i4 == 2131230781 || i4 == com.fatfrog.mchost.R.drawable.abc_spinner_textfield_background_material) {
                return x5.f(context, com.fatfrog.mchost.R.color.abc_tint_spinner);
            }
            if (k((int[]) this.f34144b, i4)) {
                return m.o1.d(context, com.fatfrog.mchost.R.attr.colorControlNormal);
            }
            if (k((int[]) this.f34147e, i4)) {
                return x5.f(context, com.fatfrog.mchost.R.color.abc_tint_default);
            }
            if (k((int[]) this.f34148f, i4)) {
                return x5.f(context, com.fatfrog.mchost.R.color.abc_tint_btn_checkable);
            }
            if (i4 == com.fatfrog.mchost.R.drawable.abc_seekbar_thumb_material) {
                return x5.f(context, com.fatfrog.mchost.R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = m.o1.d(context, com.fatfrog.mchost.R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = m.o1.f27945b;
            iArr2[0] = m.o1.b(context, com.fatfrog.mchost.R.attr.colorSwitchThumbNormal);
            iArr[1] = m.o1.f27948e;
            iArr2[1] = m.o1.c(context, com.fatfrog.mchost.R.attr.colorControlActivated);
            iArr[2] = m.o1.f27949f;
            iArr2[2] = m.o1.c(context, com.fatfrog.mchost.R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = m.o1.f27945b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = m.o1.f27948e;
            iArr2[1] = m.o1.c(context, com.fatfrog.mchost.R.attr.colorControlActivated);
            iArr[2] = m.o1.f27949f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void p(String str, Bundle bundle, boolean z2) {
        String str2;
        String strEncodeToString;
        boolean zE;
        int i4;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        ra.e eVar = (ra.e) this.f34143a;
        eVar.a();
        bundle.putString("gmp_app_id", eVar.f31528c.f31541b);
        bundle.putString("gmsv", Integer.toString(((vf0) this.f34144b).q()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((vf0) this.f34144b).o());
        vf0 vf0Var = (vf0) this.f34144b;
        synchronized (vf0Var) {
            try {
                if (((String) vf0Var.f13885d) == null) {
                    vf0Var.t();
                }
                str2 = (String) vf0Var.f13885d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bundle.putString("app_ver_name", str2);
        ra.e eVar2 = (ra.e) this.f34143a;
        eVar2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(eVar2.f31527b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        if (z2) {
            ra.e eVar3 = (ra.e) this.f34143a;
            eVar3.a();
            bundle.putString("Goog-Api-Key", eVar3.f31528c.f31540a);
        }
        try {
            String str3 = ((cc.a) Tasks.await(((cc.c) ((cc.d) this.f34148f)).d())).f3125a;
            if (TextUtils.isEmpty(str3)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str3);
            }
        } catch (InterruptedException e10) {
            e = e10;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e11) {
            e = e11;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((cc.c) ((cc.d) this.f34148f)).c()));
        bundle.putString("cliv", "fcm-25.1.3");
        zb.f fVar = (zb.f) ((bc.b) this.f34147e).get();
        xc.b bVar = (xc.b) ((bc.b) this.f34146d).get();
        if (fVar == null || bVar == null) {
            return;
        }
        zb.c cVar = (zb.c) fVar;
        synchronized (cVar) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            zb.h hVar = (zb.h) cVar.f37137a.get();
            synchronized (hVar) {
                zE = hVar.e(zb.h.f37147b, jCurrentTimeMillis);
            }
            if (zE) {
                synchronized (hVar) {
                    hVar.f37150a.a(new af.p2(zb.h.b(System.currentTimeMillis()), 26, hVar));
                }
                i4 = 3;
            } else {
                i4 = 1;
            }
        }
        if (i4 != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(t.f.d(i4)));
            bundle.putString("Firebase-Client", bVar.a());
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public c10 zzb() {
        Application application = (Application) ((d7) this.f34143a).zzb();
        com.google.android.gms.internal.consent_sdk.u uVar = (com.google.android.gms.internal.consent_sdk.u) ((b7) this.f34144b).zzb();
        Handler handler = com.google.android.gms.internal.consent_sdk.f0.f15944a;
        com.google.android.gms.internal.consent_sdk.h0.c(handler);
        com.google.android.gms.internal.consent_sdk.e0 e0Var = com.google.android.gms.internal.consent_sdk.f0.f15945b;
        com.google.android.gms.internal.consent_sdk.h0.c(e0Var);
        return new c10(application, uVar, handler, e0Var, (com.google.android.gms.internal.consent_sdk.r0) ((d7) this.f34145c).zzb(), ((com.google.android.gms.internal.consent_sdk.g) ((d7) this.f34146d)).zzb(), (com.google.android.gms.internal.consent_sdk.m) ((y5) this.f34147e).zzb(), (com.google.android.gms.internal.consent_sdk.h) ((d7) this.f34148f).zzb(), 1);
    }

    public a4 s() throws GeneralSecurityException {
        if (((Integer) this.f34143a) == null) {
            throw new GeneralSecurityException("AES key size is not set");
        }
        if (((Integer) this.f34144b) == null) {
            throw new GeneralSecurityException("HMAC key size is not set");
        }
        if (((Integer) this.f34145c) == null) {
            throw new GeneralSecurityException("iv size is not set");
        }
        Integer num = (Integer) this.f34146d;
        if (num == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((com.google.android.gms.internal.p000firebaseauthapi.e3) this.f34147e) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((com.google.android.gms.internal.p000firebaseauthapi.e3) this.f34148f) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        int iIntValue = num.intValue();
        com.google.android.gms.internal.p000firebaseauthapi.e3 e3Var = (com.google.android.gms.internal.p000firebaseauthapi.e3) this.f34147e;
        if (e3Var == com.google.android.gms.internal.p000firebaseauthapi.e3.J) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (e3Var == com.google.android.gms.internal.p000firebaseauthapi.e3.K) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (e3Var == com.google.android.gms.internal.p000firebaseauthapi.e3.L) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (e3Var == com.google.android.gms.internal.p000firebaseauthapi.e3.M) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (e3Var != com.google.android.gms.internal.p000firebaseauthapi.e3.N) {
                throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new a4(((Integer) this.f34143a).intValue(), ((Integer) this.f34144b).intValue(), ((Integer) this.f34145c).intValue(), ((Integer) this.f34146d).intValue(), (com.google.android.gms.internal.p000firebaseauthapi.e3) this.f34148f, (com.google.android.gms.internal.p000firebaseauthapi.e3) this.f34147e);
    }

    public c6 t() throws GeneralSecurityException {
        a6 a6Var = (a6) this.f34143a;
        if (a6Var == null) {
            throw new GeneralSecurityException("Elliptic curve type is not set");
        }
        if (((z5) this.f34144b) == null) {
            throw new GeneralSecurityException("Hash type is not set");
        }
        if (((l3) this.f34146d) == null) {
            throw new GeneralSecurityException("DEM parameters are not set");
        }
        if (((com.google.android.gms.internal.p000firebaseauthapi.e3) this.f34147e) == null) {
            throw new GeneralSecurityException("Variant is not set");
        }
        a6 a6Var2 = a6.f16204e;
        if (a6Var != a6Var2 && ((b6) this.f34145c) == null) {
            throw new GeneralSecurityException("Point format is not set");
        }
        if (a6Var != a6Var2 || ((b6) this.f34145c) == null) {
            return new c6((a6) this.f34143a, (z5) this.f34144b, (b6) this.f34145c, (l3) this.f34146d, (com.google.android.gms.internal.p000firebaseauthapi.e3) this.f34147e, (com.google.android.gms.internal.p000firebaseauthapi.d) this.f34148f);
        }
        throw new GeneralSecurityException("For Curve25519 point format must not be set");
    }

    public Task u(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        Task taskContinueWithTask;
        if (str == null || str.isEmpty()) {
            str = "*";
        }
        Task taskA = A(str);
        if (bool.booleanValue() || taskA == null) {
            String str2 = str.isEmpty() ? "*" : str;
            if (bool.booleanValue() || (taskContinueWithTask = A(str2)) == null) {
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f34147e;
                com.google.android.gms.internal.p000firebaseauthapi.f fVar = firebaseAuth.f18328e;
                String str3 = firebaseAuth.f18332i;
                fVar.getClass();
                Task taskR = fVar.r(new com.google.android.gms.internal.p000firebaseauthapi.l(str3, 1));
                zu zuVar = new zu();
                zuVar.f15778a = str2;
                Objects.requireNonNull(this);
                zuVar.f15779b = this;
                taskContinueWithTask = taskR.continueWithTask(zuVar);
            }
            taskA = taskContinueWithTask;
        }
        return taskA.continueWithTask(new xc.c(this, recaptchaAction));
    }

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
    public pa.r v() {
        AtomicLong atomicLong;
        long j;
        final int i4;
        ListenableFuture listenableFutureA;
        pa.d0 d0Var = pa.d0.f29830a;
        pa.x0 x0Var = (pa.x0) this.f34148f;
        if (x0Var.isDone()) {
            return x0Var;
        }
        do {
            atomicLong = (AtomicLong) this.f34144b;
            j = atomicLong.get();
            i4 = (int) (j >>> 32);
        } while (!atomicLong.compareAndSet(j, (((long) (((int) j) + 1)) & 4294967295L) | (((long) i4) << 32)));
        AtomicReference atomicReference = (AtomicReference) this.f34146d;
        pa.x0 x0Var2 = new pa.x0();
        ListenableFuture listenableFuture = (ListenableFuture) atomicReference.getAndSet(x0Var2);
        if (listenableFuture == null) {
            d6 d6VarA = lg.a(new a8.g(this, i4, 12));
            pa.z0 z0Var = new pa.z0();
            z0Var.E = new pa.y0(z0Var, d6VarA);
            d0Var.execute(z0Var);
            listenableFutureA = z0Var;
        } else {
            pa.z zVar = new pa.z() { // from class: com.google.android.gms.internal.measurement.of
                @Override // pa.z
                public final /* synthetic */ ListenableFuture apply(Object obj) {
                    return this.f17524a.F(i4);
                }
            };
            int i10 = lg.f17431a;
            listenableFutureA = pa.m0.a(listenableFuture, Throwable.class, new td(4, wf.a(), zVar), (pa.w0) this.f34147e);
        }
        x0Var2.p(listenableFutureA);
        pf pfVar = new pf(this, i4);
        x0Var2.a(new androidx.room.n0(5, this, x0Var2, pfVar), d0Var);
        return pfVar;
    }

    public void w(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 24 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i4)));
        }
        this.f34143a = Integer.valueOf(i4);
    }

    public void x(l3 l3Var) throws GeneralSecurityException {
        if (!c6.f16276g.contains(l3Var)) {
            throw new GeneralSecurityException(s.f0.o("Invalid DEM parameters ", String.valueOf(l3Var), "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported."));
        }
        this.f34146d = l3Var;
    }

    public void y(int i4) throws InvalidAlgorithmParameterException {
        if (i4 < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i4)));
        }
        this.f34144b = Integer.valueOf(i4);
    }

    public void z(String str) {
        com.google.android.gms.internal.measurement.h.e(re.f17609a.matcher(str).matches(), "Module must match [a-z]+(_[a-z]+)*: %s", str);
        com.google.android.gms.internal.measurement.h.e(!re.f17611c.contains(str), "Module name is reserved and cannot be used: %s", str);
        this.f34145c = str;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void zza(String str) {
        ((bc0) this.f34147e).b(ii.g0(str));
    }

    public n(Context context) {
        this.f34144b = "files";
        this.f34145c = "common";
        this.f34146d = re.f17610b;
        this.f34147e = "";
        la.d dVar = la.g.f26565b;
        this.f34148f = new la.c(4);
        com.google.android.gms.internal.measurement.h.e(context != null, "Context cannot be null", new Object[0]);
        this.f34143a = context.getPackageName();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = (String) this.f34143a;
        str.getClass();
        int i4 = 1;
        switch (str) {
            case "PASSWORD_RESET":
                break;
            case "VERIFY_EMAIL":
                i4 = 4;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                i4 = 7;
                break;
            case "EMAIL_SIGNIN":
                i4 = 6;
                break;
            default:
                i4 = 0;
                break;
        }
        jSONObject.put("requestType", i4);
        String str2 = (String) this.f34144b;
        if (str2 != null) {
            jSONObject.put("email", str2);
        }
        String str3 = (String) this.f34145c;
        if (str3 != null) {
            jSONObject.put("idToken", str3);
        }
        za.a aVar = (za.a) this.f34146d;
        if (aVar != null) {
            jSONObject.put("androidInstallApp", aVar.f37057e);
            jSONObject.put("canHandleCodeInApp", ((za.a) this.f34146d).C);
            String str4 = ((za.a) this.f34146d).f37053a;
            if (str4 != null) {
                jSONObject.put("continueUrl", str4);
            }
            String str5 = ((za.a) this.f34146d).f37054b;
            if (str5 != null) {
                jSONObject.put("iosBundleId", str5);
            }
            String str6 = ((za.a) this.f34146d).f37055c;
            if (str6 != null) {
                jSONObject.put("iosAppStoreId", str6);
            }
            String str7 = ((za.a) this.f34146d).f37056d;
            if (str7 != null) {
                jSONObject.put("androidPackageName", str7);
            }
            String str8 = ((za.a) this.f34146d).f37058f;
            if (str8 != null) {
                jSONObject.put("androidMinimumVersion", str8);
            }
            String str9 = ((za.a) this.f34146d).F;
            if (str9 != null) {
                jSONObject.put("dynamicLinkDomain", str9);
            }
            String str10 = ((za.a) this.f34146d).G;
            if (str10 != null) {
                jSONObject.put("linkDomain", str10);
            }
        }
        String str11 = (String) this.f34147e;
        if (str11 != null) {
            jSONObject.put("tenantId", str11);
        }
        String str12 = (String) this.f34148f;
        if (str12 != null) {
            b8.J(jSONObject, "captchaResp", str12);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }

    public n(pa.y yVar) {
        long j = Integer.MIN_VALUE;
        this.f34144b = new AtomicLong((j & 4294967295L) | (j << 32));
        this.f34145c = new AtomicReference(null);
        this.f34146d = new AtomicReference(null);
        pa.d0 d0Var = pa.d0.f29830a;
        this.f34147e = new pa.w0(d0Var);
        pa.x0 x0Var = new pa.x0();
        this.f34148f = x0Var;
        nd ndVar = new nd();
        ndVar.f17491b = yVar;
        ndVar.f17492c = d0Var;
        this.f34143a = ndVar;
        x0Var.a(ndVar, d0Var);
    }

    public n(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f34143a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f34145c = str;
        this.f34146d = str2;
        this.f34147e = z9.a.f37051a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f34144b = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw s.f0.l(it);
    }

    public n(int i4) {
        String str;
        if (i4 == 1) {
            str = "PASSWORD_RESET";
        } else if (i4 == 4) {
            str = "VERIFY_EMAIL";
        } else if (i4 == 6) {
            str = "EMAIL_SIGNIN";
        } else if (i4 != 7) {
            str = "REQUEST_TYPE_UNSET_ENUM_VALUE";
        } else {
            str = "VERIFY_AND_CHANGE_EMAIL";
        }
        this.f34143a = str;
    }
}
