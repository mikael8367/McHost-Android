package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f10251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h8.q f10252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h8.b f10253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xe0 f10254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f10255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public jm f10256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p.m f10257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f10259i = 0;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public JSONArray f10260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f10261l;

    public lm(ScheduledExecutorService scheduledExecutorService, h8.q qVar, h8.b bVar, xe0 xe0Var) {
        this.f10251a = scheduledExecutorService;
        this.f10252b = qVar;
        this.f10253c = bVar;
        this.f10254d = xe0Var;
    }

    public final void a(String str) {
        try {
            p.m mVar = this.f10257g;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsppack", true);
            jSONObject.put("fpt", new Date(this.j).toString());
            e(jSONObject);
            if (((Boolean) hn.f8701c.o()).booleanValue()) {
                jSONObject.put("as", this.f10253c.b());
            }
            mVar.a(jSONObject.toString());
            km kmVar = new km(this, str);
            if (((Boolean) hn.f8703e.o()).booleanValue()) {
                this.f10252b.a(this.f10257g, kmVar);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            r8.i.d(this.f10261l, new p7.f((p7.e) new p7.e(2).k(bundle)), kmVar);
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Error creating JSON: ", e10);
        }
    }

    public final JSONObject b(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("error", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) hn.f8703e.o()).booleanValue() ? ((Long) hn.f8706h.o()).longValue() : 0L);
        e(jSONObject);
        if (((Boolean) hn.f8701c.o()).booleanValue()) {
            jSONObject.put("as", this.f10253c.b());
        }
        return jSONObject;
    }

    public final JSONObject c(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("signal", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) hn.f8703e.o()).booleanValue() ? ((Long) hn.f8706h.o()).longValue() : 0L);
        e(jSONObject);
        if (((Boolean) hn.f8701c.o()).booleanValue()) {
            jSONObject.put("as", this.f10253c.b());
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        if (((java.lang.Boolean) v7.r.f34166e.f34169c.a(com.google.android.gms.internal.ads.yl.Eb)).booleanValue() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.jm r0 = r7.f10256f
            if (r0 != 0) goto Lc
            int r0 = z7.z.f37050b
            java.lang.String r0 = "PACT callback is not present, please initialize the PawCustomTabsImpl."
            a8.m.c(r0)
            return
        Lc:
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f9428a
            boolean r0 = r0.get()
            if (r0 == 0) goto L15
            return
        L15:
            java.lang.String r0 = r7.f10258h
            if (r0 == 0) goto L96
            p.m r0 = r7.f10257g
            if (r0 == 0) goto L96
            java.util.concurrent.ScheduledExecutorService r0 = r7.f10251a
            if (r0 == 0) goto L96
            long r1 = r7.f10259i
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2a
            goto L3c
        L2a:
            u7.k r1 = u7.k.C
            b9.a r1 = r1.f33316k
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = r7.f10259i
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L3c
            goto L4e
        L3c:
            com.google.android.gms.internal.ads.ul r1 = com.google.android.gms.internal.ads.yl.Eb
            v7.r r2 = v7.r.f34166e
            com.google.android.gms.internal.ads.wl r2 = r2.f34169c
            java.lang.Object r1 = r2.a(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L96
        L4e:
            p.m r1 = r7.f10257g
            java.lang.String r2 = r7.f10258h
            android.net.Uri r2 = android.net.Uri.parse(r2)
            r1.getClass()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            p.f r4 = r1.f29542c
            b.d r1 = r1.f29541b
            android.os.Bundle r5 = new android.os.Bundle     // Catch: android.os.RemoteException -> L7e
            r5.<init>()     // Catch: android.os.RemoteException -> L7e
            boolean r6 = r5.isEmpty()     // Catch: android.os.RemoteException -> L7e
            if (r6 == 0) goto L6e
            r5 = 0
        L6e:
            if (r5 == 0) goto L79
            r3.putAll(r5)     // Catch: android.os.RemoteException -> L7e
            b.b r1 = (b.b) r1     // Catch: android.os.RemoteException -> L7e
            r1.i0(r4, r2, r3)     // Catch: android.os.RemoteException -> L7e
            goto L7e
        L79:
            b.b r1 = (b.b) r1     // Catch: android.os.RemoteException -> L7e
            r1.Z(r4, r2)     // Catch: android.os.RemoteException -> L7e
        L7e:
            com.google.android.gms.internal.ads.g r1 = r7.f10255e
            com.google.android.gms.internal.ads.ul r2 = com.google.android.gms.internal.ads.yl.Fb
            v7.r r3 = v7.r.f34166e
            com.google.android.gms.internal.ads.wl r3 = r3.f34169c
            java.lang.Object r2 = r3.a(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.schedule(r1, r2, r4)
            return
        L96:
            java.lang.String r0 = "PACT max retry connection duration timed out"
            z7.z.k(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.lm.d():void");
    }

    public final void e(JSONObject jSONObject) {
        try {
            if (this.f10260k == null) {
                this.f10260k = new JSONArray((String) v7.r.f34166e.f34169c.a(yl.Hb));
            }
            jSONObject.put("eids", this.f10260k);
        } catch (JSONException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Error fetching the PACT active eids JSON: ", e10);
        }
    }
}
