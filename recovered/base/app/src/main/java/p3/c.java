package p3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import g9.d;
import g9.e;
import g9.h;
import i3.f;
import i3.n;
import i3.o;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.m;
import lf.k6;
import org.json.JSONException;
import org.json.JSONObject;
import p8.g;
import p8.i;
import q9.j0;
import s5.r;
import sg.k;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends o3.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f29622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f29623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f29624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CancellationSignal f29625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final fa.c f29626i;

    public c(Context context) {
        m.f(context, "context");
        this.f29622e = context;
        this.f29626i = new fa.c(this, new Handler(Looper.getMainLooper()), 1);
    }

    public final o c(i iVar) throws l3.b, j3.c {
        Object obj;
        String string;
        i3.c mVar;
        g9.i iVar2 = iVar.E;
        String str = iVar.C;
        String str2 = iVar.f29802a;
        String str3 = iVar.f29807f;
        boolean z2 = true;
        if (str3 != null) {
            m.e(str2, "getId(...)");
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            mVar = new i3.m(str3, bundle, 1);
        } else {
            ca.b bVar = null;
            JSONObject jSONObject = null;
            if (str != null) {
                m.e(str2, "getId(...)");
                String str4 = iVar.f29803b;
                String str5 = str4 != null ? str4 : null;
                String str6 = iVar.f29804c;
                String str7 = str6 != null ? str6 : null;
                String str8 = iVar.f29805d;
                String str9 = str8 != null ? str8 : null;
                String str10 = iVar.D;
                String str11 = str10 != null ? str10 : null;
                Uri uri = iVar.f29806e;
                bVar = new ca.b(str2, str, str5, str9, str7, uri != null ? uri : null, str11);
            } else if (iVar2 != null) {
                e eVar = iVar2.f22162f;
                g9.c cVar = iVar2.f22161e;
                d dVar = iVar2.f22160d;
                LinkedHashMap linkedHashMap = q3.a.f30312a;
                JSONObject jSONObject2 = new JSONObject();
                if (dVar != null) {
                    obj = dVar;
                } else if (cVar != null) {
                    obj = cVar;
                } else {
                    if (eVar == null) {
                        throw new IllegalStateException("No response set.");
                    }
                    obj = eVar;
                }
                if (obj instanceof e) {
                    e eVar2 = (e) obj;
                    h hVar = eVar2.f22148a;
                    m.e(hVar, "getErrorCode(...)");
                    String str12 = eVar2.f22149b;
                    k3.a aVar = (k3.a) q3.a.f30312a.get(hVar);
                    if (aVar == null) {
                        throw new l3.b(new k3.a(26), l.c.h("unknown fido gms exception - ", str12));
                    }
                    if (hVar == h.NOT_ALLOWED_ERR && str12 != null && k.e0(str12, "Unable to get sync account", false)) {
                        throw new j3.c("Passkey retrieval was cancelled by the user.", 0);
                    }
                    throw new l3.b(aVar, str12);
                }
                if (obj instanceof g9.c) {
                    try {
                        j0 j0Var = iVar2.f22159c;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (j0Var != null && j0Var.j().length > 0) {
                                jSONObject3.put("rawId", b9.b.f(j0Var.j()));
                            }
                            String str13 = iVar2.D;
                            if (str13 != null) {
                                jSONObject3.put("authenticatorAttachment", str13);
                            }
                            String str14 = iVar2.f22158b;
                            if (str14 != null && eVar == null) {
                                jSONObject3.put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, str14);
                            }
                            String str15 = iVar2.f22157a;
                            if (str15 != null) {
                                jSONObject3.put("id", str15);
                            }
                            String str16 = "response";
                            if (cVar != null) {
                                jSONObject = cVar.g();
                            } else if (dVar != null) {
                                jSONObject = dVar.g();
                            } else {
                                if (eVar != null) {
                                    try {
                                        jSONObject = new JSONObject();
                                        jSONObject.put("code", eVar.f22148a.f22156a);
                                        String str17 = eVar.f22149b;
                                        if (str17 != null) {
                                            jSONObject.put("message", str17);
                                        }
                                        str16 = "error";
                                    } catch (JSONException e10) {
                                        throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e10);
                                    }
                                }
                                z2 = false;
                            }
                            if (jSONObject != null) {
                                jSONObject3.put(str16, jSONObject);
                            }
                            g9.a aVar2 = iVar2.C;
                            if (aVar2 != null) {
                                jSONObject3.put("clientExtensionResults", aVar2.e());
                            } else if (z2) {
                                jSONObject3.put("clientExtensionResults", new JSONObject());
                            }
                            string = jSONObject3.toString();
                            m.e(string, "toJson(...)");
                        } catch (JSONException e11) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e11);
                        }
                    } catch (Throwable th2) {
                        throw new j3.c("The PublicKeyCredential response json had an unexpected exception when parsing: " + th2.getMessage(), 3);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(obj.getClass().getName()));
                    string = jSONObject2.toString();
                    m.e(string, "toString(...)");
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", string);
                mVar = new i3.m(string, bundle2, 2);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
            }
            mVar = bVar;
        }
        if (mVar != null) {
            return new o(mVar);
        }
        throw new j3.c("When attempting to convert get response, null credential found", 3);
    }

    public final f d() {
        f fVar = this.f29623f;
        if (fVar != null) {
            return fVar;
        }
        m.l("callback");
        throw null;
    }

    public final Executor e() {
        Executor executor = this.f29624g;
        if (executor != null) {
            return executor;
        }
        m.l("executor");
        throw null;
    }

    public final void f(n request, CancellationSignal cancellationSignal, Executor executor, f callback) {
        m.f(request, "request");
        m.f(callback, "callback");
        m.f(executor, "executor");
        this.f29625h = cancellationSignal;
        this.f29623f = callback;
        this.f29624g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (n3.h.a(cancellationSignal)) {
            return;
        }
        Context context = this.f29622e;
        m.f(context, "context");
        p8.f fVar = new p8.f(false);
        p8.b bVarE = p8.c.e();
        bVarE.f29780a = false;
        p8.c cVarA = bVarE.a();
        p8.e eVar = new p8.e(null, false, null);
        p8.d dVar = new p8.d(false, null);
        PackageManager packageManager = context.getPackageManager();
        m.e(packageManager, "getPackageManager(...)");
        int i4 = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        p8.c cVarA2 = cVarA;
        for (ca.a aVar : request.f23627a) {
            if (aVar instanceof ca.a) {
                p8.b bVarE2 = p8.c.e();
                bVarE2.f29782c = false;
                String str = aVar.f3080d;
                z.e(str);
                bVarE2.f29781b = str;
                bVarE2.f29780a = true;
                cVarA2 = bVarE2.a();
            }
        }
        z.h(cVarA2);
        l9.c cVarL = r.l(context);
        p8.b bVarE3 = p8.c.e();
        bVarE3.f29780a = false;
        bVarE3.a();
        g gVar = new g(fVar, cVarA2, cVarL.H, false, 0, eVar, dVar, false);
        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
        mVarD.f6018a = new v8.d[]{new v8.d("auth_api_credentials_begin_sign_in", 8L)};
        mVarD.f6021d = new xc.c(cVarL, gVar);
        mVarD.f6019b = false;
        mVarD.f6020c = 1553;
        cVarL.c(0, mVarD.c()).addOnSuccessListener(new b7.b(new k6(4, cancellationSignal, this), 25)).addOnFailureListener(new bb.r(7, this, cancellationSignal));
    }
}
