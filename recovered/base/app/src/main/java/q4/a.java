package q4;

import ab.k;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentFilter f30313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f30314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30316d;

    public a(IntentFilter intentFilter, k kVar) {
        this.f30313a = intentFilter;
        this.f30314b = kVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("Receiver{");
        sb2.append(this.f30314b);
        sb2.append(" filter=");
        sb2.append(this.f30313a);
        if (this.f30316d) {
            sb2.append(" DEAD");
        }
        sb2.append("}");
        return sb2.toString();
    }
}
