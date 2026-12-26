package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ru0 implements w8.b, w8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f12521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f12523f;

    public ru0(Context context, Looper looper, uw0 uw0Var) {
        this.f12518a = 1;
        this.f12523f = new Object();
        this.f12519b = false;
        this.f12520c = false;
        this.f12522e = uw0Var;
        this.f12521d = new ax0(context, looper, this, this, 12800000);
    }

    public synchronized void a(Context context) {
        try {
            if (this.f12519b) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            this.f12523f = applicationContext;
            if (applicationContext == null) {
                this.f12523f = context;
            }
            yl.a((Context) this.f12523f);
            ul ulVar = yl.X4;
            v7.r rVar = v7.r.f34166e;
            this.f12520c = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            if (!((Boolean) rVar.f34169c.a(yl.Nc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                ((Context) this.f12523f).registerReceiver((lg) this.f12521d, intentFilter);
            } else {
                ((Context) this.f12523f).registerReceiver((lg) this.f12521d, intentFilter, 4);
            }
            this.f12519b = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void b(boolean z2) {
        if (this.f12520c == z2) {
            return;
        }
        this.f12520c = z2;
        if (this.f12519b) {
            e(true, z2);
        }
    }

    public void c() {
        synchronized (this.f12523f) {
            try {
                ax0 ax0Var = (ax0) this.f12521d;
                if (ax0Var.q() || ax0Var.r()) {
                    ax0Var.e();
                }
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized void d(Context context, lg lgVar) {
        if (this.f12520c) {
            ((WeakHashMap) this.f12522e).remove(lgVar);
        } else {
            context.unregisterReceiver(lgVar);
        }
    }

    public void e(final boolean z2, final boolean z8) {
        aq0 aq0Var = (aq0) this.f12522e;
        if (z2 && z8) {
            aq0Var.g(new us0(0, this, z2, z8));
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        aq0 aq0Var2 = (aq0) this.f12523f;
        aq0Var2.f6314a.postDelayed(new yo0(4, this, atomicBoolean), 1000L);
        aq0Var.g(new Runnable() { // from class: com.google.android.gms.internal.ads.gs0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                ru0 ru0Var = this.f8376a;
                ru0Var.getClass();
                atomicBoolean.set(false);
                ((u50) ru0Var.f12521d).y(z2, z8);
            }
        });
    }

    @Override // w8.b
    public void onConnected() {
        synchronized (this.f12523f) {
            try {
                if (this.f12520c) {
                    return;
                }
                this.f12520c = true;
                try {
                    dx0 dx0Var = (dx0) ((ax0) this.f12521d).m();
                    yw0 yw0Var = new yw0(1, ((uw0) this.f12522e).b());
                    Parcel parcelG1 = dx0Var.g1();
                    vh.c(parcelG1, yw0Var);
                    dx0Var.G1(parcelG1, 2);
                } catch (Exception unused) {
                } finally {
                    c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        switch (this.f12518a) {
            case 3:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=" + this.f12519b + ", prettyPrintIndent='" + ((String) this.f12521d) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.f12522e) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.f12520c + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((kh.a) this.f12523f) + ')';
            default:
                return super.toString();
        }
    }

    public ru0(Context context, Looper looper, bc1 bc1Var) {
        this.f12518a = 0;
        this.f12521d = new u50((Object) context.getApplicationContext(), 12);
        this.f12522e = bc1Var.r(looper, null);
        this.f12523f = bc1Var.r(Looper.getMainLooper(), null);
    }

    public ru0(int i4) {
        this.f12518a = i4;
        switch (i4) {
            case 4:
                this.f12519b = false;
                this.f12522e = new WeakHashMap();
                this.f12521d = new lg(this, 9);
                break;
            default:
                kh.a aVar = kh.a.f26077a;
                this.f12519b = true;
                this.f12521d = "    ";
                this.f12522e = HandleInvocationsFromAdViewer.KEY_AD_TYPE;
                this.f12520c = true;
                this.f12523f = aVar;
                break;
        }
    }

    public ru0(Context context, String str, sy0 callback, boolean z2, boolean z8) {
        this.f12518a = 2;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(callback, "callback");
        this.f12521d = context;
        this.f12522e = str;
        this.f12523f = callback;
        this.f12519b = z2;
        this.f12520c = z8;
    }

    @Override // w8.c
    public void M(v8.b bVar) {
    }

    @Override // w8.b
    public void m(int i4) {
    }
}
