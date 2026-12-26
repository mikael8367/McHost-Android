package z7;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36976b;

    public /* synthetic */ d(Object obj, int i4) {
        this.f36975a = i4;
        this.f36976b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i4) {
        switch (this.f36975a) {
            case 0:
                ((AtomicInteger) this.f36976b).set(i4);
                break;
            case 1:
                ((g) this.f36976b).b();
                break;
            default:
                d0 d0Var = u7.k.C.f33309c;
                d0.t((Context) this.f36976b, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
                break;
        }
    }

    public d(i iVar, Context context) {
        this.f36975a = 2;
        this.f36976b = context;
    }
}
