package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h50 extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f8542b;

    public h50(Context context) {
        super(context);
        this.f8541a = context;
    }

    public static h50 a(Context context, View view, hq0 hq0Var) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Resources resources;
        DisplayMetrics displayMetrics;
        h50 h50Var = new h50(context);
        List list = hq0Var.f8766u;
        boolean zIsEmpty = list.isEmpty();
        Context context2 = h50Var.f8541a;
        if (!zIsEmpty && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            iq0 iq0Var = (iq0) list.get(0);
            float f10 = iq0Var.f9130a;
            float f11 = displayMetrics.density;
            h50Var.setLayoutParams(new FrameLayout.LayoutParams((int) (f10 * f11), (int) (iq0Var.f9131b * f11)));
        }
        h50Var.f8542b = view;
        h50Var.addView(view);
        mr mrVar = u7.k.C.B;
        qy qyVar = new qy(h50Var, h50Var);
        View view2 = (View) ((WeakReference) qyVar.f14613a).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            qyVar.A1(viewTreeObserver);
        }
        py pyVar = new py(h50Var, h50Var);
        View view3 = (View) ((WeakReference) pyVar.f14613a).get();
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            pyVar.A1(viewTreeObserver3);
        }
        JSONObject jSONObject = hq0Var.h0;
        RelativeLayout relativeLayout = new RelativeLayout(context2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            h50Var.b(jSONObjectOptJSONObject, relativeLayout, 10);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject2 != null) {
            h50Var.b(jSONObjectOptJSONObject2, relativeLayout, 12);
        }
        h50Var.addView(relativeLayout);
        return h50Var;
    }

    public final void b(JSONObject jSONObject, RelativeLayout relativeLayout, int i4) {
        Context context = this.f8541a;
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString("text", ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        double dOptDouble = jSONObject.optDouble("padding", 0.0d);
        v7.p pVar = v7.p.f34156g;
        a8.f fVar = pVar.f34157a;
        int iB = a8.f.b(context, (int) dOptDouble);
        textView.setPadding(0, iB, 0, iB);
        double dOptDouble2 = jSONObject.optDouble("height", 15.0d);
        a8.f fVar2 = pVar.f34157a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, a8.f.b(context, (int) dOptDouble2));
        layoutParams.addRule(i4);
        relativeLayout.addView(textView, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f8542b.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.f8542b.setY(-iArr[1]);
    }
}
