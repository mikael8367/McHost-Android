package q5;

import af.x2;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.util.Base64;
import android.util.JsonWriter;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import androidx.work.impl.WorkDatabase;
import cf.n5;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.internal.ads.aa0;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.bp1;
import com.google.android.gms.internal.ads.dl0;
import com.google.android.gms.internal.ads.ja1;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.ps0;
import com.google.android.gms.internal.ads.tv0;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.wb1;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.unity3d.ads.metadata.MediationMetaData;
import d0.z1;
import df.b3;
import f0.k1;
import f0.t;
import g4.c0;
import hb.e0;
import hb.r;
import hb.s;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.TimeoutException;
import java.util.logging.Logger;
import kb.a2;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements WebMessageListenerBoundaryInterface, a8.i, OnFailureListener, f0.m, q6.h, fb.b, gb.a, g.b, ja1, i3.f, com.google.android.gms.common.api.internal.k, h5.e, m.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f30337b;

    public /* synthetic */ j(int i4, boolean z2) {
        this.f30336a = i4;
    }

    public static String r(Bundle bundle, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put(MediationMetaData.KEY_NAME, str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // h5.e
    public String I() {
        return ((j5.e) this.f30337b).f24836b;
    }

    @Override // i3.f
    public void a(Object obj) {
        j3.a e10 = (j3.a) obj;
        kotlin.jvm.internal.m.f(e10, "e");
        ug.m mVar = (ug.m) this.f30337b;
        if (mVar.isActive()) {
            mVar.resumeWith(n5.i(e10));
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        switch (this.f30336a) {
            case 22:
                GetCredentialRequest getCredentialRequest = (GetCredentialRequest) this.f30337b;
                i9.f fVar = new i9.f(1, (TaskCompletionSource) obj2);
                i9.d dVar = (i9.d) ((i9.e) obj).m();
                com.google.android.gms.common.api.f fVar2 = new com.google.android.gms.common.api.f(new com.google.android.gms.common.api.g(-1, -1, 0, true), false);
                fVar2.f5946c = false;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.identitycredentials.internal.IIdentityCredentialService");
                int i4 = r9.a.f31513a;
                parcelObtain.writeStrongBinder(fVar);
                r9.a.b(parcelObtain, getCredentialRequest);
                r9.a.b(parcelObtain, fVar2);
                ((i9.b) dVar).m(parcelObtain, 1);
                break;
            default:
                l9.a aVar = new l9.a(1, (TaskCompletionSource) obj2);
                l9.k kVar = (l9.k) ((l9.j) obj).m();
                AuthorizationRequest authorizationRequest = (AuthorizationRequest) this.f30337b;
                Parcel parcelM = kVar.M();
                int i10 = l9.g.f26552a;
                parcelM.writeStrongBinder(aVar);
                l9.g.c(parcelM, authorizationRequest);
                kVar.Z(parcelM, 1);
                break;
        }
    }

    @Override // f0.m
    public boolean b(long j, t tVar) {
        z1 z1Var;
        k1 k1Var = (k1) this.f30337b;
        if (k1Var.i().f21872a.f79a.length() == 0 || (z1Var = k1Var.f21364d) == null || z1Var.d() == null) {
            return false;
        }
        b1.k kVar = k1Var.j;
        if (kVar != null) {
            kVar.a();
        }
        k1Var.f21371l = j;
        k1Var.f21376q = -1;
        k1Var.f(true);
        k1.a(k1Var, k1Var.i(), k1Var.f21371l, true, false, tVar, false);
        return true;
    }

    @Override // gb.a
    public void c(r rVar) {
        this.f30337b = rVar;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }

    @Override // fb.b
    public void d(Bundle bundle, String str) {
        r rVar = (r) this.f30337b;
        if (rVar != null) {
            try {
                String str2 = "$A$:" + r(bundle, str);
                s sVar = rVar.f23318a;
                sVar.f23332o.f23721a.b(new hb.p(sVar, System.currentTimeMillis() - sVar.f23322d, str2));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    @Override // a8.i
    public void e(JsonWriter jsonWriter) throws IOException {
        Object obj = a8.j.f298b;
        jsonWriter.name("params").beginObject();
        byte[] bArr = (byte[]) this.f30337b;
        int length = bArr.length;
        String strEncodeToString = Base64.encodeToString(bArr, 0);
        if (length < 10000) {
            jsonWriter.name("body").value(strEncodeToString);
        } else {
            String strD = a8.f.d(strEncodeToString, "MD5");
            if (strD != null) {
                jsonWriter.name("bodydigest").value(strD);
            }
        }
        jsonWriter.name("bodylength").value(length);
        jsonWriter.endObject();
    }

    @Override // q6.h
    public Object f(e6.h hVar) {
        return xg.k.o(new b3(((f6.l) this.f30337b).C, 1), hVar);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        aa0 aa0Var = (aa0) this.f30337b;
        String message = th2.getMessage();
        synchronized (aa0Var) {
            aa0Var.v1(new wb1(message, 7));
        }
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // f0.m
    public boolean i(long j, t tVar) {
        z1 z1Var;
        k1 k1Var = (k1) this.f30337b;
        if (k1Var.i().f21872a.f79a.length() == 0 || (z1Var = k1Var.f21364d) == null || z1Var.d() == null) {
            return false;
        }
        k1.a(k1Var, k1Var.i(), j, false, false, tVar, false);
        return true;
    }

    public JSONObject j(View view) {
        int currentModeType;
        JSONObject jSONObjectA = oe.b.a(0, 0, 0, 0);
        UiModeManager uiModeManager = f9.f.D;
        try {
            jSONObjectA.put("noOutputDevice", oe.a.f28634a[t.f.d((uiModeManager == null || (currentModeType = uiModeManager.getCurrentModeType()) == 1 || currentModeType != 4) ? 2 : a2.f25546e)] == 1);
            return jSONObjectA;
        } catch (JSONException e10) {
            Log.e("OMIDLIB", "Error with setting output device status", e10);
            return jSONObjectA;
        }
    }

    @Override // h5.e
    public void k(h5.d dVar) {
        j5.e eVar = (j5.e) this.f30337b;
        int length = eVar.f24832d.length;
        for (int i4 = 1; i4 < length; i4++) {
            int i10 = eVar.f24832d[i4];
            if (i10 == 1) {
                dVar.e(i4, eVar.f24833e[i4]);
            } else if (i10 == 2) {
                dVar.b(i4, eVar.f24834f[i4]);
            } else if (i10 == 3) {
                String str = eVar.C[i4];
                kotlin.jvm.internal.m.c(str);
                dVar.o(i4, str);
            } else if (i10 == 4) {
                byte[] bArr = eVar.D[i4];
                kotlin.jvm.internal.m.c(bArr);
                dVar.H(i4, bArr);
            } else if (i10 == 5) {
                dVar.f(i4);
            }
        }
    }

    public void l(Object obj, Object obj2) {
        q.p pVar = (q.p) this.f30337b;
        int iD = pVar.d(obj);
        boolean z2 = iD < 0;
        Object obj3 = z2 ? null : pVar.f30105c[iD];
        if (obj3 != null) {
            if (obj3 instanceof q.q) {
                ((q.q) obj3).a(obj2);
            } else if (obj3 != obj2) {
                q.q qVar = new q.q();
                qVar.a(obj3);
                qVar.a(obj2);
                obj2 = qVar;
            }
            obj2 = obj3;
        }
        if (!z2) {
            pVar.f30105c[iD] = obj2;
            return;
        }
        int i4 = ~iD;
        pVar.f30104b[i4] = obj;
        pVar.f30105c[i4] = obj2;
    }

    public h6.f m() {
        h6.b bVarQ;
        z zVar = (z) this.f30337b;
        h6.d dVar = (h6.d) zVar.f6059d;
        synchronized (dVar) {
            zVar.d(true);
            bVarQ = dVar.Q(((h6.a) zVar.f6057b).f23103a);
        }
        if (bVarQ != null) {
            return new h6.f(bVarQ);
        }
        return null;
    }

    public void n() {
        ((g4.o) this.f30337b).D.M();
    }

    public void o(com.google.android.gms.internal.consent_sdk.d dVar, Thread thread, Throwable th2) {
        hb.n nVar = (hb.n) this.f30337b;
        synchronized (nVar) {
            try {
                String str = "Handling uncaught exception \"" + th2 + "\" from thread " + thread.getName();
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                x2.m();
                try {
                    e0.a(nVar.f23297e.f23721a.b(new hb.l(nVar, System.currentTimeMillis(), th2, thread, dVar)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                } catch (Exception e10) {
                    Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e10);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // g.b
    public void onActivityResult(Object obj) {
        g.a aVar = (g.a) obj;
        c0 c0Var = (c0) this.f30337b;
        g4.z zVar = (g4.z) c0Var.C.pollFirst();
        if (zVar == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = zVar.f22056a;
        int i4 = zVar.f22057b;
        g4.m mVarD = c0Var.f21927c.d(str);
        if (mVarD != null) {
            mVarD.o(i4, aVar.f21787a, aVar.f21788b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        long j;
        if (exc instanceof ra.g) {
            j0 j0Var = ab.f.f340e;
            j0Var.r("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            ab.f fVar = (ab.f) ((ka1) this.f30337b).f9772c;
            int i4 = (int) fVar.f342b;
            if (i4 == 30 || i4 == 60 || i4 == 120 || i4 == 240 || i4 == 480) {
                j = 2 * fVar.f342b;
            } else {
                j = i4 != 960 ? 30L : 960L;
            }
            fVar.f342b = j;
            fVar.f341a = (fVar.f342b * 1000) + System.currentTimeMillis();
            j0Var.r(com.google.android.recaptcha.internal.a.j(fVar.f341a, "Scheduling refresh for "), new Object[0]);
            fVar.f343c.postDelayed(fVar.f344d, fVar.f342b * 1000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x008b  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0 A[RETURN] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z2, InvocationHandler invocationHandler2) {
        ja.c cVar;
        ja.c cVar2;
        bc0 bc0Var;
        int i4;
        String str;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) we.c.g(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        n6.a[] aVarArr = new n6.a[ports.length];
        for (int i10 = 0; i10 < ports.length; i10++) {
            InvocationHandler invocationHandler3 = ports[i10];
            n6.a aVar = new n6.a(3, false);
            aVar.f28395b = (WebMessagePortBoundaryInterface) we.c.g(WebMessagePortBoundaryInterface.class, invocationHandler3);
            aVarArr[i10] = aVar;
        }
        if (n.f30344d.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) we.c.g(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    cVar2 = null;
                } else {
                    cVar = new ja.c(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
                }
                if (cVar2 != null) {
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) we.c.g(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                    bc0Var = (bc0) ((ps0) this.f30337b).f11737b;
                    i4 = cVar2.f24908a;
                    if (i4 != 0) {
                        StringBuilder sb2 = new StringBuilder("Wrong data accessor type detected. ");
                        if (i4 != 0) {
                            str = "String";
                        } else if (i4 != 1) {
                            str = "Unknown";
                        } else {
                            str = "ArrayBuffer";
                        }
                        throw new IllegalStateException(a4.a.j(sb2, str, " expected, but got ", "String"));
                    }
                    String str2 = cVar2.f24909b;
                    bc0Var.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        ((tv0) bc0Var.f6536c).b(jSONObject.getString("method"), jSONObject.getJSONObject("data"));
                        return;
                    } catch (JSONException e10) {
                        bp1.r("Error parsing JS message", e10);
                        return;
                    }
                }
            }
            cVar = new ja.c(webMessagePayloadBoundaryInterface.getAsString());
        } else {
            cVar = new ja.c(webMessageBoundaryInterface.getData());
        }
        cVar2 = cVar;
        if (cVar2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface2 = (JsReplyProxyBoundaryInterface) we.c.g(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            bc0Var = (bc0) ((ps0) this.f30337b).f11737b;
            i4 = cVar2.f24908a;
            if (i4 != 0) {
                String str3 = cVar2.f24909b;
                bc0Var.getClass();
                JSONObject jSONObject2 = new JSONObject(str3);
                ((tv0) bc0Var.f6536c).b(jSONObject2.getString("method"), jSONObject2.getJSONObject("data"));
                return;
            }
            StringBuilder sb3 = new StringBuilder("Wrong data accessor type detected. ");
            if (i4 != 0) {
                str = "String";
            } else if (i4 != 1) {
                str = "Unknown";
            } else {
                str = "ArrayBuffer";
            }
            throw new IllegalStateException(a4.a.j(sb3, str, " expected, but got ", "String"));
        }
    }

    @Override // i3.f
    public void onResult(Object obj) {
        ug.m mVar = (ug.m) this.f30337b;
        if (mVar.isActive()) {
            mVar.resumeWith(vf.r.f34459a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean p(Object obj, Object obj2) {
        boolean z2;
        int i4;
        q.q qVar;
        int iNumberOfTrailingZeros;
        q.p pVar = (q.p) this.f30337b;
        Object objE = pVar.e(obj);
        boolean z8 = false;
        if (objE == null) {
            return false;
        }
        int i10 = 1;
        if (!(objE instanceof q.q)) {
            if (!objE.equals(obj2)) {
                return false;
            }
            pVar.g(obj);
            return true;
        }
        q.q qVar2 = (q.q) objE;
        int iHashCode = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 & 127;
        int i13 = qVar2.f30111c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = qVar2.f30109a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            z2 = z8;
            q.q qVar3 = qVar2;
            long j = (((-i17) >> 63) & (jArr[i16 + i10] << (64 - i17))) | (jArr[i16] >>> i17);
            long j10 = (((long) i12) * 72340172838076673L) ^ j;
            long j11 = -9187201950435737472L;
            long j12 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L);
            while (j12 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i14) & i13;
                i4 = i10;
                long j13 = j11;
                qVar = qVar3;
                if (kotlin.jvm.internal.m.a(qVar.f30110b[iNumberOfTrailingZeros], obj2)) {
                    break loop0;
                }
                j12 &= j12 - 1;
                qVar3 = qVar;
                i10 = i4;
                j11 = j13;
            }
            i4 = i10;
            qVar = qVar3;
            if ((j & ((~j) << 6) & j11) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            qVar2 = qVar;
            z8 = z2;
            i10 = i4;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0 ? i4 : z2;
        if (z10 != 0) {
            qVar.h(iNumberOfTrailingZeros);
        }
        if (z10 != 0 && qVar.g()) {
            pVar.g(obj);
        }
        return z10;
    }

    public void q(Object obj) {
        long[] jArr;
        long[] jArr2;
        long j;
        char c10;
        long j10;
        int i4;
        boolean zG;
        long[] jArr3;
        q.p pVar = (q.p) this.f30337b;
        long[] jArr4 = pVar.f30103a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j11 = jArr4[i10];
            char c11 = 7;
            long j12 = -9187201950435737472L;
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j11 & 255) < 128) {
                        int i14 = (i10 << 3) + i13;
                        c10 = c11;
                        Object obj2 = pVar.f30104b[i14];
                        Object obj3 = pVar.f30105c[i14];
                        j10 = j12;
                        if (obj3 instanceof q.q) {
                            q.q qVar = (q.q) obj3;
                            Object[] objArr = qVar.f30110b;
                            long[] jArr5 = qVar.f30109a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                j = j11;
                                int i15 = i11;
                                int i16 = 0;
                                while (true) {
                                    long j13 = jArr5[i16];
                                    Object[] objArr2 = objArr;
                                    long[] jArr6 = jArr5;
                                    if ((((~j13) << c10) & j13 & j10) != j10) {
                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                        int i18 = 0;
                                        while (i18 < i17) {
                                            if ((j13 & 255) < 128) {
                                                int i19 = (i16 << 3) + i18;
                                                jArr3 = jArr4;
                                                if (objArr2[i19] == obj) {
                                                    qVar.h(i19);
                                                }
                                            } else {
                                                jArr3 = jArr4;
                                            }
                                            j13 >>= i15;
                                            i18++;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i17 != i15) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i16 == length2) {
                                        break;
                                    }
                                    i16++;
                                    objArr = objArr2;
                                    jArr5 = jArr6;
                                    jArr4 = jArr2;
                                    i15 = 8;
                                }
                            } else {
                                jArr2 = jArr4;
                                j = j11;
                            }
                            zG = qVar.g();
                        } else {
                            jArr2 = jArr4;
                            j = j11;
                            kotlin.jvm.internal.m.d(obj3, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$1");
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            pVar.h(i14);
                        }
                        i4 = 8;
                    } else {
                        jArr2 = jArr4;
                        j = j11;
                        c10 = c11;
                        j10 = j12;
                        i4 = i11;
                    }
                    j11 = j >> i4;
                    i13++;
                    i11 = i4;
                    c11 = c10;
                    j12 = j10;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                if (i12 != i11) {
                    return;
                }
            } else {
                jArr = jArr4;
            }
            if (i10 == length) {
                return;
            }
            i10++;
            jArr4 = jArr;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        aa0 aa0Var = (aa0) this.f30337b;
        h8.m mVar = (h8.m) obj;
        synchronized (aa0Var) {
            aa0Var.v1(new dl0(mVar, 21));
        }
    }

    public j(com.google.android.gms.common.api.internal.j jVar, com.google.android.gms.common.api.internal.i iVar) {
        this.f30336a = 7;
        this.f30337b = jVar;
    }

    public /* synthetic */ j(Object obj, int i4) {
        this.f30336a = i4;
        this.f30337b = obj;
    }

    public /* synthetic */ j(l9.m mVar, AuthorizationRequest authorizationRequest) {
        this.f30336a = 25;
        this.f30337b = authorizationRequest;
    }

    public j(String str) {
        this.f30336a = 14;
        this.f30337b = Logger.getLogger(str);
    }

    public j(WorkDatabase workDatabase) {
        this.f30336a = 5;
        kotlin.jvm.internal.m.f(workDatabase, "workDatabase");
        this.f30337b = workDatabase;
    }

    public j(int i4) {
        Object bVar;
        this.f30336a = i4;
        switch (i4) {
            case 11:
                if (Build.VERSION.SDK_INT >= 28) {
                    bVar = new zb.d(15);
                } else {
                    bVar = new oc.b(16);
                }
                this.f30337b = bVar;
                break;
            case 21:
                this.f30337b = null;
                break;
            case 29:
                long[] jArr = q.s.f30115a;
                this.f30337b = new q.p();
                break;
            default:
                this.f30337b = ce.a.f3170e;
                break;
        }
    }

    public j(m.n nVar) {
        this.f30336a = 8;
        this.f30337b = new j7(nVar);
    }

    @Override // f0.m
    public void h() {
    }

    public j(ra.e eVar) {
        this.f30336a = 4;
        eVar.a();
        Context context = eVar.f31526a;
        ab.f fVar = new ab.f();
        ab.f.f340e.r("Initializing TokenRefresher", new Object[0]);
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        handlerThread.start();
        tx0 tx0Var = new tx0(handlerThread.getLooper(), 1, false);
        Looper.getMainLooper();
        fVar.f343c = tx0Var;
        eVar.a();
        fVar.f344d = new ka1(fVar, eVar.f31527b);
        this.f30337b = fVar;
        com.google.android.gms.common.api.internal.c.b((Application) context.getApplicationContext());
        com.google.android.gms.common.api.internal.c.f5979e.a(new ab.q(this, 0));
    }
}
