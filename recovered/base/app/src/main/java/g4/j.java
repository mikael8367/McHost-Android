package g4;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.t0;
import cf.j3;
import cf.pj;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class j extends m implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean A0;
    public boolean B0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final g f21985o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final h f21986p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f21987q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f21988r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f21989s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f21990t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f21991u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f21992v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final xc.c f21993w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Dialog f21994x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f21995y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f21996z0;

    public j() {
        new androidx.lifecycle.a0(this, 9);
        this.f21985o0 = new g(this, 0);
        this.f21986p0 = new h(this);
        this.f21987q0 = 0;
        this.f21988r0 = 0;
        this.f21989s0 = true;
        this.f21990t0 = true;
        this.f21991u0 = -1;
        this.f21993w0 = new xc.c(this, 11);
        this.B0 = false;
    }

    public Dialog C() {
        if (c0.G(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new d.p(A(), this.f21988r0);
    }

    @Override // g4.m
    public final pj d() {
        return new i(this, new i(this));
    }

    @Override // g4.m
    public final void n() {
        this.Y = true;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f21995y0) {
            return;
        }
        if (c0.G(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f21996z0) {
            return;
        }
        this.f21996z0 = true;
        this.A0 = false;
        Dialog dialog = this.f21994x0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f21994x0.dismiss();
        }
        this.f21995y0 = true;
        if (this.f21991u0 >= 0) {
            c0 c0VarI = i();
            int i4 = this.f21991u0;
            if (i4 < 0) {
                throw new IllegalArgumentException(l.c.e(i4, "Bad id: "));
            }
            c0VarI.w(new b0(c0VarI, i4), true);
            this.f21991u0 = -1;
            return;
        }
        a aVar = new a(i());
        aVar.f21911o = true;
        c0 c0Var = this.N;
        if (c0Var == null || c0Var == aVar.f21912p) {
            aVar.b(new j0(3, this));
            aVar.d(true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // g4.m
    public final void p(Context context) {
        Object obj;
        super.p(context);
        androidx.lifecycle.e0 e0Var = this.f22029i0;
        e0Var.getClass();
        androidx.lifecycle.e0.a("observeForever");
        xc.c cVar = this.f21993w0;
        androidx.lifecycle.b0 b0Var = new androidx.lifecycle.b0(e0Var, cVar);
        o.f fVar = e0Var.f1444b;
        o.c cVarA = fVar.a(cVar);
        if (cVarA != null) {
            obj = cVarA.f28507b;
        } else {
            o.c cVar2 = new o.c(cVar, b0Var);
            fVar.f28516d++;
            o.c cVar3 = fVar.f28514b;
            if (cVar3 == null) {
                fVar.f28513a = cVar2;
                fVar.f28514b = cVar2;
            } else {
                cVar3.f28508c = cVar2;
                cVar2.f28509d = cVar3;
                fVar.f28514b = cVar2;
            }
            obj = null;
        }
        androidx.lifecycle.d0 d0Var = (androidx.lifecycle.d0) obj;
        if (d0Var instanceof androidx.lifecycle.c0) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (d0Var == null) {
            b0Var.a(true);
        }
        if (this.A0) {
            return;
        }
        this.f21996z0 = false;
    }

    @Override // g4.m
    public final void q(Bundle bundle) {
        Parcelable parcelable;
        this.Y = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.P.R(parcelable);
            c0 c0Var = this.P;
            c0Var.E = false;
            c0Var.F = false;
            c0Var.L.f21968f = false;
            c0Var.t(1);
        }
        c0 c0Var2 = this.P;
        if (c0Var2.f21942s < 1) {
            c0Var2.E = false;
            c0Var2.F = false;
            c0Var2.L.f21968f = false;
            c0Var2.t(1);
        }
        new Handler();
        this.f21990t0 = this.S == 0;
        if (bundle != null) {
            this.f21987q0 = bundle.getInt("android:style", 0);
            this.f21988r0 = bundle.getInt("android:theme", 0);
            this.f21989s0 = bundle.getBoolean("android:cancelable", true);
            this.f21990t0 = bundle.getBoolean("android:showsDialog", this.f21990t0);
            this.f21991u0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // g4.m
    public final void s() {
        this.Y = true;
        Dialog dialog = this.f21994x0;
        if (dialog != null) {
            this.f21995y0 = true;
            dialog.setOnDismissListener(null);
            this.f21994x0.dismiss();
            if (!this.f21996z0) {
                onDismiss(this.f21994x0);
            }
            this.f21994x0 = null;
            this.B0 = false;
        }
    }

    @Override // g4.m
    public final void t() {
        this.Y = true;
        if (!this.A0 && !this.f21996z0) {
            this.f21996z0 = true;
        }
        this.f22029i0.h(this.f21993w0);
    }

    @Override // g4.m
    public final LayoutInflater u(Bundle bundle) {
        LayoutInflater layoutInflaterU = super.u(bundle);
        boolean z2 = this.f21990t0;
        if (z2 && !this.f21992v0) {
            if (z2 && !this.B0) {
                try {
                    this.f21992v0 = true;
                    Dialog dialogC = C();
                    this.f21994x0 = dialogC;
                    p pVar = null;
                    if (this.f21990t0) {
                        int i4 = this.f21987q0;
                        if (i4 == 1 || i4 == 2) {
                            dialogC.requestWindowFeature(1);
                        } else if (i4 == 3) {
                            Window window = dialogC.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogC.requestWindowFeature(1);
                        }
                        o oVar = this.O;
                        if (oVar != null) {
                            pVar = oVar.f22037f;
                        }
                        if (pVar != null) {
                            this.f21994x0.setOwnerActivity(pVar);
                        }
                        this.f21994x0.setCancelable(this.f21989s0);
                        this.f21994x0.setOnCancelListener(this.f21985o0);
                        this.f21994x0.setOnDismissListener(this.f21986p0);
                        this.B0 = true;
                    } else {
                        this.f21994x0 = null;
                    }
                    this.f21992v0 = false;
                } catch (Throwable th2) {
                    this.f21992v0 = false;
                    throw th2;
                }
            }
            if (c0.G(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f21994x0;
            if (dialog != null) {
                return layoutInflaterU.cloneInContext(dialog.getContext());
            }
        } else if (c0.G(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f21990t0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return layoutInflaterU;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return layoutInflaterU;
    }

    @Override // g4.m
    public final void w(Bundle bundle) {
        Dialog dialog = this.f21994x0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i4 = this.f21987q0;
        if (i4 != 0) {
            bundle.putInt("android:style", i4);
        }
        int i10 = this.f21988r0;
        if (i10 != 0) {
            bundle.putInt("android:theme", i10);
        }
        boolean z2 = this.f21989s0;
        if (!z2) {
            bundle.putBoolean("android:cancelable", z2);
        }
        boolean z8 = this.f21990t0;
        if (!z8) {
            bundle.putBoolean("android:showsDialog", z8);
        }
        int i11 = this.f21991u0;
        if (i11 != -1) {
            bundle.putInt("android:backStackId", i11);
        }
    }

    @Override // g4.m
    public final void x() {
        this.Y = true;
        Dialog dialog = this.f21994x0;
        if (dialog != null) {
            this.f21995y0 = false;
            dialog.show();
            View decorView = this.f21994x0.getWindow().getDecorView();
            t0.l(decorView, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            j3.w(decorView, this);
        }
    }

    @Override // g4.m
    public final void y() {
        this.Y = true;
        Dialog dialog = this.f21994x0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // g4.m
    public final void z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.z(layoutInflater, viewGroup, bundle);
        if (this.f21994x0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f21994x0.onRestoreInstanceState(bundle2);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
