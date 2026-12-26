package x9;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35852d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f35853e;

    public y0(a1 a1Var, String str, boolean z2) {
        this.f35853e = a1Var;
        w8.z.e(str);
        this.f35849a = str;
        this.f35850b = z2;
    }

    public final boolean a() {
        if (!this.f35851c) {
            this.f35851c = true;
            this.f35852d = this.f35853e.B().getBoolean(this.f35849a, this.f35850b);
        }
        return this.f35852d;
    }

    public final void b(boolean z2) {
        SharedPreferences.Editor editorEdit = this.f35853e.B().edit();
        editorEdit.putBoolean(this.f35849a, z2);
        editorEdit.apply();
        this.f35852d = z2;
    }
}
