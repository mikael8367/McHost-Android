package com.google.android.gms.internal.p000firebaseauthapi;

import ab.y;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.vx1;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import nb.c;
import v7.n;
import w8.z;
import we.d;
import za.o;
import za.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends z {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16584o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f16585p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, int i4) {
        super(1);
        this.f16584o = i4;
        switch (i4) {
            case 1:
                super(10);
                z.e("RECAPTCHA_ENTERPRISE");
                this.f16585p = new e3(str, false, 21);
                break;
            case 4:
                super(6);
                z.f(str, "token cannot be null or empty");
                n nVar = new n(4);
                this.f16585p = nVar;
                z.e(str);
                nVar.f34145c = str;
                break;
            default:
                z.f(str, "refresh token cannot be null");
                this.f16585p = str;
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final String a() {
        switch (this.f16584o) {
            case 0:
                return "getAccessToken";
            case 1:
                return "getRecaptchaConfig";
            case 2:
                return "linkPhoneAuthCredential";
            case 3:
                return "linkEmailAuthCredential";
            case 4:
                return "sendEmailVerification";
            default:
                return "updateProfile";
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void d(TaskCompletionSource taskCompletionSource, r rVar) {
        switch (this.f16584o) {
            case 0:
                this.f16996g = new f(2, this, taskCompletionSource);
                String str = (String) this.f16585p;
                rVar.getClass();
                z.e(str);
                i7 i7Var = this.f16991b;
                z.h(i7Var);
                i7 i7Var2 = rVar.f16760a;
                bc0 bc0Var = new bc0(i7Var, r.f16759b);
                i7Var2.getClass();
                z.e(str);
                e3 e3Var = new e3(str, 19);
                c cVar = (c) i7Var2.f16515b;
                g gVar = new g(i7Var2, bc0Var, 0);
                w wVar = (w) cVar.f28447d;
                b8.H(wVar.i("/token", (String) cVar.f28444a), e3Var, gVar, new p0(), (d) wVar.f12058c);
                break;
            case 1:
                this.f16996g = new f(2, this, taskCompletionSource);
                e3 e3Var2 = (e3) this.f16585p;
                rVar.getClass();
                z.h(e3Var2);
                i7 i7Var3 = rVar.f16760a;
                bc0 bc0Var2 = new bc0(this.f16991b, r.f16759b);
                i7Var3.getClass();
                c cVar2 = (c) i7Var3.f16515b;
                g gVar2 = new g(i7Var3, bc0Var2, 2);
                cVar2.getClass();
                w wVar2 = (w) cVar2.f28446c;
                String strY = l.c.y(wVar2.i("/recaptchaConfig", (String) cVar2.f28444a), "&clientType=CLIENT_TYPE_ANDROID&version=RECAPTCHA_ENTERPRISE");
                String str2 = e3Var2.f16381b;
                if (str2 != null && !str2.isEmpty()) {
                    strY = l.c.i(strY, "&tenantId=", str2);
                }
                q0 q0Var = new q0();
                d dVar = (d) wVar2.f12058c;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strY).openConnection();
                    httpURLConnection.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
                    httpURLConnection.setReadTimeout(60000);
                    dVar.u(httpURLConnection);
                    b8.I(httpURLConnection, gVar2, q0Var);
                } catch (SocketTimeoutException unused) {
                    gVar2.zza("TIMEOUT");
                    return;
                } catch (UnknownHostException unused2) {
                    gVar2.zza("<<Network Error>>");
                    return;
                } catch (IOException e10) {
                    gVar2.zza(e10.getMessage());
                    return;
                }
                break;
            case 2:
                this.f16996g = new f(2, this, taskCompletionSource);
                String strF = this.f16993d.f332a.f();
                vx1 vx1VarJ = g3.j((o) this.f16585p);
                z.e(strF);
                rVar.getClass();
                i7 i7Var4 = this.f16991b;
                z.h(i7Var4);
                z.e(strF);
                i7 i7Var5 = rVar.f16760a;
                bc0 bc0Var3 = new bc0(i7Var4, r.f16759b);
                i7Var5.getClass();
                z.e(strF);
                i7Var5.r(strF, new v6(i7Var5, vx1VarJ, bc0Var3));
                break;
            case 3:
                this.f16996g = new f(2, this, taskCompletionSource);
                za.c cVar3 = (za.c) this.f16585p;
                ab.d dVar2 = this.f16993d;
                cVar3.getClass();
                cVar3.f37071d = dVar2.f332a.f();
                cVar3.f37072e = true;
                rVar.a(new i0(cVar3, null, null), this.f16991b);
                break;
            case 4:
                this.f16996g = new f(2, this, taskCompletionSource);
                n nVar = (n) this.f16585p;
                rVar.getClass();
                z.h(nVar);
                z.e((String) nVar.f34145c);
                i7 i7Var6 = this.f16991b;
                z.h(i7Var6);
                i7 i7Var7 = rVar.f16760a;
                bc0 bc0Var4 = new bc0(i7Var6, r.f16759b);
                i7Var7.getClass();
                z.e((String) nVar.f34145c);
                ((c) i7Var7.f16515b).q(nVar, new g(i7Var7, bc0Var4, 3));
                break;
            default:
                this.f16996g = new f(2, this, taskCompletionSource);
                String strF2 = this.f16993d.f332a.f();
                u uVar = (u) this.f16585p;
                rVar.getClass();
                z.e(strF2);
                z.h(uVar);
                i7 i7Var8 = this.f16991b;
                z.h(i7Var8);
                i7 i7Var9 = rVar.f16760a;
                bc0 bc0Var5 = new bc0(i7Var8, r.f16759b);
                i7Var9.getClass();
                z.e(strF2);
                i7Var9.r(strF2, new v6(i7Var9, uVar, bc0Var5));
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z
    public final void f() {
        switch (this.f16584o) {
            case 0:
                if (TextUtils.isEmpty(this.f16997h.f16704a)) {
                    p0 p0Var = this.f16997h;
                    String str = (String) this.f16585p;
                    p0Var.getClass();
                    z.e(str);
                    p0Var.f16704a = str;
                }
                ((ab.u) this.f16994e).a(this.f16997h, this.f16993d);
                g(ab.l.a(this.f16997h.f16705b));
                break;
            case 1:
                g(this.f17001m);
                break;
            case 2:
                ab.d dVarN = f.n(this.f16992c, this.f16998i);
                ((ab.u) this.f16994e).a(this.f16997h, dVarN);
                g(new y(dVarN));
                break;
            case 3:
                ab.d dVarN2 = f.n(this.f16992c, this.f16998i);
                ((ab.u) this.f16994e).a(this.f16997h, dVarN2);
                g(new y(dVarN2));
                break;
            case 4:
                g(null);
                break;
            default:
                ((ab.u) this.f16994e).a(this.f16997h, f.n(this.f16992c, this.f16998i));
                g(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(za.c cVar) {
        super(2);
        this.f16584o = 3;
        z.i(cVar, "credential cannot be null");
        this.f16585p = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(2);
        this.f16584o = 2;
        z.i(oVar, "credential cannot be null");
        this.f16585p = oVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(u uVar) {
        super(2);
        this.f16584o = 5;
        this.f16585p = uVar;
    }
}
