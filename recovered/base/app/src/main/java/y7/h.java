package y7;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z7.g f36539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f36540b;

    public h(Context context, String str, String str2, String str3) {
        super(context);
        z7.g gVar = new z7.g(context);
        gVar.f37001c = str;
        this.f36539a = gVar;
        gVar.f37003e = str2;
        gVar.f37002d = str3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f36540b) {
            return false;
        }
        this.f36539a.a(motionEvent);
        return false;
    }
}
