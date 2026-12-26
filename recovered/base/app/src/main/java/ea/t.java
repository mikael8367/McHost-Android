package ea;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IInterface;
import android.util.Log;
import androidx.lifecycle.a0;
import cf.c1;
import com.google.android.gms.internal.ads.yo0;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s9.c f20811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f20812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20813c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Intent f20817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f20818h;
    public androidx.room.o j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IInterface f20820k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f20814d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f20815e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f20819i = new s(this, 0);

    public t(Context context, String str, Intent intent, p pVar) {
        this.f20812b = context;
        this.f20813c = str;
        this.f20817g = intent;
        this.f20818h = pVar;
        this.f20811a = c1.s(new r(str, 0));
    }

    public final void a(Runnable runnable) {
        c(new yo0(20, this, runnable));
    }

    public final void b() {
        for (f fVar : this.f20815e) {
            fVar.getClass();
            Log.i("HsdpClientImpl", "HSDP bound service disconnected");
            ((Handler) fVar.f20773b.f20811a.zza()).post(new a0(fVar, 8));
        }
    }

    public final void c(Runnable runnable) {
        ((Handler) this.f20811a.zza()).post(new c9.a(3, runnable));
    }
}
