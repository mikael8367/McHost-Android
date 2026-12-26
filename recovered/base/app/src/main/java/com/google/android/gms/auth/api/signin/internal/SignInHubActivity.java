package com.google.android.gms.auth.api.signin.internal;

import ab.g;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.lifecycle.g1;
import bf.x0;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.l;
import g4.e0;
import g4.p;
import java.lang.reflect.Modifier;
import java.util.Set;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.m;
import l4.a;
import o4.b;
import q.v;
import r8.d;
import r8.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class SignInHubActivity extends p {
    public static boolean G = false;
    public SignInConfiguration C;
    public boolean D;
    public int E;
    public Intent F;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5931f = false;

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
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
    public final void j() {
        g1 store = getViewModelStore();
        e0 e0Var = b.f28537c;
        m.f(store, "store");
        a defaultCreationExtras = a.f26537b;
        m.f(defaultCreationExtras, "defaultCreationExtras");
        x0 x0Var = new x0(store, e0Var, defaultCreationExtras);
        f fVarA = d0.a(b.class);
        String strB = fVarA.b();
        if (strB == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        b bVar = (b) x0Var.p(fVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        oj.a aVar = new oj.a(this, 6);
        boolean z2 = bVar.f28539b;
        v vVar = bVar.f28538a;
        if (z2) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        o4.a aVar2 = (o4.a) vVar.d(0);
        if (aVar2 == null) {
            try {
                bVar.f28539b = true;
                Set set = l.f6060a;
                synchronized (set) {
                }
                d dVar = new d(this, set);
                if (d.class.isMemberClass() && !Modifier.isStatic(d.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + dVar);
                }
                o4.a aVar3 = new o4.a(dVar);
                vVar.f(0, aVar3);
                bVar.f28539b = false;
                g gVar = new g(aVar3.f28534l, aVar);
                aVar3.d(this, gVar);
                g gVar2 = aVar3.f28536n;
                if (gVar2 != null) {
                    aVar3.h(gVar2);
                }
                aVar3.f28535m = this;
                aVar3.f28536n = gVar;
            } catch (Throwable th2) {
                bVar.f28539b = false;
                throw th2;
            }
        } else {
            g gVar3 = new g(aVar2.f28534l, aVar);
            aVar2.d(this, gVar3);
            g gVar4 = aVar2.f28536n;
            if (gVar4 != null) {
                aVar2.h(gVar4);
            }
            aVar2.f28535m = this;
            aVar2.f28536n = gVar3;
        }
        G = false;
    }

    public final void k(int i4) {
        Status status = new Status(i4, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        G = false;
    }

    @Override // g4.p, d.o, android.app.Activity
    public final void onActivityResult(int i4, int i10, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f5931f) {
            return;
        }
        setResult(0);
        if (i4 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f5927b) != null) {
                i iVarN = i.n(this);
                GoogleSignInOptions googleSignInOptions = this.C.f5930b;
                synchronized (iVarN) {
                    ((r8.b) iVarN.f31512a).c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.D = true;
                this.E = i10;
                this.F = intent;
                j();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                k(intExtra);
                return;
            }
        }
        k(8);
    }

    @Override // g4.p, d.o, t2.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            k(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            k(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.C = signInConfiguration;
        if (bundle != null) {
            boolean z2 = bundle.getBoolean("signingInGoogleApiClients");
            this.D = z2;
            if (z2) {
                this.E = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 != null) {
                    this.F = intent2;
                    j();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (G) {
            setResult(0);
            k(12502);
            return;
        }
        G = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.C);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f5931f = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            k(17);
        }
    }

    @Override // g4.p, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        G = false;
    }

    @Override // d.o, t2.e, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.D);
        if (this.D) {
            bundle.putInt("signInResultCode", this.E);
            bundle.putParcelable("signInResultData", this.F);
        }
    }
}
