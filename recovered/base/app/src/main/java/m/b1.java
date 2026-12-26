package m;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f27868a;

    public b1(c1 c1Var) {
        this.f27868a = c1Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        c1 c1Var = this.f27868a;
        y0 y0Var = c1Var.J;
        Handler handler = c1Var.N;
        s sVar = c1Var.R;
        int action = motionEvent.getAction();
        int x3 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        if (action == 0 && sVar != null && sVar.isShowing() && x3 >= 0 && x3 < sVar.getWidth() && y2 >= 0 && y2 < sVar.getHeight()) {
            handler.postDelayed(y0Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(y0Var);
        return false;
    }
}
