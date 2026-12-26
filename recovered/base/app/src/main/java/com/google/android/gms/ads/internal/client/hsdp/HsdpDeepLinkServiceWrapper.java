package com.google.android.gms.ads.internal.client.hsdp;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.room.n0;
import cf.nh;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.ev;
import com.google.android.gms.internal.ads.yl;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import e9.a;
import ea.f;
import ea.m;
import ea.u;
import ea.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import s9.c;
import v7.r;
import w7.b;
import w7.e;
import w7.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class HsdpDeepLinkServiceWrapper extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ev f5893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ev f5894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ea.b f5895c;

    public HsdpDeepLinkServiceWrapper() {
        super("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
    }

    @Override // w7.c
    public void endSession(a aVar, String str) {
        Throwable th2;
        Context context;
        try {
            context = (Context) e9.b.G1(aVar);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.f5895c == null) {
                        this.f5895c = HsdpDeepLinkServiceFactory.create(context);
                    }
                    ((m) this.f5895c).c(str);
                } catch (Throwable th3) {
                    th2 = th3;
                    i4(context, th2, "endSession");
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            context = null;
        }
    }

    public final void i4(Context context, Throwable th2, String str) {
        if (context == null) {
            a8.m.d("Context is null, unable to report exception for method: ".concat(str), th2);
            return;
        }
        if (((Boolean) r.f34166e.f34169c.a(yl.Re)).booleanValue()) {
            if (this.f5894b == null) {
                this.f5894b = dv.e(context);
            }
            this.f5894b.b("HsdpDeepLinkServiceWrapperUnsampled.".concat(str), th2);
        } else {
            if (this.f5893a == null) {
                this.f5893a = dv.a(context);
            }
            this.f5893a.b("HsdpDeepLinkServiceWrapper.".concat(str), th2);
        }
    }

    @Override // w7.c
    public void open(a aVar, String str, String str2, Bundle bundle, boolean z2, g gVar) {
        Throwable th2;
        Context context;
        try {
            context = (Context) e9.b.G1(aVar);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.f5895c == null) {
                        this.f5895c = HsdpDeepLinkServiceFactory.create(context);
                    }
                    ea.b bVar = this.f5895c;
                    HashMap mapQ = nh.q(bundle);
                    if (str2 == null) {
                        str2 = "";
                    }
                    ((m) bVar).e(str, str2, new n6.a(this, gVar), mapQ, z2);
                } catch (Throwable th3) {
                    th2 = th3;
                    i4(context, th2, "open");
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            context = null;
        }
    }

    @Override // w7.c
    public void prewarm(a aVar, List<Bundle> list, e eVar) {
        Throwable th2;
        Context context = null;
        try {
            Context context2 = (Context) e9.b.G1(aVar);
            if (context2 == null) {
                return;
            }
            try {
                if (this.f5895c == null) {
                    this.f5895c = HsdpDeepLinkServiceFactory.create(context2);
                }
                ea.b bVar = this.f5895c;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (Bundle bundle : list) {
                        String string = bundle.getString("targetPackage");
                        if (!TextUtils.isEmpty(string)) {
                            IBinder binder = bundle.getBinder("window_token");
                            String string2 = bundle.getString("referrer");
                            HashMap mapQ = nh.q(bundle.getBundle("extra_query_params"));
                            if (Collections.EMPTY_MAP == null) {
                                throw new NullPointerException("Null extraQueryParams");
                            }
                            if (string == null) {
                                throw new NullPointerException("Null targetAppPackageName");
                            }
                            if (string2 == null) {
                                string2 = null;
                            }
                            if (binder == null) {
                                binder = null;
                            }
                            if (string2 == null) {
                                StringBuilder sb2 = new StringBuilder();
                                if (string2 == null) {
                                    sb2.append(" referrer");
                                }
                                throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                            }
                            arrayList.add(new u(string, string2, mapQ, binder));
                        }
                    }
                }
                oj.a aVar2 = new oj.a(14, this, eVar);
                f fVar = (f) ((y) ((c) ((m) bVar).f20797f).zza());
                fVar.getClass();
                fVar.f20773b.a(new n0(8, fVar, arrayList, aVar2));
            } catch (Throwable th3) {
                th2 = th3;
                context = context2;
                i4(context, th2, "prewarm");
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }
}
