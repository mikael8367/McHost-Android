package i5;

import af.y;
import android.content.Context;
import cf.j5;
import com.google.android.gms.internal.ads.sy0;
import kotlin.jvm.internal.m;
import vf.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements h5.c {
    public boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sy0 f23655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f23656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f23658f;

    public h(Context context, String str, sy0 callback, boolean z2, boolean z8) {
        m.f(context, "context");
        m.f(callback, "callback");
        this.f23653a = context;
        this.f23654b = str;
        this.f23655c = callback;
        this.f23656d = z2;
        this.f23657e = z8;
        this.f23658f = j5.z(new y(this, 25));
    }

    @Override // h5.c
    public final h5.a M() {
        return ((g) this.f23658f.getValue()).k(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        k kVar = this.f23658f;
        if (kVar.a()) {
            ((g) kVar.getValue()).close();
        }
    }

    @Override // h5.c
    public final String getDatabaseName() {
        return this.f23654b;
    }

    @Override // h5.c
    public final void setWriteAheadLoggingEnabled(boolean z2) {
        k kVar = this.f23658f;
        if (kVar.a()) {
            ((g) kVar.getValue()).setWriteAheadLoggingEnabled(z2);
        }
        this.C = z2;
    }
}
