package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class km extends k8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9859a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9861c;

    public km(lm lmVar, String str) {
        this.f9860b = str;
        Objects.requireNonNull(lmVar);
        this.f9861c = lmVar;
    }

    @Override // k8.a
    public final void a(String str) {
        int i4 = this.f9859a;
        String str2 = this.f9860b;
        Object obj = this.f9861c;
        switch (i4) {
            case 0:
                int i10 = z7.z.f37050b;
                a8.m.f("Failed to generate query info for Custom Tab error: ".concat(String.valueOf(str)));
                try {
                    lm lmVar = (lm) obj;
                    lmVar.f10257g.a(lmVar.b(str2, str).toString());
                } catch (JSONException e10) {
                    a8.m.d("Error creating PACT Error Response JSON: ", e10);
                    return;
                }
                break;
            default:
                h8.a aVar = (h8.a) obj;
                int i11 = z7.z.f37050b;
                a8.m.f("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
                String strConcat = ((Boolean) hn.f8701c.o()).booleanValue() ? ",\"as\":".concat(aVar.f23136k.b().toString()) : "";
                Locale locale = Locale.getDefault();
                ob obVar = hn.f8703e;
                String str3 = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"error\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str2, str, Long.valueOf(((Boolean) obVar.o()).booleanValue() ? ((Long) hn.f8706h.o()).longValue() : 0L), strConcat);
                if (((Boolean) obVar.o()).booleanValue()) {
                    try {
                        aVar.f23134h.execute(new yo0(23, this, str3));
                    } catch (RuntimeException e11) {
                        u7.k.C.f33314h.e("TaggingLibraryJsInterface.getQueryInfo.onFailure", e11);
                    }
                } else {
                    aVar.f23128b.evaluateJavascript(str3, null);
                }
                if (((Boolean) hn.f8701c.o()).booleanValue() && ((Boolean) hn.f8702d.o()).booleanValue()) {
                    h8.p pVar = aVar.f23137l;
                    pVar.getClass();
                    pVar.f23188b.execute(new h8.o(pVar, 0));
                    break;
                }
                break;
        }
    }

    @Override // k8.a
    public final void b(r8.i iVar) {
        String str;
        int i4 = this.f9859a;
        Object obj = this.f9861c;
        String str2 = this.f9860b;
        switch (i4) {
            case 0:
                try {
                    lm lmVar = (lm) obj;
                    lmVar.f10257g.a(lmVar.c(str2, ((b4.s) iVar.f31512a).f1983a).toString());
                } catch (JSONException e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error creating PACT Signal Response JSON: ", e10);
                    return;
                }
                break;
            default:
                h8.a aVar = (h8.a) obj;
                String str3 = ((b4.s) iVar.f31512a).f1983a;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paw_id", str2);
                    if (((Boolean) hn.f8701c.o()).booleanValue()) {
                        jSONObject.put("as", aVar.f23136k.b());
                    }
                    jSONObject.put("sdk_ttl_ms", ((Boolean) hn.f8703e.o()).booleanValue() ? ((Long) hn.f8706h.o()).longValue() : 0L);
                    jSONObject.put("signal", str3);
                    str = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", jSONObject);
                } catch (JSONException unused) {
                    str = String.format(Locale.getDefault(), "window.postMessage({\"paw_id\":\"%1$s\",\"signal\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str2, ((b4.s) iVar.f31512a).f1983a, Long.valueOf(((Boolean) hn.f8703e.o()).booleanValue() ? ((Long) hn.f8706h.o()).longValue() : 0L), ((Boolean) hn.f8701c.o()).booleanValue() ? ",\"as\":".concat(aVar.f23136k.b().toString()) : "");
                }
                if (((Boolean) hn.f8703e.o()).booleanValue()) {
                    try {
                        aVar.f23134h.execute(new cr0(19, this, str));
                    } catch (RuntimeException e11) {
                        u7.k.C.f33314h.e("TaggingLibraryJsInterface.getQueryInfo.onSuccess", e11);
                    }
                } else {
                    aVar.f23128b.evaluateJavascript(str, null);
                }
                if (((Boolean) hn.f8701c.o()).booleanValue() && ((Boolean) hn.f8702d.o()).booleanValue()) {
                    h8.p pVar = aVar.f23137l;
                    pVar.getClass();
                    pVar.f23188b.execute(new h8.o(pVar, 0));
                    break;
                }
                break;
        }
    }

    public km(h8.a aVar, String str) {
        this.f9860b = str;
        this.f9861c = aVar;
    }
}
