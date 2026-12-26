package x9;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f35868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f35869e;

    public z0(a1 a1Var, String str, long j) {
        Objects.requireNonNull(a1Var);
        this.f35869e = a1Var;
        w8.z.e(str);
        this.f35865a = str;
        this.f35866b = j;
    }

    public final long a() {
        if (!this.f35867c) {
            this.f35867c = true;
            this.f35868d = this.f35869e.B().getLong(this.f35865a, this.f35866b);
        }
        return this.f35868d;
    }

    public final void b(long j) {
        SharedPreferences.Editor editorEdit = this.f35869e.B().edit();
        editorEdit.putLong(this.f35865a, j);
        editorEdit.apply();
        this.f35868d = j;
    }
}
