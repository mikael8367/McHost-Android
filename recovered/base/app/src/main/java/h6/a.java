package h6;

import com.google.android.gms.common.api.internal.z;
import java.io.IOException;
import java.util.ArrayList;
import ph.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f23104b = new long[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f23105c = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f23106d = new ArrayList(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f23109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f23111i;

    public a(d dVar, String str) {
        this.f23111i = dVar;
        this.f23103a = str;
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append('.');
        int length = sb2.length();
        for (int i4 = 0; i4 < 2; i4++) {
            sb2.append(i4);
            this.f23105c.add(this.f23111i.f23116a.d(sb2.toString()));
            sb2.append(".tmp");
            this.f23106d.add(this.f23111i.f23116a.d(sb2.toString()));
            sb2.setLength(length);
        }
    }

    public final b a() {
        if (!this.f23107e || this.f23109g != null || this.f23108f) {
            return null;
        }
        ArrayList arrayList = this.f23105c;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            d dVar = this.f23111i;
            if (i4 >= size) {
                this.f23110h++;
                return new b(dVar, this);
            }
            if (!dVar.L.f((y) arrayList.get(i4))) {
                try {
                    dVar.q0(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i4++;
        }
    }
}
