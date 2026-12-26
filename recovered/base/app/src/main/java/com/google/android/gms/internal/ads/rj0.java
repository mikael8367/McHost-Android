package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rj0 implements vi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12426a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f12427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f12431f;

    public rj0(Context context, v20 v20Var, es0 es0Var, ra1 ra1Var, fm fmVar) {
        this.f12427b = context;
        this.f12428c = v20Var;
        this.f12431f = es0Var;
        this.f12430e = ra1Var;
        this.f12429d = fmVar;
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        String string;
        switch (this.f12426a) {
            case 0:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14993ff)).booleanValue()) {
                    bc0 bc0VarA = ((se0) this.f12431f).a();
                    bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "cstm_tbs_rndr");
                    bc0VarA.w();
                }
                try {
                    string = hq0Var.f8768v.getString("tab_url");
                    break;
                } catch (Exception unused) {
                    string = null;
                }
                return r41.T(na1.f10830b, new qj0(this, string != null ? Uri.parse(string) : null, nq0Var, hq0Var, (jq0) nq0Var.f10971b.f8822c, 0), (Executor) this.f12429d);
            default:
                cl0 cl0Var = new cl0(new View(this.f12427b), null, o90.O, (iq0) hq0Var.f8766u.get(0));
                zq0 zq0Var = new zq0(nq0Var, hq0Var, (String) null);
                v20 v20Var = (v20) this.f12428c;
                u20 u20Var = new u20(v20Var.f13754d, v20Var.f13756e, zq0Var, cl0Var);
                i70 i70Var = (i70) u20Var.f13437y0.zzb();
                s70 s70Var = (s70) u20Var.B0.zzb();
                w90 w90Var = (w90) u20Var.D0.zzb();
                t90 t90Var = (t90) u20Var.M0.zzb();
                n40 n40Var = (n40) u20Var.f13431s0.zzb();
                fj fjVar = new fj();
                fjVar.f8026f = new AtomicBoolean(false);
                fjVar.f8021a = i70Var;
                fjVar.f8022b = s70Var;
                fjVar.f8023c = w90Var;
                fjVar.f8024d = t90Var;
                fjVar.f8025e = n40Var;
                lq0 lq0Var = hq0Var.f8762s;
                em emVar = new em(fjVar, lq0Var.f10302b, lq0Var.f10301a);
                es0 es0Var = (es0) this.f12431f;
                Objects.requireNonNull(es0Var);
                u50 u50Var = new u50(8, (Object) this, (Object) emVar, false);
                fj fjVar2 = new fj(es0Var, cs0.CUSTOM_RENDER_SYN, null, es0.f7709d, Collections.EMPTY_LIST, ((jy) ((ra1) this.f12430e)).I(new to0(u50Var, 2)));
                fj fjVarA = ((es0) fjVar2.f8026f).a(fjVar2.q(), cs0.CUSTOM_RENDER_ACK);
                return new fj((es0) fjVarA.f8026f, fjVarA.f8023c, (String) fjVarA.f8021a, (ListenableFuture) fjVarA.f8022b, (List) fjVarA.f8024d, r41.T((ListenableFuture) fjVarA.f8025e, new fs(2, r41.f(u20Var.U())), ky.f9970h)).q();
        }
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        String string;
        lq0 lq0Var;
        switch (this.f12426a) {
            case 0:
                Context context = this.f12427b;
                if ((context instanceof Activity) && im.a(context)) {
                    try {
                        string = hq0Var.f8768v.getString("tab_url");
                    } catch (Exception unused) {
                        string = null;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        return true;
                    }
                    break;
                }
                return false;
            default:
                return (((fm) this.f12429d) == null || (lq0Var = hq0Var.f8762s) == null || lq0Var.f10301a == null) ? false : true;
        }
    }

    public rj0(Context context, Executor executor, y20 y20Var, gq0 gq0Var, se0 se0Var) {
        this.f12427b = context;
        this.f12428c = y20Var;
        this.f12429d = executor;
        this.f12430e = gq0Var;
        this.f12431f = se0Var;
    }
}
