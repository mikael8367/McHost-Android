package h8;

import com.google.android.gms.internal.ads.y41;
import java.util.ArrayList;
import org.json.JSONObject;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements y41 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g f23152b = new g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ g f23153c = new g(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23154a;

    public /* synthetic */ g(int i4) {
        this.f23154a = i4;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.f23154a) {
            case 0:
                ArrayList arrayList = i.f23158d0;
                return ((JSONObject) obj).optString("nas");
            default:
                ArrayList arrayList2 = i.f23158d0;
                int i4 = z.f37050b;
                a8.m.d("", (Exception) obj);
                return null;
        }
    }
}
